class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int count = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Price: " + price);
    }

    boolean search(int id) {
        return bookId == id;
    }

    boolean search(String t) {
        return title.equalsIgnoreCase(t);
    }

    Book costlier(Book other) {
        return this.price >= other.price ? this : other;
    }

    static int getCount() {
        return count;
    }
}

public class Program2 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Complete Reference", "Herbert Schildt", 650.0);
        Book b2 = new Book(102, "Head First Java", "Kathy Sierra", 720.5);
        Book b3 = new Book(103, "Effective Java", "Joshua Bloch", 580.0);

        System.out.println("--- Books ---");
        b1.display();
        b2.display();
        b3.display();

        System.out.println("\nSearch by ID 102: " + b2.search(102));
        System.out.println("Search by Title 'Effective Java': " + b3.search("Effective Java"));
        System.out.println("Search by ID 999: " + b1.search(999));

        System.out.println("\nCostlier of b1 and b2:");
        b1.costlier(b2).display();

        System.out.println("\nTotal books created: " + Book.getCount());
    }
}
