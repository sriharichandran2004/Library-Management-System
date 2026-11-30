public class ReturnBook {
    private final Validation v = new Validation();
    private final FileManager fm = new FileManager();

    public void returnBook() {
        System.out.println("\n=========================");
        System.out.println("       RETURN BOOK");
        System.out.println("===========================");

        int bookId = v.getInt("Enter Book ID to Return : ");
        Book book = fm.searchBookById(bookId);

        if (book == null) {
            System.out.println("\nBook Not Found.");
            return;
        }

        if (book.getAvailableCopies() >= book.getTotalCopies()) {
            System.out.println("\nThis book was not issued or all copies are already returned.");
            return;
        }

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
            int fine = DateUtil.calculateFine(lateDays);
            System.out.println("OVERDUE STATUS : LATE RETURN");
            System.out.println("Total Late Days: " + lateDays + " Days");
            System.out.println("Fine Per Day   : ₹10");
            System.out.println("Total Fine     : ₹" + fine);
        } else {
            System.out.println("RETURN STATUS  : ON TIME");
            System.out.println("No Fine Calculated.");
        }
        System.out.println("--------------------------------");

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        book.setStatus("Available");

        var books = fm.getAllBooks();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId() == bookId) {
                books.set(i, book);
                break;
            }
        }

        if (fm.saveAllBooks(books)) {
            System.out.println("\nBook Returned Successfully!");
        } else {
            System.out.println("\nFailed to Process Return.");
        }
    }
}