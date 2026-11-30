import java.util.Scanner;

public class Validation {
    private final Scanner scanner = new Scanner(System.in);

    public int getInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer! Try again.");
            }
        }
    }

    public double getDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val >= 0)
                    return val;
                System.out.println("Price cannot be negative!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
            }
        }
    }

    public String getString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty())
                return input;
            System.out.println("Field cannot be empty!");
        }
    }

    public String getISBN(String prompt) {
        while (true) {
            String isbn = getString(prompt);
            if (isbn.matches("^[0-9A-Za-z.-]+$"))
                return isbn;
            System.out.println("Invalid ISBN format!");
        }
    }

    public int getYear(String prompt) {
        while (true) {
            int year = getInt(prompt);
            if (year > 1000 && year <= 2026)
                return year;
            System.out.println("Enter valid year (1001-2026).");
        }
    }

    public int getPositiveNumber(String prompt) {
        while (true) {
            int val = getInt(prompt);
            if (val > 0)
                return val;
            System.out.println("Must be greater than 0!");
        }
    }
}