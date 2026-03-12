import java.util.Scanner;

// Parent class
class Vehicle {
    String brand;
    String model;
    int year;

    // Constructor to initialize fields
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display vehicle details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

// Child class
class Car extends Vehicle {
    String fuelType;

    // Constructor that initializes both local and inherited fields
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // Calls the parent constructor
        this.fuelType = fuelType;
    }

    // Overriding the method to include fuelType
    @Override
    public void displayDetails() {
        super.displayDetails(); // Calls the parent's display method
        System.out.println("Fuel Type: " + fuelType);
    }
}

// Main class
public class Showroom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Fixed typo here

        // Prompting the user for input
        System.out.print("Enter Brand: ");
        String brand = input.nextLine();

        System.out.print("Enter Model: ");
        String model = input.nextLine();

        System.out.print("Enter Year: ");
        int year = input.nextInt();
        input.nextLine(); // Consume the leftover newline

        System.out.print("Enter Fuel Type: ");
        String fuelType = input.nextLine();

        // Instantiate Car object
        Car myCar = new Car(brand, model, year, fuelType);

        // Display the results
        System.out.println("\n--- Car Details in Showroom ---");
        myCar.displayDetails();

        input.close();
    }
}