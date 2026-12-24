package macrotracker;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductRequest {

    @NotBlank(message = "Nazwa produktu nie może być pusta")
    private String name;

    @NotNull(message = "Kalorie są wymagane")
    @PositiveOrZero(message = "Kalorie nie mogą być ujemne")
    private Double caloriesPer100g;

    @NotNull(message = "Białko jest wymagane")
    @PositiveOrZero(message = "Białko nie może być ujemne")
    private Double protein;

    @NotNull(message = "Węglowodany są wymagane")
    @PositiveOrZero(message = "Węglowodany nie mogą być ujemne")
    private Double carbohydrates;

    @NotNull(message = "Tłuszcz jest wymagany")
    @PositiveOrZero(message = "Tłuszcz nie może być ujemny")
    private Double fat;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getCaloriesPer100g() {
        return this.caloriesPer100g;
    }

    public void setCaloriesPer100g(Double caloriesPer100g){
        this.caloriesPer100g = caloriesPer100g;
    }

    public Double getProtein(){
        return this.protein;
    }

    public void setProtein(Double protein) {
        this.protein = protein;
    }

    public Double getCarbohydrates(){
        return this.carbohydrates;
    }

    public void setCarbohydrates(Double carbohydrates){
        this.carbohydrates = carbohydrates;
    }

    public Double getFat(){
        return this.fat;
    }

    public void setFat(Double fat){
        this.fat = fat;
    }

}
