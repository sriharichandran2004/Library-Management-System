public class DeleteBook {
    Validation v = new Validation();
    FileManager fm = new FileManager();

    public void deleteBook() {
        System.out.println("\n=========================");
        System.out.println("       DELETE BOOK");
        System.out.println("===========================");

        int bookId = v.getInt("Enter Book ID : ");
        Book book = fm.searchBookById(bookId);

        if (book == null) {
            System.out.println("\nBook Not Found.");
            return;
        }

        System.out.println("\nBook Details");
        book.displayBook();

        String choice = v.getString("Are You Sure Want To Delete? (YES/NO) : ");

        if (choice.equalsIgnoreCase("YES")) {
            if (fm.deleteBook(bookId)) {
                System.out.println("\nBook Deleted Successfully.");
            } else {
                System.out.println("\nFailed To Delete Book.");
            }
        } else {
            System.out.println("\nDelete Operation Cancelled.");
        }
    }
}