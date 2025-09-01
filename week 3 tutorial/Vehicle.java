// Base class
public class Vehicle {
    // -------- Protected Instance Variables (accessible by child classes) --------
    protected String make;
    protected String model;
    protected int year;
    protected double fuelLevel;

    // Constructor
    public Vehicle(String make, String model, int year, double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
    }

    // Common methods
    public void startVehicle() {
        System.out.println(make + " " + model + " started.");
    }

    public void stopVehicle() {
        System.out.println(make + " " + model + " stopped.");
    }

    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(make + " " + model + " refueled by " + amount + " liters. Current fuel: " + fuelLevel);
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle Info:");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Fuel Level: " + fuelLevel);
        System.out.println("-----------------------------");
    }

    // Main method for demonstration
    public static void main(String[] args) {
        // Create different vehicle objects
        Vehicle car = new Car("Toyota", "Corolla", 2020, 50, 4);
        Vehicle truck = new Truck("Volvo", "FH16", 2018, 120, 20000);
        Vehicle motorcycle = new Motorcycle("Yamaha", "R15", 2022, 15, true);

        // Store all in Vehicle array (Polymorphism)
        Vehicle[] vehicles = {car, truck, motorcycle};

        // Demonstrate polymorphic behavior
        for (Vehicle v : vehicles) {
            v.startVehicle();
            v.refuel(10);
            v.displayVehicleInfo();
            v.stopVehicle();
            System.out.println();
        }

        /*
         * Explanation:
         * 1. Reusability: The Vehicle class defines common attributes and methods (start, stop, refuel).
         *    Car, Truck, and Motorcycle reuse this logic without rewriting code.
         *
         * 2. Extensibility: If we add a new vehicle type (like Bus or ElectricCar),
         *    we only extend Vehicle and implement new specific features.
         *
         * 3. Benefits: Instead of writing duplicate code for every vehicle type,
         *    we keep shared behavior in one base class, making code cleaner, reusable, and maintainable.
         */
    }
}

// -------- Subclasses --------
class Car extends Vehicle {
    private int doors;

    public Car(String make, String model, int year, double fuelLevel, int doors) {
        super(make, model, year, fuelLevel); // reuse base constructor
        this.doors = doors;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo(); // reuse base method
        System.out.println("Doors: " + doors);
        System.out.println("-----------------------------");
    }
}

class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String make, String model, int year, double fuelLevel, double loadCapacity) {
        super(make, model, year, fuelLevel);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Load Capacity: " + loadCapacity + " kg");
        System.out.println("-----------------------------");
    }
}

class Motorcycle extends Vehicle {
    private boolean hasFairing;

    public Motorcycle(String make, String model, int year, double fuelLevel, boolean hasFairing) {
        super(make, model, year, fuelLevel);
        this.hasFairing = hasFairing;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Has Fairing: " + (hasFairing ? "Yes" : "No"));
        System.out.println("-----------------------------");
    }
}
