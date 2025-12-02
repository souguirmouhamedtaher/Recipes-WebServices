import mysql.connector
import os

# Database configuration
DB_CONFIG = {
    'host': os.getenv('DB_HOST', 'localhost'),
    'port': int(os.getenv('DB_PORT', 3306)),
    'user': os.getenv('DB_USER', 'root'),
    'password': os.getenv('DB_PASSWORD', '0000'),
    'database': os.getenv('DB_NAME', 'recipe-api-db')
}

def get_db_connection():
    """Create and return a database connection"""
    return mysql.connector.connect(**DB_CONFIG)

def init_db():
    """Initialize database tables and insert sample data"""
    connection = get_db_connection()
    cursor = connection.cursor()
    
    try:
        # Create recipes table (if not exists)
        cursor.execute("""
            CREATE TABLE IF NOT EXISTS recipes (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                description TEXT,
                cooking_time INT,
                difficulty VARCHAR(50)
            )
        """)
        
        # Create recipe_ingredients table (if not exists)
        cursor.execute("""
            CREATE TABLE IF NOT EXISTS recipe_ingredients (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                quantity FLOAT,
                unit VARCHAR(50),
                required BOOLEAN DEFAULT TRUE,
                recipe_id INT,
                FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
            )
        """)
        
        # Create recipe_steps table (if not exists)
        cursor.execute("""
            CREATE TABLE IF NOT EXISTS recipe_steps (
                id INT AUTO_INCREMENT PRIMARY KEY,
                step_number INT,
                instruction TEXT,
                recipe_id INT,
                FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
            )
        """)
        
        connection.commit()
        print("✓ Database tables created successfully!")
        
        # Insert sample data only if recipes table is empty
        cursor.execute("SELECT COUNT(*) FROM recipes")
        count = cursor.fetchone()[0]
        
        if count == 0:
            insert_sample_data(connection)
        else:
            print(f"✓ Database already contains {count} recipes")
            
    except Exception as e:
        print(f"✗ Error initializing database: {e}")
        connection.rollback()
    finally:
        cursor.close()
        connection.close()

def insert_sample_data(connection):
    """Insert sample recipe data into database"""
    cursor = connection.cursor()
    
    try:
        print("✓ Inserting sample data...")
        
        # Recipe 1: Chicken Curry
        cursor.execute("""
            INSERT INTO recipes (name, description, cooking_time, difficulty)
            VALUES (%s, %s, %s, %s)
        """, ("Chicken Curry", "Spicy and flavorful chicken curry with aromatic spices", 30, "Medium"))
        chicken_curry_id = cursor.lastrowid
        
        # Chicken Curry Ingredients
        ingredients = [
            ("chicken", 500.0, "g", True),
            ("onion", 2.0, "pieces", True),
            ("garlic", 3.0, "cloves", True),
            ("curry powder", 2.0, "tbsp", True),
            ("coconut milk", 400.0, "ml", True),
            ("vegetable oil", 2.0, "tbsp", True),
            ("chili powder", 1.0, "tsp", False)
        ]
        for name, qty, unit, req in ingredients:
            cursor.execute("""
                INSERT INTO recipe_ingredients (name, quantity, unit, required, recipe_id)
                VALUES (%s, %s, %s, %s, %s)
            """, (name, qty, unit, req, chicken_curry_id))
        
        # Chicken Curry Steps
        steps = [
            "Heat oil in a large pan over medium heat",
            "Add chopped onions and garlic, sauté until golden",
            "Add chicken pieces and cook until browned",
            "Add curry powder and stir for 1 minute",
            "Pour in coconut milk, bring to simmer",
            "Cook for 20 minutes until chicken is tender",
            "Season with salt and serve hot with rice"
        ]
        for i, step in enumerate(steps, 1):
            cursor.execute("""
                INSERT INTO recipe_steps (step_number, instruction, recipe_id)
                VALUES (%s, %s, %s)
            """, (i, step, chicken_curry_id))
        
        connection.commit()
        print("✓ Sample data loaded successfully!")
        print("   - Chicken Curry (ID: 1)")
        
    except Exception as e:
        connection.rollback()
        print(f"✗ Error loading sample data: {e}")
        import traceback
        traceback.print_exc()
    finally:
        cursor.close()