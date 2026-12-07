
abstract class LeaveManagement {

    String employeeName;
    int leaveTaken;

    LeaveManagement(String employeeName, int leaveTaken) {
        this.employeeName = employeeName;
        this.leaveTaken = leaveTaken;
    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Taken: " + leaveTaken);
        System.out.println("Remaining Leave: " + calculateLeaveBalance());
    }
}

class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(String employeeName, int leaveTaken) {
        super(employeeName, leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }

    @Override
    void displayLeaveDetails() {
        System.out.println("\n--- Permanent Employee ---");
        super.displayLeaveDetails();
        System.out.println("Annual Leave: 24 days");
    }
}

class ContractEmployee extends LeaveManagement {

    ContractEmployee(String employeeName, int leaveTaken) {
        super(employeeName, leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }

    @Override
    void displayLeaveDetails() {
        System.out.println("\n--- Contract Employee ---");
        super.displayLeaveDetails();
        System.out.println("Annual Leave: 12 days");
    }
}

public class Main9{
    public static void main(String[] args) {

        LeaveManagement employee;

        employee = new PermanentEmployee("Ravi", 5);
        employee.displayLeaveDetails();

        employee = new ContractEmployee("Kumar", 3);
        employee.displayLeaveDetails();
    }
}
