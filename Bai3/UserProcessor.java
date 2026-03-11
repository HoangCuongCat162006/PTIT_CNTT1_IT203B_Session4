package Session4.Bai3;

public class UserProcessor {

    public String processEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email không được null");
        }

        String normalizedEmail = email.toLowerCase();

        int atIndex = normalizedEmail.indexOf('@');

        if (atIndex == -1) {
            throw new IllegalArgumentException("Email phải chứa ký tự @");
        }

        if (atIndex == 0) {
            throw new IllegalArgumentException("Phần tên email không hợp lệ");
        }

        if (atIndex == normalizedEmail.length() - 1) {
            throw new IllegalArgumentException("Email phải có tên miền");
        }

        return normalizedEmail;
    }
}