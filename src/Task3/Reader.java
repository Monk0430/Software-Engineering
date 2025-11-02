package Task3;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String name;
    private String ticketId;
    private List<Book> borrowedBooks;

    public Reader(String name, String ticketId) {
        this.name = name;
        this.ticketId = ticketId;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getTicketId() { return ticketId; }
    public List<Book> getBorrowedBooks() { return new ArrayList<>(borrowedBooks); }

    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.borrow();
            borrowedBooks.add(book);
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.returnBook();
        }
    }

    @Override
    public String toString() {
        return "Читатель: " + name + " (Билет: " + ticketId + ")";
    }
}