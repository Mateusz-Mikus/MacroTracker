package macrotracker;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private double protein;
    private double carbohydrates;
    private double fat;
    private double caloriesPer100g;

    public Product(){}

    public Product(String name, double protein, double carbohydrates, double fat, double caloriesPer100g) {
        this.name = name;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName(){
        return this.name;
    }

    public double getProtein(){
        return this.protein;
    }

    public double getCarbohydrates(){
        return this.carbohydrates;
    }

    public double getFat(){
        return this.fat;
    }

    public double getCaloriesPer100g() {
        return this.caloriesPer100g;
    }

    public Long getId(){
        return this.id;
    }
}
