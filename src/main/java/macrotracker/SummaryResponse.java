package macrotracker;

public class SummaryResponse {
    private double calories;
    private double protein;
    private double carbohydrates;
    private double fat;

    public SummaryResponse(double calories, double protein, double carbohydrates, double fat) {
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
    }

    public double getCalories() {
        return this.calories;
    }
    public double getProtein() {
        return this.protein;
    }
    public double getCarbohydrates(){
        return this.carbohydrates;
    }
    public double getFat(){
        return this.fat;
    }
}
