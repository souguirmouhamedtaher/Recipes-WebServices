from spyne import Application, rpc, ServiceBase, Integer, Unicode, Array, Boolean, Float
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
from database import init_db, get_db_connection
import json
import traceback

# Initialize database with sample data
init_db()

class RecipeSoapService(ServiceBase):
    
    @rpc(Array(Unicode), _returns=Unicode)
    def search_recipes_by_ingredients(ctx, ingredients):
        from service import RecipeService
        connection = get_db_connection()
        try:
            print(f"DEBUG: Searching recipes with ingredients: {ingredients}")
            recipe_service = RecipeService(connection)
            recipes = recipe_service.search_recipes_by_ingredients(ingredients)
            print(f"DEBUG: Found {len(recipes)} recipes")
            return json.dumps(recipes)
        except Exception as e:
            print(f"ERROR: {str(e)}")
            print(traceback.format_exc())
            return json.dumps({"error": str(e)})
        finally:
            connection.close()

    @rpc(Integer, Array(Unicode), _returns=Unicode)
    def get_missing_ingredients(ctx, recipe_id, user_ingredients):
        from service import RecipeService
        connection = get_db_connection()
        try:
            print(f"DEBUG: Getting missing ingredients for recipe {recipe_id} with user ingredients: {user_ingredients}")
            recipe_service = RecipeService(connection)
            result = recipe_service.get_missing_ingredients(recipe_id, user_ingredients)
            print(f"DEBUG: Missing ingredients result: {result}")
            return json.dumps(result)
        except Exception as e:
            print(f"ERROR: {str(e)}")
            print(traceback.format_exc())
            return json.dumps({"error": str(e)})
        finally:
            connection.close()

# Create SOAP application
application = Application(
    [RecipeSoapService],
    'http://taher.com/recipeapi',
    in_protocol=Soap11(validator='lxml'),
    out_protocol=Soap11()
)

# Create WSGI application
wsgi_application = WsgiApplication(application)

if __name__ == '__main__':
    from wsgiref.simple_server import make_server
    
    print("Starting Recipe SOAP API Server...")
    print("Server running on http://localhost:8000/")
    print("WSDL available at http://localhost:8000/?wsdl")
    
    server = make_server('0.0.0.0', 8000, wsgi_application)
    server.serve_forever()