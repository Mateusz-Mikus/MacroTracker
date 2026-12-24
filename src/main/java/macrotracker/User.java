package macrotracker;


import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class User {
    private String name;
    private double weightKg;
    private double heightCm;
    private int age;

    @Enumerated(EnumType.STRING)
    private Gender gender;


    @Enumerated(EnumType.STRING)
    private ActivityLevel activityLevel;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    public User(){}

    public User(String name, double weightKg, double heightCm, int age, Gender gender, ActivityLevel activityLevel) {
        this.name = name;
        this.weightKg = weightKg;
        this.heightCm = heightCm;
        this.age = age;
        this.gender = gender;
        this.activityLevel = activityLevel;
    }

    public Long getId(){
        return this.id;
    }

    public double calculateBMR(){
        double bmr = (10 * this.weightKg) + (6.25 * this.heightCm) - (5 * this.age);
        if (this.gender == Gender.M) {
            bmr += 5;
        } else if (this.gender == Gender.F) {
            bmr -= 161;
        }
        return bmr;
    }

    public String getName(){
        return this.name;
    }

    public double calculateTDEE(){
        return this.calculateBMR() * this.activityLevel.getMultiplier();
    }

}
