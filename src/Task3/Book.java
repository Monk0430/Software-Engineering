package Task3;

public class Book {
    private String title;
    private String author;
    private int year;
    private String publisher;
    private Genre genre;
    private int totalCopies;
    private int availableCopies;

    public Book(String title, String author, int year, String publisher, Genre genre, int totalCopies) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.publisher = publisher;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getPublisher() { return publisher; }
    public Genre getGenre() { return genre; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    public void borrow() {
        if (availableCopies > 0) availableCopies--;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) availableCopies++;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d, %s, %s) [%d/%d]",
                title, author, year, publisher, genre, availableCopies, totalCopies);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return title.equalsIgnoreCase(book.title) && author.equalsIgnoreCase(book.author);
    }

    @Override
    public int hashCode() {
        return title.toLowerCase().hashCode() + author.toLowerCase().hashCode();
    }
}