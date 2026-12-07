
interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car started using key ignition.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car is accelerating smoothly.");
    }
}

class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike started using self-start.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped using hand brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike is accelerating quickly.");
    }
}

class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric scooter started using power button.");
    }

    @Override
    public void stop() {
        System.out.println("Electric scooter stopped using electric brakes.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric scooter is accelerating silently.");
    }
}

public class Main8 {
    public static void main(String[] args) {

        VehicleControl vehicle;

        System.out.println("--- Car ---");
        vehicle = new Car();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();

        System.out.println("\n--- Bike ---");
        vehicle = new Bike();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();

        System.out.println("\n--- Electric Scooter ---");
        vehicle = new ElectricScooter();
        vehicle.start();
        vehicle.accelerate();
        vehicle.stop();
    }
}
