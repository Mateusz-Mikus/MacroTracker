package macrotracker;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {


    @Test
    public void calculateBMR_shouldReturnCorrectValueForMale(){
        User user = new User("Test", 76, 175, 21, Gender.M, ActivityLevel.MODERATE);

        double bmr = user.calculateBMR();

        assertEquals(1753.75, bmr, 0.01);
    }

    @Test
    public void calculateBMR_shouldReturnCorrectValueForFemale() {
        User user = new User("Test", 60, 165, 21, Gender.F, ActivityLevel.MODERATE);

        double bmr = user.calculateBMR();

        assertEquals(1365.25, bmr, 0.01);
    }

    @Test
    public void calculateTDEE_shouldUseActivityLevelMultiplier() {
        User user = new User("Test", 76, 175, 21, Gender.M, ActivityLevel.NONE);

        double tdee = user.calculateTDEE();

        assertEquals(2104.5, tdee, 0.01);
    }



}
