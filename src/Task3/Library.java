package Task3;

import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private String name;
    private Map<Book, Integer> books;
    private Map<Book, Integer> available;
    private Map<String, Reader> readers;
    private Map<Reader, Set<Book>> issuedBooks;

    public Library(String name) {
        this.name = name;
        this.books = new HashMap<>();
        this.available = new HashMap<>();
        this.readers = new HashMap<>();
        this.issuedBooks = new HashMap<>();
    }


    public void addBook(Book book, int copies) {
        books.merge(book, copies, Integer::sum);
        available.merge(book, copies, Integer::sum);
    }


    public void registerReader(String name, String ticketId) {
        readers.put(ticketId, new Reader(name, ticketId));
    }


    public boolean issueBook(String ticketId, Book book) {
        Reader reader = readers.get(ticketId);
        Book actualBook = findBookExact(book);
        if (reader == null || actualBook == null) return false;
        if (available.getOrDefault(actualBook, 0) <= 0) return false;

        reader.borrowBook(actualBook);
        available.put(actualBook, available.get(actualBook) - 1);
        issuedBooks.computeIfAbsent(reader, k -> new HashSet<>()).add(actualBook);
        return true;
    }


    public boolean returnBook(String ticketId, Book book) {
        Reader reader = readers.get(ticketId);
        Book actualBook = findBookExact(book);
        if (reader == null || actualBook == null) return false;

        if (reader.getBorrowedBooks().contains(actualBook)) {
            reader.returnBook(actualBook);
            available.put(actualBook, available.get(actualBook) + 1);
            issuedBooks.getOrDefault(reader, Collections.emptySet()).remove(actualBook);
            return true;
        }
        return false;
    }


    private Book findBookExact(Book template) {
        for (Book b : books.keySet()) {
            if (b.equals(template)) return b;
        }
        return null;
    }


    public List<Book> searchByTitle(String title) {
        return books.keySet().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String author) {
        return books.keySet().stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> searchByGenre(Genre genre) {
        return books.keySet().stream()
                .filter(b -> b.getGenre() == genre)
                .collect(Collectors.toList());
    }

    public List<Book> searchByYear(int year) {
        return books.keySet().stream()
                .filter(b -> b.getYear() == year)
                .collect(Collectors.toList());
    }


    public List<Book> getAllBooksSortedByTitle() {
        return books.keySet().stream()
                .sorted(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooksSortedByAuthor() {
        return books.keySet().stream()
                .sorted(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooksSortedByYear() {
        return books.keySet().stream()
                .sorted(Comparator.comparingInt(Book::getYear))
                .collect(Collectors.toList());
    }


    public void printAllBooks() {
        System.out.println("=== Книги в библиотеке ===");
        for (Book b : books.keySet()) {
            int total = books.get(b);
            int avail = available.getOrDefault(b, 0);
            System.out.printf("%s [%d/%d]%n", b, avail, total);
        }
    }

    public void printReaderBooks(String ticketId) {
        Reader r = readers.get(ticketId);
        if (r == null) {
            System.out.println("Читатель не найден.");
            return;
        }
        System.out.println(r + " взял:");
        r.getBorrowedBooks().forEach(System.out::println);
    }

    public void printAllReaders() {
        System.out.println("=== Читатели ===");
        readers.values().forEach(System.out::println);
    }
}