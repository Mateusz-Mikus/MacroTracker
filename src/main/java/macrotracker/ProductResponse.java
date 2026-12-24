package macrotracker;

public class ProductResponse {
    private Long id;
    private String name;
    private double protein;
    private double carbohydrates;
    private double fat;
    private double caloriesPer100g;

    public ProductResponse(Long id, String name, double protein, double carbohydrates, double fat, double caloriesPer100g) {
        this.id = id;
        this.name = name;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
        this.caloriesPer100g = caloriesPer100g;
    }

    public static ProductResponse toDto(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getProtein(),
                product.getCarbohydrates(),
                product.getFat(),
                product.getCaloriesPer100g()
        );
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getProtein() {
        return this.protein;
    }

    public double getCarbohydrates() {
        return this.carbohydrates;
    }

    public double getFat() {
        return this.fat;
    }

    public double getCaloriesPer100g() {
        return this.caloriesPer100g;
    }
}
