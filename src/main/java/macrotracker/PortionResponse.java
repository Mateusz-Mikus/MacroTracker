package macrotracker;

public class PortionResponse {
    private Long id;
    private double weightInGrams;
    private String productName;
    private double actualCalories;
    private double actualProtein;
    private double actualCarbohydrates;
    private double actualFat;

    public PortionResponse(Long id, double weightInGrams, String productName, double actualCalories, double actualProtein, double actualCarbohydrates, double actualFat) {
        this.id = id;
        this.weightInGrams = weightInGrams;
        this.productName = productName;
        this.actualCalories = actualCalories;
        this.actualProtein = actualProtein;
        this.actualCarbohydrates = actualCarbohydrates;
        this.actualFat = actualFat;
    }

    public static PortionResponse toDto(Portion portion) {
        return new PortionResponse(
                portion.getId(),
                portion.getWeightInGrams(),
                portion.getProduct().getName(),
                portion.getActualCalories(),
                portion.getActualProtein(),
                portion.getActualCarbohydrates(),
                portion.getActualFat()
        );
    }

    public Long getId() {
        return this.id;
    }
    public double getWeightInGrams() {
        return this.weightInGrams;
    }
    public String getProductName() {
        return this.productName;
    }
    public double getActualCalories() {
        return this.actualCalories;
    }
    public double getActualProtein() {
        return this.actualProtein;
    }
    public double getActualCarbohydrates(){return this.actualCarbohydrates;}

    public double getActualFat(){return this.actualFat;}

}
