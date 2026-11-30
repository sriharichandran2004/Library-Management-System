public class UpdateBook {
    private final Validation v = new Validation();
    private final FileManager fm = new FileManager();

    public void updateBook() {
        System.out.println("\n=========================");
        System.out.println("       UPDATE BOOK");
        System.out.println("===========================");

        int bookId = v.getInt("Enter Book ID to Update : ");
        Book book = fm.searchBookById(bookId);

        if (book == null) {
            System.out.println("\nBook Not Found.");
            return;
        }

        System.out.println("\nCurrent Book Details:");
        book.displayBook();

        System.out.println("\nSelect Field to Update:");
        System.out.println("1. Book Name");
        System.out.println("2. Author Name");
        System.out.println("3. Price");
        System.out.println("4. Total Copies");
        System.out.println("5. Cancel");

        int choice = v.getInt("Enter Choice : ");

        switch (choice) {
            case 1 -> book.setBookName(v.getString("Enter New Book Name : "));
            case 2 -> book.setAuthorName(v.getString("Enter New Author Name : "));
            case 3 -> book.setPrice(v.getDouble("Enter New Price : "));
            case 4 -> {
                int newTotal = v.getPositiveNumber("Enter New Total Copies : ");
                int diff = newTotal - book.getTotalCopies();
                book.setTotalCopies(newTotal);
                book.setAvailableCopies(book.getAvailableCopies() + diff);
                if (book.getAvailableCopies() > 0)
                    book.setStatus("Available");
            }
            case 5 -> {
                System.out.println("Update Cancelled.");
                return;
            }
            default -> {
                System.out.println("Invalid Choice.");
                return;
            }
        }

        var books = fm.getAllBooks();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId() == bookId) {
                books.set(i, book);
                break;
            }
        }

        if (fm.saveAllBooks(books)) {
            System.out.println("\nBook Updated Successfully.");
        } else {
            System.out.println("\nFailed to Update Book.");
        }
    }
}