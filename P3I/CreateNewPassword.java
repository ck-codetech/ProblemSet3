package P3I;
import java.util.Scanner;

public class CreateNewPassword {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean goodPassword = false;
        boolean hasSpecialChar = false;

        while (goodPassword = false) {
            System.out.print("Enter your new password: ");
            String password = scanner.nextLine();

            if (password.length() < 6) {
                System.out.println("Password rejected: Must be at least 6 characters long.\n");
                continue;
            }

            for (int i = 0; i < password.length(); i++) {
                String oneLetter = password.substring(i, i + 1);

                if (oneLetter.equals("+") || 
                    oneLetter.equals("-") || 
                    oneLetter.equals("*") || 
                    oneLetter.equals("/") || 
                    oneLetter.equals("@")) {
                    hasSpecialChar = true;
                    break;
                }
            }

            if (hasSpecialChar = false) {
                System.out.println("Password rejected: Must contain at least one special character (+, -, *, /, @).\n");
            } else {
                System.out.println("Password accepted!");
                goodPassword = true;
            }
        }

        scanner.close();
    }
}