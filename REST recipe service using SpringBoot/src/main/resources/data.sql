-- Clear existing data
DELETE FROM recipe_ingredients;
DELETE FROM recipes;

-- Create sample recipes
INSERT INTO recipes (name, description, cooking_time, difficulty) VALUES 
('Chicken Curry', 'Spicy and flavorful chicken curry with aromatic spices', 30, 'Medium'),
('Caesar Salad', 'Classic Caesar salad with crispy lettuce and homemade dressing', 15, 'Easy'),
('Chocolate Cake', 'Rich and moist chocolate cake with creamy frosting', 45, 'Medium'),
('Vegetable Stir Fry', 'Quick and healthy vegetable stir fry with soy sauce', 20, 'Easy');

-- Create sample ingredients for Chicken Curry (Recipe ID 1)
INSERT INTO recipe_ingredients (name, quantity, unit, required, recipe_id) VALUES 
('chicken', 500.0, 'g', true, 1),
('onion', 2.0, 'pieces', true, 1),
('garlic', 3.0, 'cloves', true, 1),
('curry powder', 2.0, 'tbsp', true, 1),
('coconut milk', 400.0, 'ml', true, 1);

-- Create sample ingredients for Caesar Salad (Recipe ID 2)
INSERT INTO recipe_ingredients (name, quantity, unit, required, recipe_id) VALUES 
('romaine lettuce', 1.0, 'head', true, 2),
('chicken breast', 200.0, 'g', false, 2),
('croutons', 100.0, 'g', true, 2),
('parmesan cheese', 50.0, 'g', true, 2),
('caesar dressing', 3.0, 'tbsp', true, 2);

-- Create sample ingredients for Chocolate Cake (Recipe ID 3)
INSERT INTO recipe_ingredients (name, quantity, unit, required, recipe_id) VALUES 
('all-purpose flour', 200.0, 'g', true, 3),
('sugar', 200.0, 'g', true, 3),
('cocoa powder', 50.0, 'g', true, 3),
('eggs', 3.0, 'pieces', true, 3),
('butter', 150.0, 'g', true, 3);

-- Create sample ingredients for Vegetable Stir Fry (Recipe ID 4)
INSERT INTO recipe_ingredients (name, quantity, unit, required, recipe_id) VALUES 
('broccoli', 200.0, 'g', true, 4),
('carrot', 2.0, 'pieces', true, 4),
('bell pepper', 1.0, 'piece', true, 4),
('soy sauce', 3.0, 'tbsp', true, 4),
('garlic', 2.0, 'cloves', true, 4);