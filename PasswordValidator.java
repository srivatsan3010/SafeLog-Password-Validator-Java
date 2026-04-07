
import java.util.Scanner;

public class PasswordValidator {

    public static void main(String[] args) {

        Scanner Sc = new Scanner(System.in);
        boolean validPassword = false;

        while (!validPassword) {

            System.out.print("Enter Password: ");
            String password = Sc.nextLine();

            boolean hasUppercase = false;
            boolean hasDigit = false;
            boolean hasLength = false;

            if (password.length() >= 8) {
                hasLength = true;
            }

            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);

                if (Character.isUpperCase(ch)) {
                    hasUppercase = true;
                }

                if (Character.isDigit(ch)) {
                    hasDigit = true;
                }
            }

            if (!hasLength) {
                System.out.println("Missing requirement: Minimum 8 characters");
            }

            if (!hasUppercase) {
                System.out.println("Missing requirement: At least one uppercase letter");
            }

            if (!hasDigit) {
                System.out.println("Missing requirement: At least one digit");
            }

            if (hasLength && hasUppercase && hasDigit) {
                validPassword = true;
                System.out.println("Password Accepted");
            } else {
                System.out.println("Please try again.\n");
            }
        }
    }
}
