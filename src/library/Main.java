package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book();
        Book b2 = new Book("Harry Potter", 5000, true);
        Book b3 = new Book("Java", 3000, true);

        Reader r1 = new Reader("Arman", 18, 0);
        Reader r2 = new Reader();

        r2.setName("Ali");
        r2.setAge(19);
        r2.setBooks(3);

        Library l1 = new Library("AITU Library", 100, 2);
        Library l2 = new Library();

        l2.setName("City Library");
        l2.setMaxBooks(50);
        l2.setBooks(10);

        System.out.println("Enter book name:");
        b1.setTitle(sc.nextLine());

        System.out.println("Enter price:");
        b1.setPrice(sc.nextDouble());

        System.out.println(b1.getTitle());
        System.out.println("Price: " + b1.getPrice());

        b1.setPrice(4000);

        System.out.println("Price: " + b1.getPrice());
        System.out.println("Discount: " + b1.discount());

        System.out.println(r1.getName());
        System.out.println("Age: " + r1.getAge());
        System.out.println("Can borrow: " + r1.canBorrow());

        System.out.println("Available: " + b1.getAvailable());
        System.out.println("Books: " + r1.getBooks());

        r1.takeBook(b1);

        System.out.println("Available: " + b1.getAvailable());
        System.out.println("Books: " + r1.getBooks());

        r1.takeBook(b1);

        System.out.println("Books: " + r1.getBooks());

        b1.setAvailable(true);
        r1.setBooks(0);

        System.out.println("Available: " + b1.getAvailable());

        System.out.println(r2.getName());
        System.out.println("Age: " + r2.getAge());
        System.out.println("Books: " + r2.getBooks());
        System.out.println("Can borrow: " + r2.canBorrow());

        System.out.println(l1.getName());
        System.out.println("Max books: " + l1.getMaxBooks());
        System.out.println("Free space: " + l1.freeSpace());
        System.out.println("Books: " + l1.getBooks());

        l1.addBook();

        System.out.println("Books: " + l1.getBooks());

        System.out.println(l2.getName());
        System.out.println("Max books: " + l2.getMaxBooks());
        System.out.println("Books: " + l2.getBooks());

        Book[] books = {b1, b2, b3};

        for (int i = 0; i < books.length; i++) {
            System.out.println(books[i].getTitle());
            System.out.println(books[i].getPrice());
        }

        System.out.println("Created books: " + Book.getCount());

        sc.close();
    }
}