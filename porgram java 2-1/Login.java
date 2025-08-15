import java.util.Scanner;

class LoginPage {
    public static void main(String[] args) {
        // Predefined username and password
        String validUsername = "admin";
        String validPassword = "password123";

        // Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompting user for username and password
        System.out.println("=== Login Page ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Checking if entered username and password are correct
        if (username.equals(validUsername) && password.equals(validPassword)) {
            System.out.println("Login successful! Welcome, " + username + ".");
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }

        // Closing the scanner
        scanner.close();
    }
}