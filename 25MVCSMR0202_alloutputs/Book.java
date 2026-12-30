package practical_qus;

public class Book {
    private String title;
    private String author;
    private double price;
    private int pages;

    // 1. Default constructor
    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 0.0;
        this.pages = 0;
    }
    public Book(String title, String author, double price, int pages) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
    }
    public Book(String title, String author) {
        this(title, author, 0.0, 0);
    }
    public Book(String title, String author, double price) {
        this(title, author, price, 0);
    }

    public void displayInfo() {
        System.out.printf("Book[title='%s', author='%s', price=%.2f, pages=%d]%n",
                title, author, price, pages);
    }
}


