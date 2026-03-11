package Session4.Bai4;

public class PasswordService {

    public String evaluatePasswordStrength(String password) {
        if (password == null || password.length() < 8) {
            return "Yếu";
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecialCharacter = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else {
                hasSpecialCharacter = true;
            }
        }

        int count = 0;
        if (hasUppercase) count++;
        if (hasLowercase) count++;
        if (hasDigit) count++;
        if (hasSpecialCharacter) count++;

        if (count == 4) {
            return "Mạnh";
        }

        if (count == 3) {
            return "Trung bình";
        }

        return "Yếu";
    }
}