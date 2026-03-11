package Session4.Bai2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserSeviceTest {

    @Test
    void TC01_age18() {
        UserService userService = new UserService();
        int age = 18;

        boolean result = userService.checkRegistrationAge(age);
        System.out.println("TC01 - age = " + age + " -> " + result);

        assertEquals(true, result);
    }

    @Test
    void TC02_age17() {
        UserService userService = new UserService();
        int age = 17;

        boolean result = userService.checkRegistrationAge(age);
        System.out.println("TC02 - age = " + age + " -> " + result);

        assertEquals(false, result);
    }

    @Test
    void TC03_ageNegative() {
        UserService userService = new UserService();
        int age = -1;

        System.out.println("TC03 - age = " + age + " -> mong đợi ném ngoại lệ");

        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(age);
        });
    }
}