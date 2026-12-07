package recipeCalorieCalculator;

/**
 * One ingredient in a recipe, with the amount used and its nutrition values.
 * Nutrition values are stored per 1 unit (e.g. calories per 1 tbsp);
 * getCalories(), getProtein(), getCarbs(), and getFat() return totals
 * for the full quantity.
 */
public class Ingredient {

    private String name;
    private double quantity;
    private String unit;
    private double caloriesPerUnit;
    private double proteinPerUnit;
    private double carbsPerUnit;
    private double fatPerUnit;

    /**
     * Creates an ingredient.
     *
     * @param name            the name of the ingredient
     * @param quantity        how many units the recipe uses
     * @param unit            the unit of measurement (e.g. "g", "cup", "each")
     * @param caloriesPerUnit calories in 1 unit
     * @param proteinPerUnit  grams of protein in 1 unit
     * @param carbsPerUnit    grams of carbs in 1 unit
     * @param fatPerUnit      grams of fat in 1 unit
     */
    public Ingredient(String name, double quantity, String unit, double caloriesPerUnit,
                      double proteinPerUnit, double carbsPerUnit, double fatPerUnit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.caloriesPerUnit = caloriesPerUnit;
        this.proteinPerUnit = proteinPerUnit;
        this.carbsPerUnit = carbsPerUnit;
        this.fatPerUnit = fatPerUnit;
    }

    /**
     * @return the name of the ingredient
     */
    public String getName() {
        return name;
    }

    /**
     * @return how many units the recipe uses
     */
    public double getQuantity() {
        return quantity;
    }

    /**
     * @return the unit of measurement
     */
    public String getUnit() {
        return unit;
    }

    /**
     * @return calories in 1 unit
     */
    public double getCaloriesPerUnit() {
        return caloriesPerUnit;
    }

    /**
     * @return grams of protein in 1 unit
     */
    public double getProteinPerUnit() {
        return proteinPerUnit;
    }

    /**
     * @return grams of carbs in 1 unit
     */
    public double getCarbsPerUnit() {
        return carbsPerUnit;
    }

    /**
     * @return grams of fat in 1 unit
     */
    public double getFatPerUnit() {
        return fatPerUnit;
    }

    /**
     * @return total calories for the full quantity (quantity × calories per unit)
     */
    public double getCalories() {
        return quantity * caloriesPerUnit;
    }

    /**
     * @return total grams of protein for the full quantity
     */
    public double getProtein() {
        return quantity * proteinPerUnit;
    }

    /**
     * @return total grams of carbs for the full quantity
     */
    public double getCarbs() {
        return quantity * carbsPerUnit;
    }

    /**
     * @return total grams of fat for the full quantity
     */
    public double getFat() {
        return quantity * fatPerUnit;
    }

    /**
     * @param quantity the new number of units used
     */
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    /**
     * @param unit the new unit of measurement
     */
    public void setUnit(String unit) {
        this.unit = unit;
    }
}
