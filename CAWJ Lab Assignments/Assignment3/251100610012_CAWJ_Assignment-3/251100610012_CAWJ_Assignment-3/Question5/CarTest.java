package Question5;

import java.util.ArrayList;
import java.util.Scanner;

public class CarTest {
    private ArrayList<Car> carDatabase = new ArrayList<>();

    public void initializeCars() {
        carDatabase.add(new Car("Brezza", "VX", "02/10/2017", "White", 650500.00));
        carDatabase.add(new Car("Venue", "SX", "20/9/2018", "White", 750000.00));
        carDatabase.add(new Car("Ciaz", "VX", "15/12/2015", "White", 600000.00));
        carDatabase.add(new Car("Ecosport", "LX", "21/6/2018", "Blue", 500500.00));
        carDatabase.add(new Car("Nexon", "SX", "15/10/2019", "Green", 850500.00));
    }


    public void displayCars() {
        if (carDatabase.isEmpty()) {
            System.out.println("No cars available.");
            return;
        }
        System.out.println("Available cars:");
        for (int i = 0; i < carDatabase.size(); i++) {
            System.out.println((i + 1) + ". " + carDatabase.get(i));
        }
    }


    public void bookCar(int index) {
        if (index < 1 || index > carDatabase.size()) {
            System.out.println("Invalid car selection.");
            return;
        }
        Car bookedCar = carDatabase.remove(index - 1);
        System.out.println("Booking confirmed for:");
        System.out.println(bookedCar);
    }

    public static void main(String[] args) {
        CarTest shop = new CarTest();
        Scanner scanner = new Scanner(System.in);

        shop.initializeCars();

        while (true) {
            System.out.println("\n--- Automobile Shop Menu ---");
            System.out.println("1. Display all available cars");
            System.out.println("2. Book a car");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    shop.displayCars();
                    break;
                case 2:
                    shop.displayCars();
                    if (shop.carDatabase.isEmpty()) {
                        System.out.println("No cars to book.");
                        break;
                    }
                    System.out.print("Enter the number of the car to book: ");
                    int carIndex = scanner.nextInt();
                    scanner.nextLine();
                    shop.bookCar(carIndex);
                    break;
                case 3:
                    System.out.println("Thank you for visiting the Automobile Shop.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}
