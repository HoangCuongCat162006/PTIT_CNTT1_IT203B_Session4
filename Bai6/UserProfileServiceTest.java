package Session4.Bai6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserProfileServiceTest {

    private UserProfileService userProfileService;
    private User existingUser;
    private User anotherUser;
    private List<User> allUsers;

    @BeforeEach
    void setUp() {
        userProfileService = new UserProfileService();

        existingUser = new User(
                "alice",
                "alice@gmail.com",
                LocalDate.of(2000, 1, 1)
        );

        anotherUser = new User(
                "bob",
                "bob@gmail.com",
                LocalDate.of(1999, 5, 10)
        );

        allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(anotherUser);
    }

    @Test
    void shouldUpdateProfileSuccessfullyWhenEmailAndDateOfBirthAreValid() {
        UserProfile newProfile = new UserProfile(
                "alice.new@gmail.com",
                LocalDate.of(2001, 2, 2)
        );

        User updatedUser = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(updatedUser);
        assertEquals("alice.new@gmail.com", updatedUser.getEmail());
        assertEquals(LocalDate.of(2001, 2, 2), updatedUser.getDateOfBirth());
    }

    @Test
    void shouldReturnNullWhenDateOfBirthIsInTheFuture() {
        UserProfile newProfile = new UserProfile(
                "alice.new@gmail.com",
                LocalDate.now().plusDays(1)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenNewEmailAlreadyExistsForAnotherUser() {
        UserProfile newProfile = new UserProfile(
                "bob@gmail.com",
                LocalDate.of(2001, 2, 2)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldAllowUpdateWhenNewEmailIsSameAsCurrentEmail() {
        UserProfile newProfile = new UserProfile(
                "alice@gmail.com",
                LocalDate.of(2002, 3, 3)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("alice@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2002, 3, 3), result.getDateOfBirth());
    }

    @Test
    void shouldUpdateSuccessfullyWhenEmailIsValidAndUserListIsEmpty() {
        UserProfile newProfile = new UserProfile(
                "unique@gmail.com",
                LocalDate.of(2003, 4, 4)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, Collections.emptyList());

        assertNotNull(result);
        assertEquals("unique@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2003, 4, 4), result.getDateOfBirth());
    }

    @Test
    void shouldReturnNullWhenEmailIsDuplicateAndDateOfBirthIsInTheFuture() {
        UserProfile newProfile = new UserProfile(
                "bob@gmail.com",
                LocalDate.now().plusDays(5)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenExistingUserIsNull() {
        UserProfile newProfile = new UserProfile(
                "new@gmail.com",
                LocalDate.of(2001, 1, 1)
        );

        User result = userProfileService.updateProfile(null, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenNewProfileIsNull() {
        User result = userProfileService.updateProfile(existingUser, null, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenAllUsersIsNull() {
        UserProfile newProfile = new UserProfile(
                "new@gmail.com",
                LocalDate.of(2001, 1, 1)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, null);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenDateOfBirthIsNull() {
        UserProfile newProfile = new UserProfile(
                "new@gmail.com",
                null
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenEmailIsNull() {
        UserProfile newProfile = new UserProfile(
                null,
                LocalDate.of(2001, 1, 1)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenEmailIsBlank() {
        UserProfile newProfile = new UserProfile(
                "   ",
                LocalDate.of(2001, 1, 1)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
    }

    @Test
    void shouldIgnoreNullUserInsideUserListAndStillUpdateSuccessfully() {
        allUsers.add(null);

        UserProfile newProfile = new UserProfile(
                "safe@gmail.com",
                LocalDate.of(2004, 6, 6)
        );

        User result = userProfileService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("safe@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2004, 6, 6), result.getDateOfBirth());
    }
}