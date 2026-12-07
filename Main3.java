
class DeliveryEmployee {
    int employeeId;
    String name;
    double baseSalary;

    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displaySalaryReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {
    double houseAllowance;
    double travelAllowance;

    FullTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, double houseAllowance,
                             double travelAllowance) {

        super(employeeId, name, baseSalary);
        this.houseAllowance = houseAllowance;
        this.travelAllowance = travelAllowance;
    }

    @Override
    double calculateSalary() {
        return baseSalary + houseAllowance + travelAllowance;
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\n--- Full-Time Employee Report ---");
        super.displaySalaryReport();
        System.out.println("House Allowance: " + houseAllowance);
        System.out.println("Travel Allowance: " + travelAllowance);
        System.out.println("Final Salary: " + calculateSalary());
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {
    int deliveriesCompleted;
    double paymentPerDelivery;

    PartTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, int deliveriesCompleted,
                             double paymentPerDelivery) {

        super(employeeId, name, baseSalary);
        this.deliveriesCompleted = deliveriesCompleted;
        this.paymentPerDelivery = paymentPerDelivery;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\n--- Part-Time Employee Report ---");
        super.displaySalaryReport();
        System.out.println("Deliveries Completed: " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: " + paymentPerDelivery);
        System.out.println("Final Salary: " + calculateSalary());
    }
}

public class Main3 {
    public static void main(String[] args) {

        FullTimeDeliveryEmployee fullTime =
            new FullTimeDeliveryEmployee(101, "Ravi", 15000, 3000, 2000);

        PartTimeDeliveryEmployee partTime =
            new PartTimeDeliveryEmployee(102, "Kumar", 3000, 50, 40);

        fullTime.displaySalaryReport();
        partTime.displaySalaryReport();
    }
}
