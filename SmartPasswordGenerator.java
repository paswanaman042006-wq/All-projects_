import java.util.Scanner;
import java.util.Random;

class SmartPasswordGenerator {

    // Method to generate password
    public static String generatePassword(String name, String pan, String dob) {

        String firstPart = name.substring(0, 2).toUpperCase();
        String secondPart = pan.substring(0, 4).toLowerCase();
        String thirdPart = dob.replace("/", "");

        String symbols = "@#$%&*!";
        Random random = new Random();

        char symbol = symbols.charAt(random.nextInt(symbols.length()));
        int number = random.nextInt(90) + 10;

        return firstPart + secondPart + thirdPart + symbol + number;
    }

    // Method to check password strength
    public static String checkStrength(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSymbol = true;
            }
        }

        int score = 0;

        if (hasUpper)
            score++;
        if (hasLower)
            score++;
        if (hasDigit)
            score++;
        if (hasSymbol)
            score++;
        if (password.length() >= 12)
            score++;

        if (score <= 2) {
            return "Weak";
        } else if (score <= 4) {
            return "Medium";
        } else {
            return "Strong";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of users: ");
        int users = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= users; i++) {

            System.out.println("\n===== User " + i + " =====");

            System.out.print("Enter  Name: ");
            String name = sc.nextLine();

            System.out.print("Enter PAN Number: ");
            String pan = sc.nextLine();

            System.out.print("Enter Date of Birth (DD/MM/YYYY): ");
            String dob = sc.nextLine();

            // Validation
            if (name.length() < 2 || pan.length() < 4) {
                System.out.println("Invalid input! Try again.");
                continue;
            }

            String password = generatePassword(name, pan, dob);

            System.out.println("Generated Password: " + password);

            String strength = checkStrength(password);

            System.out.println("Password Strength: " + strength);
        }

        System.out.println("\nApplication Finished.");

        sc.close();
    }
}