
class EmployeeBonus {

    // Bonus based on salary and performance rating
    double calculateBonus(double salary, int rating) {
        if (rating == 5) {
            return salary * 0.20;
        } else if (rating == 4) {
            return salary * 0.15;
        } else if (rating == 3) {
            return salary * 0.10;
        } else if (rating == 2) {
            return salary * 0.05;
        } else {
            return 0;
        }
    }

    // Bonus based on salary and years of experience
    double calculateBonusByExperience(double salary, int experience) {
        if (experience >= 10) {
            return salary * 0.20;
        } else if (experience >= 5) {
            return salary * 0.15;
        } else if (experience >= 2) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    // Bonus based on salary, performance rating and experience
    double calculateBonus(double salary, int rating, int experience) {
        double bonus = 0;

        if (rating >= 4) {
            bonus = salary * 0.15;
        } else if (rating == 3) {
            bonus = salary * 0.10;
        } else {
            bonus = salary * 0.05;
        }

        if (experience >= 5) {
            bonus = bonus + (salary * 0.05);
        }

        return bonus;
    }
}

public class Main5{
    public static void main(String[] args) {

        EmployeeBonus employee = new EmployeeBonus();

        double salary = 50000;
        int rating = 4;
        int experience = 6;

        double bonus1 = employee.calculateBonus(salary, rating);

        double bonus2 = employee.calculateBonusByExperience(salary, experience);

        double bonus3 = employee.calculateBonus(
            salary, rating, experience
        );

        System.out.println("Employee Salary: " + salary);

        System.out.println("\nBonus Based on Performance: " + bonus1);

        System.out.println("Bonus Based on Experience: " + bonus2);

        System.out.println("Bonus Based on Performance and Experience: " + bonus3);
    }
}
