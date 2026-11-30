import java.util.List;

public class DisplayBook {
    private final FileManager fm = new FileManager();

    public static void printTableBorder() {
        System.out.println(
                "+--------+-----------------+----------------------+-----------------+--------------+--------+----------+--------+--------+------------+");
    }

    public static void printHeaderRow() {
        System.out.printf("| %-6s | %-15s | %-20s | %-15s | %-12s | %-6s | %-8s | %-6s | %-6s | %-10s |%n",
                "ID", "ISBN", "Book Name", "Author", "Category", "Year", "Price(₹)", "Total", "Avail", "Status");
    }

    public void displayAllBooks() {
        List<Book> books = fm.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("\nNo books available in the library.");
            return;
        }

        System.out.println(
                "\n======================================================================================================================================");
        System.out.println("                                                      ALL BOOKS CATALOG");
        System.out.println(
                "======================================================================================================================================");

        // Header prints ONCE at top
        printTableBorder();
        printHeaderRow();
        printTableBorder();

        // Print each book row
        for (Book book : books) {
            book.displayBookRow();
        }

        // Bottom Border ONCE at end
        printTableBorder();
    }
}