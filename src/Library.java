import java.util.*;
import javax.swing.*;

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public String getAllBooks() {
        if (books.isEmpty()) return "No books available";

        StringBuilder sb = new StringBuilder();
        for (Book b : books) {
            sb.append(b.getTitle())
                    .append(b.isBorrowed() ? " (Borrowed)" : " (Available)")
                    .append("\n");
        }
        return sb.toString();
    }

    public void borrowBook(String name, String title) {
        JOptionPane.showMessageDialog(null, "Borrow function not implemented yet");
    }

    public void returnBook(String name, String title) {
        JOptionPane.showMessageDialog(null, "Return function not implemented yet");
    }
}
