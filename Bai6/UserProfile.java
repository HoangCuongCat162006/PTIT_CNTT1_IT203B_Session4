package Session4.Bai6;

import java.time.LocalDate;

public class UserProfile {
    private String email;
    private LocalDate dateOfBirth;

    public UserProfile(String email, LocalDate dateOfBirth) {
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
}