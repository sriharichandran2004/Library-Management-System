public class FineCalculator {
    private final Validation v = new Validation();

    public void calculateFine() {
        System.out.println("\n=========================");
        System.out.println("     FINE CALCULATOR");
        System.out.println("===========================");

        String dueDate = v.getString("Enter Due Date (e.g., 22.08.2026)   : ");
        String returnDate = v.getString("Enter Return Date (e.g., 25.08.2026): ");

        int lateDays = DateUtil.getLateDays(dueDate, returnDate);

        while (lateDays == -1) {
            System.out.println("\nInvalid Date Format! Try again.");
            dueDate = v.getString("Enter Due Date (e.g., 22.08.2026)   : ");
            returnDate = v.getString("Enter Return Date (e.g., 25.08.2026): ");
            lateDays = DateUtil.getLateDays(dueDate, returnDate);
        }

        System.out.println("\n--------------------------------");
        if (lateDays > 0) {
            int fineAmount = DateUtil.calculateFine(lateDays);
            System.out.println("Status          : OVERDUE");
            System.out.println("Total Late Days : " + lateDays + " Days");
            System.out.println("Fine Per Day    : ₹10");
            System.out.println("Total Fine      : ₹" + fineAmount);
        } else {
            System.out.println("Status          : NO FINE");
            System.out.println("Book returned on or before due date.");
        }
        System.out.println("--------------------------------");
    }
}