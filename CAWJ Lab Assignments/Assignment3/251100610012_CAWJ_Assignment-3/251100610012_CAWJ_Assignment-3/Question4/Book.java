package Question4;

public class Book {

    // Variables
    private String name;
    private Author author;
    private double price;
    private int qty;
    private String publisher;

    // Constructors
    public Book(String name, Author author, double price, String publisher) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.publisher = publisher;
        this.qty = 10; // default quantity
    }

    public Book(String name, Author author, double price, String publisher, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.publisher = publisher;
        this.qty = qty;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getPublisher() {
        return publisher;
    }

    @Override
    public String toString() {
        return "Book[name=" + name + ", " + author.toString() + ", price=" + price + ", qty=" + qty + ", publisher=" + publisher + "]";
    }
}
