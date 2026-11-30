public class IssueBook {
    private final Validation v = new Validation();
    private final FileManager fm = new FileManager();

    public void issueBook() {
        System.out.println("\n=========================");
        System.out.println("        ISSUE BOOK");
        System.out.println("===========================");

        int bookId = v.getInt("Enter Book ID to Issue  : ");
        Book book = fm.searchBookById(bookId);

        if (book == null) {
            System.out.println("\nBook Not Found.");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("\nSorry! No copies available for this book.");
            return;
        }

        int studentId = v.getInt("Enter Student ID         : ");

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        if (book.getAvailableCopies() == 0) {
            book.setStatus("Not Available");
        }

        var books = fm.getAllBooks();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId() == bookId) {
                books.set(i, book);
                break;
            }
        }

        if (fm.saveAllBooks(books)) {
            System.out.println("\n==========================================");
            System.out.println("Book Issued Successfully to Student ID: " + studentId);
            System.out.println("Issue Date : " + DateUtil.getCurrentDate());
            System.out.println("Due Date   : " + DateUtil.getDueDate());
            System.out.println("==========================================");
        } else {
            System.out.println("\nFailed to Issue Book.");
        }
    }
}