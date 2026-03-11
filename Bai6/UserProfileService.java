package Session4.Bai6;

import java.time.LocalDate;
import java.util.List;

public class UserProfileService {

    public User updateProfile(User existingUser, UserProfile newProfile, List<User> allUsers) {
        if (existingUser == null || newProfile == null || allUsers == null) {
            return null;
        }

        if (newProfile.getDateOfBirth() == null || newProfile.getDateOfBirth().isAfter(LocalDate.now())) {
            return null;
        }

        String newEmail = newProfile.getEmail();
        if (newEmail == null || newEmail.isBlank()) {
            return null;
        }

        for (User user : allUsers) {
            if (user == null) {
                continue;
            }

            boolean isAnotherUser = user != existingUser;
            boolean isDuplicateEmail = newEmail.equalsIgnoreCase(user.getEmail());

            if (isAnotherUser && isDuplicateEmail) {
                return null;
            }
        }

        existingUser.setEmail(newEmail);
        existingUser.setDateOfBirth(newProfile.getDateOfBirth());

        return existingUser;
    }
}