package Session4.Bai4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PasswordServiceTest {

    private PasswordService passwordService;

    @BeforeEach
    void setUp() {
        passwordService = new PasswordService();
    }

    @Test
    void shouldReturnStrongWhenPasswordHasAllRequiredConditions() {
        String result = passwordService.evaluatePasswordStrength("Abc123!@");
        System.out.println("TC01: " + result);

        assertEquals("Mạnh", result);
    }

    @Test
    void shouldReturnMediumWhenPasswordLacksUppercase() {
        String result = passwordService.evaluatePasswordStrength("abc123!@");
        System.out.println("TC02: " + result);

        assertEquals("Trung bình", result);
    }

    @Test
    void shouldReturnMediumWhenPasswordLacksLowercase() {
        String result = passwordService.evaluatePasswordStrength("ABC123!@");
        System.out.println("TC03: " + result);

        assertEquals("Trung bình", result);
    }

    @Test
    void shouldReturnMediumWhenPasswordLacksDigit() {
        String result = passwordService.evaluatePasswordStrength("Abcdef!@");
        System.out.println("TC04: " + result);

        assertEquals("Trung bình", result);
    }

    @Test
    void shouldReturnMediumWhenPasswordLacksSpecialCharacter() {
        String result = passwordService.evaluatePasswordStrength("Abc12345");
        System.out.println("TC05: " + result);

        assertEquals("Trung bình", result);
    }

    @Test
    void shouldReturnWeakWhenPasswordIsTooShort() {
        String result = passwordService.evaluatePasswordStrength("Ab1!");
        System.out.println("TC06: " + result);

        assertEquals("Yếu", result);
    }

    @Test
    void shouldReturnWeakWhenPasswordContainsOnlyLowercaseLetters() {
        String result = passwordService.evaluatePasswordStrength("password");
        System.out.println("TC07: " + result);

        assertEquals("Yếu", result);
    }

    @Test
    void shouldReturnWeakWhenPasswordContainsOnlyUppercaseAndDigits() {
        String result = passwordService.evaluatePasswordStrength("ABC12345");
        System.out.println("TC08: " + result);

        assertEquals("Yếu", result);
    }

    @Test
    void shouldEvaluateMultiplePasswordsCorrectly() {
        String result1 = passwordService.evaluatePasswordStrength("Abc123!@");
        String result2 = passwordService.evaluatePasswordStrength("abc123!@");
        String result3 = passwordService.evaluatePasswordStrength("Ab1!");

        System.out.println("AssertAll TC01: " + result1);
        System.out.println("AssertAll TC02: " + result2);
        System.out.println("AssertAll TC06: " + result3);

        assertAll(
                () -> assertEquals("Mạnh", result1),
                () -> assertEquals("Trung bình", result2),
                () -> assertEquals("Yếu", result3)
        );
    }
}