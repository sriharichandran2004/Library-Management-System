public class Main {
    public static void main(String[] args) {
        Login login = new Login();

        
        if (login.authenticate()) {
            Menu menu = new Menu();
            menu.displayMenu();
        } else {
            System.out.println("Access Denied. Program Exited.");
        }
    }
}