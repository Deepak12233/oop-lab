import java.util.Scanner;

class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int bookCount = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        bookCount++;
    }

    void display() {
        System.out.println("Book ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: Rs. " + price);
    }

    boolean search(int id) {
        return this.bookId == id;
    }

    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    Book getCostlierBook(Book other) {
        if (this.price >= other.price) {
            return this;
        } else {
            return other;
        }
    }

    static void displayTotalBooks() {
        System.out.println("Total number of books created: " + bookCount);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Book " + (i + 1) + ":");
            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Author: ");
            String author = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            books[i] = new Book(id, title, author, price);
        }

        System.out.println("\n--- All Book Details ---");
        for (int i = 0; i < n; i++) {
            books[i].display();
        }

        System.out.println();
        Book.displayTotalBooks();

        System.out.print("\nEnter Book ID to search: ");
        int searchId = sc.nextInt();
        sc.nextLine();
        boolean foundId = false;
        for (int i = 0; i < n; i++) {
            if (books[i].search(searchId)) {
                System.out.println("Book Found:");
                books[i].display();
                foundId = true;
                break;
            }
        }
        if (!foundId) {
            System.out.println("Book not found.");
        }

        System.out.print("\nEnter Book Title to search: ");
        String searchTitle = sc.nextLine();
        boolean foundTitle = false;
        for (int i = 0; i < n; i++) {
            if (books[i].search(searchTitle)) {
                System.out.println("Book Found:");
                books[i].display();
                foundTitle = true;
                break;
            }
        }
        if (!foundTitle) {
            System.out.println("Book not found.");
        }

        if (n >= 2) {
            System.out.println("\n--- Comparing Book 1 and Book 2 ---");
            Book costlier = books[0].getCostlierBook(books[1]);
            System.out.println("Costlier Book:");
            costlier.display();
        }

        sc.close();
    }
}
