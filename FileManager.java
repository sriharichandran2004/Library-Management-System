import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String FILE_NAME = "books.txt";

    public FileManager() {
        File file = new File(FILE_NAME);
        try {
            if (!file.exists())
                file.createNewFile();
        } catch (IOException e) {
            System.out.println("Database file creation error!");
        }
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Book book = Book.fromCSV(line);
                    if (book != null)
                        books.add(book);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading database!");
        }
        return books;
    }

    public boolean saveBook(Book book) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(book.toString());
            writer.newLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean saveAllBooks(List<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
            for (Book b : books) {
                writer.write(b.toString());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean isBookIdExists(int bookId) {
        return searchBookById(bookId) != null;
    }

    public Book searchBookById(int bookId) {
        for (Book b : getAllBooks()) {
            if (b.getBookId() == bookId)
                return b;
        }
        return null;
    }

    public boolean deleteBook(int bookId) {
        List<Book> books = getAllBooks();
        boolean removed = books.removeIf(b -> b.getBookId() == bookId);
        return removed && saveAllBooks(books);
    }

    public int countTotalBooks() {
        return getAllBooks().stream().mapToInt(Book::getTotalCopies).sum();
    }

    public int countAvailableBooks() {
        return getAllBooks().stream().mapToInt(Book::getAvailableCopies).sum();
    }

    public int countIssuedBooks() {
        return countTotalBooks() - countAvailableBooks();
    }
}