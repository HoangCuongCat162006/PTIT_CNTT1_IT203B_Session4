package Session4.Bai1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserValidatorTest {

    @Test
    void TC01_validUsername() {
        UserValidator validator = new UserValidator();
        String username = "user123";

        boolean result = validator.isValidUsername(username);
        System.out.println("TC01: " + result);

        assertTrue(result);
    }

    @Test
    void TC02_usernameTooShort() {
        UserValidator validator = new UserValidator();
        String username = "abc";

        boolean result = validator.isValidUsername(username);
        System.out.println("TC02: " + result);

        assertFalse(result);
    }

    @Test
    void TC03_usernameContainsSpace() {
        UserValidator validator = new UserValidator();
        String username = "user name";

        boolean result = validator.isValidUsername(username);
        System.out.println("TC03: " + result);

        assertFalse(result);
    }
}