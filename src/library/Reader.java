package library;

public class Reader {
    private String name;
    private int age;
    private int books;

    public Reader() {
        this("Unknown", 0, 0);
    }

    public Reader(String name, int age, int books) {
        this.name = name;
        setAge(age);
        setBooks(books);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public int getBooks() {
        return books;
    }

    public void setBooks(int books) {
        if (books >= 0 && books <= 3) {
            this.books = books;
        }
    }

    public boolean canBorrow() {
        return books < 3;
    }

    public void takeBook(Book book) {
        if (canBorrow() && book.getAvailable()) {
            book.borrow();
            books++;
        }
    }
}