import java.sql.*;
import java.util.*;

public class RecipeDAO {

    // ─────────────────────────────────────────────
    //  1. ADD a new recipe (name, servings, steps)
    // ─────────────────────────────────────────────
    public int addRecipe(String name, int servings, String instructions) throws SQLException {
        String sql = "INSERT INTO recipes (name, servings, instructions) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setInt(2, servings);
            ps.setString(3, instructions);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int newId = keys.getInt(1);
                System.out.println("✅ Recipe added with ID: " + newId);
                return newId;
            }
        }
        return -1;
    }

    // ─────────────────────────────────────────────
    //  2. ADD ingredient to a recipe
    // ─────────────────────────────────────────────
    public void addIngredientToRecipe(int recipeId, String ingredientName, String quantity) throws SQLException {

        // Step 1: Check if ingredient already exists, else insert it
        int ingredientId = -1;
        String findSQL = "SELECT id FROM ingredients WHERE name = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(findSQL)) {

            ps.setString(1, ingredientName.toLowerCase().trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ingredientId = rs.getInt("id");
            }
        }

        if (ingredientId == -1) {
            String insertIng = "INSERT INTO ingredients (name) VALUES (?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(insertIng, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, ingredientName.toLowerCase().trim());
                ps.executeUpdate();
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) ingredientId = keys.getInt(1);
            }
        }

        // Step 2: Link ingredient to recipe
        String linkSQL = "INSERT INTO recipe_ingredients (recipe_id, ingredient_id, quantity) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(linkSQL)) {

            ps.setInt(1, recipeId);
            ps.setInt(2, ingredientId);
            ps.setString(3, quantity);
            ps.executeUpdate();
            System.out.println("✅ Ingredient '" + ingredientName + "' added to recipe.");
        }
    }

    // ─────────────────────────────────────────────
    //  3. VIEW all recipes
    // ─────────────────────────────────────────────
    public void viewAllRecipes() throws SQLException {
        String sql = "SELECT * FROM recipes ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n📋 All Recipes:");
            System.out.println("─────────────────────────────────────");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("[" + rs.getInt("id") + "] "
                    + rs.getString("name")
                    + "  |  Serves: " + rs.getInt("servings"));
            }
            if (!found) System.out.println("No recipes found. Add one first!");
            System.out.println("─────────────────────────────────────");
        }
    }

    // ─────────────────────────────────────────────
    //  4. VIEW recipe details + ingredients (scaled)
    // ─────────────────────────────────────────────
    public void viewRecipeDetails(int recipeId, int desiredServings) throws SQLException {
        String recipeSql = "SELECT * FROM recipes WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(recipeSql)) {

            ps.setInt(1, recipeId);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ No recipe found with ID: " + recipeId);
                return;
            }

            int baseServings = rs.getInt("servings");
            double scale = (double) desiredServings / baseServings;

            System.out.println("\n🍽️  Recipe: " + rs.getString("name"));
            System.out.println("Base servings: " + baseServings + "  |  You want: " + desiredServings
                + "  |  Scale factor: " + String.format("%.2f", scale));
            System.out.println("\n📝 Instructions:\n" + rs.getString("instructions"));

            // Get ingredients
            String ingSql = "SELECT i.name, ri.quantity FROM ingredients i "
                          + "JOIN recipe_ingredients ri ON i.id = ri.ingredient_id "
                          + "WHERE ri.recipe_id = ?";

            try (PreparedStatement ps2 = con.prepareStatement(ingSql)) {
                ps2.setInt(1, recipeId);
                ResultSet rs2 = ps2.executeQuery();

                System.out.println("\n🛒 Ingredients (scaled for " + desiredServings + " servings):");
                System.out.println("─────────────────────────────────────");
                boolean hasIng = false;
                while (rs2.next()) {
                    hasIng = true;
                    System.out.println("  • " + rs2.getString("i.name")
                        + " : " + rs2.getString("quantity") + "  (x" + String.format("%.2f", scale) + ")");
                }
                if (!hasIng) System.out.println("  No ingredients added yet.");
                System.out.println("─────────────────────────────────────");
            }
        }
    }

    // ─────────────────────────────────────────────
    //  5. SEARCH recipes by ingredient name
    // ─────────────────────────────────────────────
    public void searchByIngredient(String ingredientName) throws SQLException {
        String sql = "SELECT DISTINCT r.id, r.name, r.servings FROM recipes r "
                   + "JOIN recipe_ingredients ri ON r.id = ri.recipe_id "
                   + "JOIN ingredients i ON i.id = ri.ingredient_id "
                   + "WHERE i.name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + ingredientName.toLowerCase().trim() + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("\n🔍 Recipes containing '" + ingredientName + "':");
            System.out.println("─────────────────────────────────────");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("[" + rs.getInt("r.id") + "] "
                    + rs.getString("r.name")
                    + "  |  Serves: " + rs.getInt("r.servings"));
            }
            if (!found) System.out.println("No recipes found with that ingredient.");
            System.out.println("─────────────────────────────────────");
        }
    }

    // ─────────────────────────────────────────────
    //  6. DELETE a recipe
    // ─────────────────────────────────────────────
    public void deleteRecipe(int recipeId) throws SQLException {
        // Delete links first (foreign key constraint)
        String deletLinks = "DELETE FROM recipe_ingredients WHERE recipe_id = ?";
        String deleteRecipe = "DELETE FROM recipes WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(deletLinks);
             PreparedStatement ps2 = con.prepareStatement(deleteRecipe)) {

            ps1.setInt(1, recipeId);
            ps1.executeUpdate();

            ps2.setInt(1, recipeId);
            int rows = ps2.executeUpdate();

            if (rows > 0) System.out.println("✅ Recipe deleted successfully.");
            else System.out.println("❌ No recipe found with ID: " + recipeId);
        }
    }
}
