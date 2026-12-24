package macrotracker;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PortionRequest {

    @NotBlank(message = "Nazwa produktu nie może być pusta")
    private String productName;

    @Positive(message = "Waga porcji musi być większa od zera")
    private double weight;

    @NotNull(message = "userId jest wymagane")
    private Long id;

    public String getProductName(){
        return this.productName;
    }

    public void setProductName(String productName){
        this.productName = productName;
    }

    public double getWeight(){
        return this.weight;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    public Long getId(){
        return this.id;
    }

    public void setId(Long id){
        this.id = id;
    }

}
