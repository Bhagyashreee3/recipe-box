public class Recipe {
    private int id;
    private String name;
    private int servings;
    private String instructions;

    public Recipe(int id, String name, int servings, String instructions) {
        this.id = id;
        this.name = name;
        this.servings = servings;
        this.instructions = instructions;
    }

    public int getId()            { return id; }
    public String getName()       { return name; }
    public int getServings()      { return servings; }
    public String getInstructions() { return instructions; }

    @Override
    public String toString() {
        return "[" + id + "] " + name + "  |  Serves: " + servings;
    }
}
