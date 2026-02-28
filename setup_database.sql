-- =============================================
--   RECIPE BOX - Database Setup Script
--   Run this ONCE in MySQL before starting app
-- =============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS recipe_box;
USE recipe_box;

-- Step 2: Create recipes table
CREATE TABLE IF NOT EXISTS recipes (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    servings     INT          NOT NULL DEFAULT 1,
    instructions TEXT
);

-- Step 3: Create ingredients table
CREATE TABLE IF NOT EXISTS ingredients (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- Step 4: Create the linking table (many-to-many)
CREATE TABLE IF NOT EXISTS recipe_ingredients (
    recipe_id     INT          NOT NULL,
    ingredient_id INT          NOT NULL,
    quantity      VARCHAR(50),
    PRIMARY KEY (recipe_id, ingredient_id),
    FOREIGN KEY (recipe_id)     REFERENCES recipes(id)     ON DELETE CASCADE,
    FOREIGN KEY (ingredient_id) REFERENCES ingredients(id) ON DELETE CASCADE
);

-- =============================================
--   SAMPLE DATA (optional - to test quickly)
-- =============================================

INSERT INTO recipes (name, servings, instructions) VALUES
('Pasta Aglio e Olio', 2, '1. Boil pasta. 2. Fry garlic in olive oil. 3. Mix together. 4. Add parsley and chili flakes.'),
('Banana Pancakes',    4, '1. Mash bananas. 2. Mix with eggs and flour. 3. Fry on pan until golden.');

INSERT INTO ingredients (name) VALUES
('pasta'), ('garlic'), ('olive oil'), ('parsley'), ('chili flakes'),
('banana'), ('egg'), ('flour');

INSERT INTO recipe_ingredients (recipe_id, ingredient_id, quantity) VALUES
(1, 1, '200g'),   -- pasta
(1, 2, '4 cloves'),
(1, 3, '3 tbsp'),
(1, 4, 'handful'),
(1, 5, '1 tsp'),
(2, 6, '2 large'),
(2, 7, '2'),
(2, 8, '1/2 cup');
