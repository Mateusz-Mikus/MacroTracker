package macrotracker;


import jakarta.persistence.*;

@Entity
public class Portion {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "daily_log_id")
    private DailyLog dailyLog;

    private double weightInGrams;

    public Portion() {}

    public Portion(Product product, double weightInGrams, DailyLog dailyLog){
        this.product = product;
        this.weightInGrams = weightInGrams;
        this.dailyLog = dailyLog;
    }

    public Long getId(){
        return this.id;
    }

    public DailyLog getDailyLog(){
        return this.dailyLog;
    }

    public double getActualCalories(){
        return (this.weightInGrams / 100.0) * this.product.getCaloriesPer100g();
    }

    public double getActualProtein(){
        return (this.weightInGrams / 100.0) * this.product.getProtein();
    }

    public double getActualCarbohydrates(){
        return (this.weightInGrams / 100.0) * this.product.getCarbohydrates();
    }

    public double getActualFat(){
        return (this.weightInGrams / 100.0) * this.product.getFat();
    }

    public Product getProduct(){
        return this.product;
    }

    public double getWeightInGrams(){
        return this.weightInGrams;
    }
}
