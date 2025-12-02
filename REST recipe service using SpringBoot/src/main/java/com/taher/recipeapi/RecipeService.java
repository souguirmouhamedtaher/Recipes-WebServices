package com.taher.recipeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    
    @Autowired
    private RecipeRepository recipeRepository;
    
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }
    
    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found: " + id));
    }
    
    public List<Recipe> searchByName(String name) {
        return recipeRepository.findByNameContainingIgnoreCase(name);
    }
    
    public Recipe createRecipe(Recipe recipe) {
        if (recipe.getIngredients() != null) {
            recipe.getIngredients().forEach(ingredient -> ingredient.setRecipe(recipe));
        }
        return recipeRepository.save(recipe);
    }
    
    public Recipe updateRecipe(Long id, Recipe recipeDetails) {
        Recipe recipe = getRecipeById(id);
        
        recipe.setName(recipeDetails.getName());
        recipe.setDescription(recipeDetails.getDescription());
        recipe.setCookingTime(recipeDetails.getCookingTime());
        recipe.setDifficulty(recipeDetails.getDifficulty());
        recipe.setSteps(recipeDetails.getSteps());
        
        if (recipeDetails.getIngredients() != null) {
            recipe.getIngredients().clear();
            recipe.getIngredients().addAll(recipeDetails.getIngredients());
            recipe.getIngredients().forEach(ingredient -> ingredient.setRecipe(recipe));
        }
        
        return recipeRepository.save(recipe);
    }
    
    // DELETE RECIPE
    public void deleteRecipe(Long id) {
        Recipe recipe = getRecipeById(id);
        recipeRepository.delete(recipe);
    }
    
    // ADD INGREDIENT TO RECIPE
    public Recipe addIngredientToRecipe(Long id, RecipeIngredient ingredient) {
        Recipe recipe = getRecipeById(id);
        ingredient.setRecipe(recipe);
        recipe.getIngredients().add(ingredient);
        return recipeRepository.save(recipe);
    }
}