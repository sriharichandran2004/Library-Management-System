public class BookStatistics {
    FileManager fm = new FileManager();

    public void showStatistics() {
        System.out.println("\n==========================================");
        System.out.println("         LIBRARY STATISTICS");
        System.out.println("==========================================");

        int totalBooks = fm.countTotalBooks();
        int issuedBooks = fm.countIssuedBooks();
        int availableBooks = fm.countAvailableBooks();

        System.out.println("Total Books           : " + totalBooks);
        System.out.println("Issued Books          : " + issuedBooks);
        System.out.println("Available Books       : " + availableBooks);

        if (totalBooks > 0) {
            double issuedPercentage = ((double) issuedBooks / totalBooks) * 100;
            double availablePercentage = ((double) availableBooks / totalBooks) * 100;

            System.out.printf("Issued Percentage     : %.2f%%\n", issuedPercentage);
            System.out.printf("Available Percentage  : %.2f%%\n", availablePercentage);
        }

        System.out.println("==========================================");

        if (availableBooks == 0 && totalBooks > 0) {
            System.out.println("All Books are Currently Issued.");
        } else if (totalBooks == 0) {
            System.out.println("Library has No Books.");
        } else {
            System.out.println("Library is Ready for Book Issue.");
        }

        System.out.println("==========================================");
    }
}