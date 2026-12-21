package library;

public class Book {
    private String title;
    private double price;
    private boolean available;

    private static int count = 0;

    public Book() {
        this("Unknown", 0, true);
    }

    public Book(String title, double price, boolean available) {
        this.title = title;
        setPrice(price);
        this.available = available;
        count++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public boolean getAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double discount() {
        return price * 0.9;
    }

    public void borrow() {
        available = false;
    }

    public static int getCount() {
        return count;
    }
}