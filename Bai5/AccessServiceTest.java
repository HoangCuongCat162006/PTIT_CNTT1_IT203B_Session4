package Session4.Bai5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccessServiceTest {

    private AccessService accessService;
    private User admin;
    private User moderator;
    private User normalUser;

    @BeforeEach
    void setUp() {
        accessService = new AccessService();

        admin = new User("admin01", Role.ADMIN);
        moderator = new User("mod01", Role.MODERATOR);
        normalUser = new User("user01", Role.USER);
    }

    @AfterEach
    void tearDown() {
        admin = null;
        moderator = null;
        normalUser = null;
        accessService = null;
    }

    // Top-Down: test ADMIN trước

    @Test
    void shouldAllowAdminToDeleteUser() {
        boolean result = accessService.canPerformAction(admin, Action.DELETE_USER);
        System.out.println("ADMIN - DELETE_USER: " + result);

        assertTrue(result);
    }

    @Test
    void shouldAllowAdminToLockUser() {
        boolean result = accessService.canPerformAction(admin, Action.LOCK_USER);
        System.out.println("ADMIN - LOCK_USER: " + result);

        assertTrue(result);
    }

    @Test
    void shouldAllowAdminToViewProfile() {
        boolean result = accessService.canPerformAction(admin, Action.VIEW_PROFILE);
        System.out.println("ADMIN - VIEW_PROFILE: " + result);

        assertTrue(result);
    }

    // Sau đó test MODERATOR

    @Test
    void shouldNotAllowModeratorToDeleteUser() {
        boolean result = accessService.canPerformAction(moderator, Action.DELETE_USER);
        System.out.println("MODERATOR - DELETE_USER: " + result);

        assertFalse(result);
    }

    @Test
    void shouldAllowModeratorToLockUser() {
        boolean result = accessService.canPerformAction(moderator, Action.LOCK_USER);
        System.out.println("MODERATOR - LOCK_USER: " + result);

        assertTrue(result);
    }

    @Test
    void shouldAllowModeratorToViewProfile() {
        boolean result = accessService.canPerformAction(moderator, Action.VIEW_PROFILE);
        System.out.println("MODERATOR - VIEW_PROFILE: " + result);

        assertTrue(result);
    }

    // Cuối cùng test USER

    @Test
    void shouldNotAllowUserToDeleteUser() {
        boolean result = accessService.canPerformAction(normalUser, Action.DELETE_USER);
        System.out.println("USER - DELETE_USER: " + result);

        assertFalse(result);
    }

    @Test
    void shouldNotAllowUserToLockUser() {
        boolean result = accessService.canPerformAction(normalUser, Action.LOCK_USER);
        System.out.println("USER - LOCK_USER: " + result);

        assertFalse(result);
    }

    @Test
    void shouldAllowUserToViewProfile() {
        boolean result = accessService.canPerformAction(normalUser, Action.VIEW_PROFILE);
        System.out.println("USER - VIEW_PROFILE: " + result);

        assertTrue(result);
    }
}