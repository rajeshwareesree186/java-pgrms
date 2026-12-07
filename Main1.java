
class Vehicle {
    String vehicleNumber;
    String brand;
    double rentalPricePerDay;

    Vehicle(String vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    void displayDetails(int days) {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: " + rentalPricePerDay);
        System.out.println("Rental Days: " + days);
    }
}

class Car extends Vehicle {
    int seatingCapacity;
    String fuelType;

    Car(String vehicleNumber, String brand, double rentalPricePerDay,
        int seatingCapacity, String fuelType) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 500;
    }

    @Override
    void displayDetails(int days) {
        System.out.println("\n--- Car Details ---");
        super.displayDetails(days);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Total Rental: " + calculateRental(days));
    }
}

class Bike extends Vehicle {
    int engineCC;
    boolean helmetIncluded;

    Bike(String vehicleNumber, String brand, double rentalPricePerDay,
         int engineCC, boolean helmetIncluded) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.engineCC = engineCC;
        this.helmetIncluded = helmetIncluded;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 100;
    }

    @Override
    void displayDetails(int days) {
        System.out.println("\n--- Bike Details ---");
        super.displayDetails(days);
        System.out.println("Engine CC: " + engineCC);
        System.out.println("Helmet Included: " + helmetIncluded);
        System.out.println("Total Rental: " + calculateRental(days));
    }
}

class Bus extends Vehicle {
    int seatingCapacity;
    String busType;

    Bus(String vehicleNumber, String brand, double rentalPricePerDay,
        int seatingCapacity, String busType) {

        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
        this.busType = busType;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 1500;
    }

    @Override
    void displayDetails(int days) {
        System.out.println("\n--- Bus Details ---");
        super.displayDetails(days);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Bus Type: " + busType);
        System.out.println("Total Rental: " + calculateRental(days));
    }
}

public class Main1 {
    public static void main(String[] args) {

        Car car = new Car("AP01AB1234", "Toyota", 2000, 5, "Petrol");
        Bike bike = new Bike("AP02CD5678", "Honda", 500, 150, true);
        Bus bus = new Bus("AP03EF9012", "Volvo", 5000, 40, "Luxury");

        int days = 3;

        car.displayDetails(days);
        bike.displayDetails(days);
        bus.displayDetails(days);
    }
}
