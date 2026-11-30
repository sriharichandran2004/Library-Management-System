public class AddBook {
    Validation v = new Validation();
    FileManager fm = new FileManager();

    public void addBook() {
        System.out.println("\n=========================");
        System.out.println("      ADD NEW BOOK");
        System.out.println("===========================");

        int bookId = v.getInt("Enter Book ID            : ");

        if (fm.isBookIdExists(bookId)) {
            System.out.println("\nBook ID Already Exists.");
            return;
        }

        String isbn = v.getISBN("Enter ISBN Number        : ");
        String bookName = v.getString("Enter Book Name          : ");
        String authorName = v.getString("Enter Author Name        : ");
        String publisher = v.getString("Enter Publisher Name     : ");
        String category = v.getString("Enter Category           : ");
        int publishedYear = v.getYear("Enter Published Year     : ");
        double price = v.getDouble("Enter Book Price         : ");
        int totalCopies = v.getPositiveNumber("Enter Total Copies       : ");

        Book book = new Book(
                bookId, isbn, bookName, authorName, publisher,
                category, publishedYear, price, totalCopies, totalCopies, "Available");

        if (fm.saveBook(book)) {
            System.out.println("\n=========================");
            System.out.println("Book Added Successfully.");
            System.out.println("===========================");
        } else {
            System.out.println("\nFailed To Add Book.");
        }
    }
}