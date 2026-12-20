import java.util.Scanner;

class Book {
    private final String title;
    private final String author;
    private final int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return title + " " + author + " " + year;
    }
}

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            String title = scanner.next();
            String author = scanner.next();
            int year = scanner.nextInt();
            books[i] = new Book(title, author, year);
        }

        for (Book book : books) {
            if (book.getYear() > 2000) {
                System.out.println(book);
            }
        }

        scanner.close();
    }
}
