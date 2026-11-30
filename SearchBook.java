public class SearchBook {
    Validation v = new Validation();
    FileManager fm = new FileManager();

    public void search() {
        System.out.println("\n=========================");
        System.out.println("       SEARCH BOOK");
        System.out.println("===========================");

        int id = v.getInt("Enter Book ID to Search : ");
        Book b = fm.searchBookById(id);

        if (b != null) {
            b.displayBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }
}