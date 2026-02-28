import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static RecipeDAO dao = new RecipeDAO();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      🍴  RECIPE  BOX  🍴      ║");
        System.out.println("╚══════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> addRecipe();
                    case 2 -> addIngredient();
                    case 3 -> dao.viewAllRecipes();
                    case 4 -> viewScaled();
                    case 5 -> searchIngredient();
                    case 6 -> deleteRecipe();
                    case 7 -> {
                        System.out.println("👋 Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("❌ Invalid choice. Enter 1–7.");
                }
            } catch (SQLException e) {
                System.out.println("❌ Database error: " + e.getMessage());
            }
        }
        sc.close();
    }

    // ── MENU ────────────────────────────────────
    static void printMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│  1. Add New Recipe           │");
        System.out.println("│  2. Add Ingredient to Recipe │");
        System.out.println("│  3. View All Recipes         │");
        System.out.println("│  4. View Recipe (+ Scaling)  │");
        System.out.println("│  5. Search by Ingredient     │");
        System.out.println("│  6. Delete a Recipe          │");
        System.out.println("│  7. Exit                     │");
        System.out.println("└─────────────────────────────┘");
    }

    // ── OPTION 1: Add recipe ────────────────────
    static void addRecipe() throws SQLException {
        System.out.println("\n── Add New Recipe ──");
        System.out.print("Recipe name       : "); String name = sc.nextLine().trim();
        System.out.print("Number of servings: "); int servings = readInt("");
        System.out.print("Instructions      : "); String inst = sc.nextLine().trim();
        dao.addRecipe(name, servings, inst);
    }

    // ── OPTION 2: Add ingredient ────────────────
    static void addIngredient() throws SQLException {
        System.out.println("\n── Add Ingredient to Recipe ──");
        dao.viewAllRecipes();
        int recipeId = readInt("Enter Recipe ID: ");
        System.out.print("Ingredient name   : "); String ing = sc.nextLine().trim();
        System.out.print("Quantity (e.g. 2 cups): "); String qty = sc.nextLine().trim();
        dao.addIngredientToRecipe(recipeId, ing, qty);
    }

    // ── OPTION 4: View with scaling ─────────────
    static void viewScaled() throws SQLException {
        dao.viewAllRecipes();
        int id = readInt("Enter Recipe ID to view: ");
        int servings = readInt("How many servings do you want? ");
        dao.viewRecipeDetails(id, servings);
    }

    // ── OPTION 5: Search by ingredient ──────────
    static void searchIngredient() throws SQLException {
        System.out.print("Enter ingredient to search: ");
        String ing = sc.nextLine().trim();
        dao.searchByIngredient(ing);
    }

    // ── OPTION 6: Delete recipe ──────────────────
    static void deleteRecipe() throws SQLException {
        dao.viewAllRecipes();
        int id = readInt("Enter Recipe ID to delete: ");
        dao.deleteRecipe(id);
    }

    // ── Helper: safe int input ───────────────────
    static int readInt(String prompt) {
        while (true) {
            if (!prompt.isEmpty()) System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
