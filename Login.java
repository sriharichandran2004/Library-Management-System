import java.util.Scanner;

public class Login {
    private final String ADMIN_USER = "admin";
    private final String ADMIN_PASS = "admin123";
    private final Scanner scanner = new Scanner(System.in);

    public boolean authenticate() {
        int attempts = 3;

        System.out.println("==========================================");
        System.out.println("      LIBRARY SYSTEM LOGIN ACCESS");
        System.out.println("==========================================");

        while (attempts > 0) {
            System.out.print("Username : ");
            String username = scanner.nextLine().trim();

            System.out.print("Password : ");
            String password = scanner.nextLine().trim(); // Visible Password Input

            if (username.equals(ADMIN_USER) && password.equals(ADMIN_PASS)) {
                System.out.println("\nLogin Successful! Welcome to the System.\n");
                return true;
            } else {
                attempts--;
                System.out.println("\nInvalid Username or Password!");
                if (attempts > 0) {
                    System.out.println("Attempts Remaining: " + attempts + "\n");
                } else {
                    System.out.println("Too many failed attempts! System Locked.");
                }
            }
        }
        return false;
    }
}