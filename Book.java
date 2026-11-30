public class Book {
    private int bookId;
    private String isbn;
    private String bookName;
    private String authorName;
    private String publisher;
    private String category;
    private int publishedYear;
    private double price;
    private int totalCopies;
    private int availableCopies;
    private String status;

    public Book() {
    }

    public Book(int bookId, String isbn, String bookName, String authorName,
            String publisher, String category, int publishedYear,
            double price, int totalCopies, int availableCopies, String status) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publisher = publisher;
        this.category = category;
        this.publishedYear = publishedYear;
        this.price = price;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.status = status;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Prints single row inside table
    public void displayBookRow() {
        System.out.printf("| %-6d | %-15s | %-20s | %-15s | %-12s | %-6d | %-8.2f | %-6d | %-6d | %-10s |%n",
                bookId,
                truncate(isbn, 15),
                truncate(bookName, 20),
                truncate(authorName, 15),
                truncate(category, 12),
                publishedYear,
                price,
                totalCopies,
                availableCopies,
                status);
    }

    private String truncate(String text, int length) {
        if (text == null)
            return "";
        if (text.length() <= length)
            return text;
        return text.substring(0, length - 3) + "...";
    }

    // Single book view (used by SearchBook)
    public void displayBook() {
        DisplayBook.printTableBorder();
        DisplayBook.printHeaderRow();
        DisplayBook.printTableBorder();
        displayBookRow();
        DisplayBook.printTableBorder();
    }

    public static Book fromCSV(String csvLine) {
        String[] data = csvLine.split(",");
        if (data.length < 11)
            return null;
        return new Book(
                Integer.parseInt(data[0].trim()),
                data[1].trim(),
                data[2].trim(),
                data[3].trim(),
                data[4].trim(),
                data[5].trim(),
                Integer.parseInt(data[6].trim()),
                Double.parseDouble(data[7].trim()),
                Integer.parseInt(data[8].trim()),
                Integer.parseInt(data[9].trim()),
                data[10].trim());
    }

    @Override
    public String toString() {
        return bookId + "," + isbn + "," + bookName + "," + authorName + "," +
                publisher + "," + category + "," + publishedYear + "," + price + "," +
                totalCopies + "," + availableCopies + "," + status;
    }
}