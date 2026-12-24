package macrotracker;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UserRequest {

    @NotBlank(message = "Imię nie może być puste")
    private String name;

    @Positive(message = "Waga musi być większa od zera")
    private double weightKg;

    @Positive(message = "Wzrost musi być większy od zera")
    private double heightCm;

    @Positive(message = "Wiek musi być większy od zera")
    private int age;

    @NotNull(message = "Płeć jest wymagana")
    private Gender gender;

    @NotNull(message = "Poziom aktywności jest wymagany")
    private ActivityLevel activityLevel;

    public String getName(){
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeightKg(){
        return this.weightKg;
    }

    public void setWeightKg(double weightKg){
        this.weightKg = weightKg;
    }

    public double getHeightCm(){
        return this.heightCm;
    }

    public void setHeightCm(double heightCm){
        this.heightCm = heightCm;
    }

    public int getAge(){
        return this.age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public Gender getGender(){
        return this.gender;
    }

    public void setGender(Gender gender){
        this.gender = gender;
    }

    public ActivityLevel getActivityLevel(){
        return this.activityLevel;
    }

    public void setActivityLevel(ActivityLevel activityLevel){
        this.activityLevel = activityLevel;
    }


}
