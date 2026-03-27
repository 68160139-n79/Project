import javax.swing.*;

public class MainGUI {
    static Library library = new Library();

    public static void main(String[] args) {

        while (true) {
            String menu = JOptionPane.showInputDialog(
                    "===== Library System =====\n" +
                            "1. Add Book\n" +
                            "2. Register Member\n" +
                            "3. Borrow Book\n" +
                            "4. Return Book\n" +
                            "5. Show Books\n" +
                            "6. Exit\n" +
                            "Select option:"
            );

            if (menu == null) break;

            switch (menu) {
                case "1" -> addBook();
                case "2" -> addMember();
                case "3" -> borrowBook();
                case "4" -> returnBook();
                case "5" -> showBooks();
                case "6" -> {
                    JOptionPane.showMessageDialog(null, "Exiting program...");
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid option");
            }
        }
    }

    static void addBook() {
        String title = JOptionPane.showInputDialog("Enter book title:");
        String author = JOptionPane.showInputDialog("Enter author:");
        String type = JOptionPane.showInputDialog("Type (1 = Novel, 2 = TextBook):");

        Book book;
        if ("1".equals(type)) {
            book = new Novel(title, author);
        } else {
            book = new TextBook(title, author);
        }

        library.addBook(book);
        JOptionPane.showMessageDialog(null, "Book added successfully");
    }

    static void addMember() {
        String name = JOptionPane.showInputDialog("Enter member name:");
        library.addMember(new Member(name));
        JOptionPane.showMessageDialog(null, "Member registered successfully");
    }

    static void borrowBook() {
        String name = JOptionPane.showInputDialog("Enter member name:");
        String title = JOptionPane.showInputDialog("Enter book title:");
        library.borrowBook(name, title);
    }

    static void returnBook() {
        String name = JOptionPane.showInputDialog("Enter member name:");
        String title = JOptionPane.showInputDialog("Enter book title:");
        library.returnBook(name, title);
    }

    static void showBooks() {
        String result = library.getAllBooks();
        JOptionPane.showMessageDialog(null, result);
    }
}