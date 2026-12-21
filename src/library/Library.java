package library;

public class Library {
    private String name;
    private int maxBooks;
    private int books;

    public Library() {
        this("Unknown", 100, 0);
    }

    public Library(String name, int maxBooks, int books) {
        this.name = name;
        setMaxBooks(maxBooks);
        setBooks(books);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    public void setMaxBooks(int maxBooks) {
        if (maxBooks >= books) {
            this.maxBooks = maxBooks;
        }
    }

    public int getBooks() {
        return books;
    }

    public void setBooks(int books) {
        if (books >= 0 && books <= maxBooks) {
            this.books = books;
        }
    }

    public int freeSpace() {
        return maxBooks - books;
    }

    public void addBook() {
        if (books < maxBooks) {
            books++;
        }
    }
}