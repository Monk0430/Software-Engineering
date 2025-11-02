package Task3;

public class Main {
    public static void main(String[] args) {
        Library library = new Library("Городская библиотека");

        library.addBook(new Book("1984", "Джордж Оруэлл", 1949, "Secker & Warburg", Genre.SCIENCE_FICTION, 3), 3);
        library.addBook(new Book("Гарри Поттер", "Дж. К. Роулинг", 1997, "Bloomsbury", Genre.FANTASY, 5), 5);
        library.addBook(new Book("Убийство в Восточном экспрессе", "Агата Кристи", 1934, "Collins", Genre.MYSTERY, 2), 2);

        library.registerReader("Иван Иванов", "R001");
        library.registerReader("Мария Петрова", "R002");

        Book book1 = new Book("1984", "Джордж Оруэлл", 0, "", null, 0);
        library.issueBook("R001", book1);

        Book book2 = new Book("Гарри Поттер", "Дж. К. Роулинг", 0, "", null, 0);
        library.issueBook("R002", book2);

        library.printAllBooks();
        System.out.println();

        library.printReaderBooks("R001");
        System.out.println();

        System.out.println("Поиск по автору 'Роулинг':");
        library.searchByAuthor("Роулинг").forEach(System.out::println);
        System.out.println();

        System.out.println("Сортировка по году:");
        library.getAllBooksSortedByYear().forEach(System.out::println);
    }
}