import mysql.connector
from typing import List, Optional, Dict, Any

class RecipeService:
    def __init__(self, connection):
        self.connection = connection
    
    def search_recipes_by_ingredients(self, ingredients: List[str]) -> List[Dict[str, Any]]:
        """Search recipes by ingredient names (case-insensitive partial match)"""
        if not ingredients:
            return []
        
        cursor = self.connection.cursor(dictionary=True)
        recipes = []
        
        try:
            # Build WHERE clause for multiple ingredients with OR
            conditions = " OR ".join(["LOWER(ri.name) LIKE LOWER(%s)"] * len(ingredients))
            params = [f"%{ing}%" for ing in ingredients]
            
            query = f"""
                SELECT DISTINCT r.id
                FROM recipes r
                INNER JOIN recipe_ingredients ri ON r.id = ri.recipe_id
                WHERE {conditions}
            """
            
            cursor.execute(query, params)
            recipe_ids = cursor.fetchall()
            
            for row in recipe_ids:
                recipe_dict = self._recipe_to_dict(row['id'])
                if recipe_dict:
                    recipes.append(recipe_dict)
            
            return recipes
        finally:
            cursor.close()

    def _recipe_to_dict(self, recipe_id: int) -> Optional[Dict[str, Any]]:
        """Convert recipe data from database to dictionary"""
        cursor = self.connection.cursor(dictionary=True)
        
        try:
            # Get recipe basic info
            cursor.execute("SELECT id, name, description, cooking_time, difficulty FROM recipes WHERE id = %s", (recipe_id,))
            recipe = cursor.fetchone()
            
            if not recipe:
                return None
            
            # Get ingredients
            cursor.execute("""
                SELECT name, quantity, unit, required 
                FROM recipe_ingredients 
                WHERE recipe_id = %s
            """, (recipe_id,))
            ingredients = cursor.fetchall()
            
            # Get steps
            cursor.execute("""
                SELECT instruction 
                FROM recipe_steps 
                WHERE recipe_id = %s
                ORDER BY step_number
            """, (recipe_id,))
            steps = [row['instruction'] for row in cursor.fetchall()]
            
            return {
                "id": recipe['id'],
                "name": recipe['name'],
                "description": recipe['description'],
                "cooking_time": recipe['cooking_time'],
                "difficulty": recipe['difficulty'],
                "ingredients": [
                    {
                        "name": ing['name'],
                        "quantity": float(ing['quantity']) if ing['quantity'] else None,
                        "unit": ing['unit'],
                        "required": bool(ing['required']) if ing['required'] is not None else True
                    } for ing in ingredients
                ],
                "steps": steps
            }
        finally:
            cursor.close()

    def get_missing_ingredients(self, recipe_id: int, user_ingredients: List[str]) -> Dict[str, Any]:
        """Get missing ingredients for a recipe based on user's available ingredients"""
        cursor = self.connection.cursor(dictionary=True)
        
        try:
            # Get recipe basic info
            cursor.execute("SELECT id, name, description, cooking_time, difficulty FROM recipes WHERE id = %s", (recipe_id,))
            recipe = cursor.fetchone()
            
            if not recipe:
                return {"error": "Recipe not found"}
            
            # Get all recipe ingredients
            cursor.execute("""
                SELECT name, quantity, unit, required 
                FROM recipe_ingredients 
                WHERE recipe_id = %s
            """, (recipe_id,))
            recipe_ingredients = cursor.fetchall()
            
            # Calculate missing ingredients
            missing_ingredients = []
            can_cook = True
            
            for ing in recipe_ingredients:
                if not self._has_ingredient(ing['name'], user_ingredients):
                    missing_ingredients.append({
                        "name": ing['name'],
                        "quantity": float(ing['quantity']) if ing['quantity'] else None,
                        "unit": ing['unit'],
                        "required": bool(ing['required']) if ing['required'] is not None else True
                    })
                    
                    if ing['required']:
                        can_cook = False
            
            return {
                "recipe": {
                    "id": recipe['id'],
                    "name": recipe['name'],
                    "description": recipe['description'],
                    "cooking_time": recipe['cooking_time'],
                    "difficulty": recipe['difficulty']
                },
                "missing_ingredients": missing_ingredients,
                "can_cook": can_cook
            }
        finally:
            cursor.close()
    
    def _has_ingredient(self, recipe_ingredient: str, user_ingredients: List[str]) -> bool:
        """Check if user has the required ingredient"""
        return any(user_ing.lower() in recipe_ingredient.lower() or 
                  recipe_ingredient.lower() in user_ing.lower() 
                  for user_ing in user_ingredients)