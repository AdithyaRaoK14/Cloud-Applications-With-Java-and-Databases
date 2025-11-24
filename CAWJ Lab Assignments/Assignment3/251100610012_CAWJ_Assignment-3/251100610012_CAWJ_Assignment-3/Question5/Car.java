package Question5;

public class Car {
    private String name;
    private String model;
    private String yearOfPurchase;
    private String color;
    private double price;

    public Car(String name, String model, String yearOfPurchase, String color, double price) {
        this.name = name;
        this.model = model;
        this.yearOfPurchase = yearOfPurchase;
        this.color = color;
        this.price = price;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getYearOfPurchase() { return yearOfPurchase; }
    public void setYearOfPurchase(String yearOfPurchase) { this.yearOfPurchase = yearOfPurchase; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Car Name: " + name + ", Model: " + model + ", Year: " + yearOfPurchase +
                ", Color: " + color + ", Price: INR " + String.format("%,.2f", price);
    }
}
