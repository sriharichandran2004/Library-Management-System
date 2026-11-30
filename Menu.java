public class Menu {
    private final Validation v = new Validation();
    private final AddBook adder = new AddBook();
    private final DisplayBook displayer = new DisplayBook();
    private final SearchBook searcher = new SearchBook();
    private final IssueBook issuer = new IssueBook();
    private final ReturnBook returner = new ReturnBook();
    private final FineCalculator fineCalc = new FineCalculator();
    private final UpdateBook updater = new UpdateBook();
    private final DeleteBook deleter = new DeleteBook();
    private final BookStatistics stats = new BookStatistics();

    public void displayMenu() {
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   ADVANCED LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1.  Add New Book");
            System.out.println("2.  Display All Books");
            System.out.println("3.  Search Book");
            System.out.println("4.  Issue Book");
            System.out.println("5.  Return Book");
            System.out.println("6.  Calculate Fine");
            System.out.println("7.  Update Book Details");
            System.out.println("8.  Delete Book");
            System.out.println("9.  View Library Statistics");
            System.out.println("10. Exit");
            System.out.println("==========================================");

            int choice = v.getInt("Enter Choice (1-10): ");

            switch (choice) {
                case 1 -> adder.addBook();
                case 2 -> displayer.displayAllBooks();
                case 3 -> searcher.search();
                case 4 -> issuer.issueBook();
                case 5 -> returner.returnBook();
                case 6 -> fineCalc.calculateFine();
                case 7 -> updater.updateBook();
                case 8 -> deleter.deleteBook();
                case 9 -> stats.showStatistics();
                case 10 -> {
                    System.out.println("\nExiting System... Thank You!");
                    System.exit(0);
                }
                default -> System.out.println("\nInvalid choice! Try again.");
            }
        }
    }
}