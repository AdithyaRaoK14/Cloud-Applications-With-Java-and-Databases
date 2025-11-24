package Question6;

import java.util.Scanner;

public class TestShapes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shape currentShape = null;

        while (true) {
            System.out.println("\n--- Shape Menu ---");
            System.out.println("1. Create Shape");
            System.out.println("2. Create Circle");
            System.out.println("3. Create Rectangle");
            System.out.println("4. Create Square");
            System.out.println("5. Display Shape Details");
            System.out.println("6. Update Color");
            System.out.println("7. Update Filled");
            System.out.println("8. Update Dimensions");
            System.out.println("9. Calculate Area");
            System.out.println("10. Calculate Perimeter");
            System.out.println("11. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    currentShape = new Shape();
                    System.out.println("Created default Shape.");
                    break;

                case 2:
                    System.out.print("Enter radius: ");
                    double radius = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter color: ");
                    String cColor = scanner.nextLine();
                    System.out.print("Is filled? (true/false): ");
                    boolean cFilled = scanner.nextBoolean();
                    scanner.nextLine();

                    currentShape = new Circle(radius, cColor, cFilled);
                    System.out.println("Created Circle.");
                    break;

                case 3:
                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();
                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter color: ");
                    String rColor = scanner.nextLine();
                    System.out.print("Is filled? (true/false): ");
                    boolean rFilled = scanner.nextBoolean();
                    scanner.nextLine();

                    currentShape = new Rectangle(width, length, rColor, rFilled);
                    System.out.println("Created Rectangle.");
                    break;

                case 4:
                    System.out.print("Enter side: ");
                    double side = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter color: ");
                    String sColor = scanner.nextLine();
                    System.out.print("Is filled? (true/false): ");
                    boolean sFilled = scanner.nextBoolean();
                    scanner.nextLine();

                    currentShape = new Square(side, sColor, sFilled);
                    System.out.println("Created Square.");
                    break;

                case 5:
                    if (currentShape == null) {
                        System.out.println("No shape created yet.");
                    } else {
                        System.out.println(currentShape.toString());
                    }
                    break;

                case 6:
                    if (currentShape == null) {
                        System.out.println("Create a shape first.");
                    } else {
                        System.out.print("Enter new color: ");
                        String newColor = scanner.nextLine();
                        currentShape.setColor(newColor);
                        System.out.println("Color updated.");
                    }
                    break;

                case 7:
                    if (currentShape == null) {
                        System.out.println("Create a shape first.");
                    } else {
                        System.out.print("Is filled? (true/false): ");
                        boolean newFilled = scanner.nextBoolean();
                        scanner.nextLine();
                        currentShape.setFilled(newFilled);
                        System.out.println("Filled status updated.");
                    }
                    break;

                case 8:
                    if (currentShape == null) {
                        System.out.println("Create a shape first.");
                    } else if (currentShape instanceof Circle) {
                        Circle circle = (Circle) currentShape;
                        System.out.print("Enter new radius: ");
                        double newRadius = scanner.nextDouble();
                        scanner.nextLine();
                        circle.setRadius(newRadius);
                        System.out.println("Radius updated.");
                    } else if (currentShape instanceof Square) {
                        Square square = (Square) currentShape;
                        System.out.print("Enter new side: ");
                        double newSide = scanner.nextDouble();
                        scanner.nextLine();
                        square.setSide(newSide);
                        System.out.println("Side updated.");
                    } else if (currentShape instanceof Rectangle) {
                        Rectangle rectangle = (Rectangle) currentShape;
                        System.out.print("Enter new width: ");
                        double newWidth = scanner.nextDouble();
                        System.out.print("Enter new length: ");
                        double newLength = scanner.nextDouble();
                        scanner.nextLine();
                        rectangle.setWidth(newWidth);
                        rectangle.setLength(newLength);
                        System.out.println("Width and Length updated.");
                    } else {
                        System.out.println("This shape has no dimensions to update.");
                    }
                    break;

                case 9:
                    if (currentShape == null) {
                        System.out.println("Create a shape first.");
                    } else if (currentShape instanceof Circle) {
                        Circle c = (Circle) currentShape;
                        System.out.println("Area: " + c.getArea());
                    } else if (currentShape instanceof Rectangle) {
                        Rectangle r = (Rectangle) currentShape;
                        System.out.println("Area: " + r.getArea());
                    } else {
                        System.out.println("Area not defined for this shape.");
                    }
                    break;

                case 10:
                    if (currentShape == null) {
                        System.out.println("Create a shape first.");
                    } else if (currentShape instanceof Circle) {
                        Circle c = (Circle) currentShape;
                        System.out.println("Perimeter: " + c.getPerimeter());
                    } else if (currentShape instanceof Rectangle) {
                        Rectangle r = (Rectangle) currentShape;
                        System.out.println("Perimeter: " + r.getPerimeter());
                    } else {
                        System.out.println("Perimeter not defined for this shape.");
                    }
                    break;

                case 11:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
