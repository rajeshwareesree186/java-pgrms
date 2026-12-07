
import java.util.ArrayList;

class Employee {
    private int empId;
    private String empName;
    private String department;

    Employee(int empId, String empName, String department) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public String getDepartment() {
        return department;
    }
}

class Project {
    private int projectId;
    private String projectName;
    private int duration;
    private String status;

    Project(int projectId, String projectName, int duration, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public int getDuration() {
        return duration;
    }

    public String getStatus() {
        return status;
    }
}

class Team {
    private ArrayList<Employee> employees;

    Team() {
        employees = new ArrayList<>();
    }

    void addEmployee(Employee emp) {
        for (Employee e : employees) {
            if (e.getEmpId() == emp.getEmpId()) {
                System.out.println("Employee already allocated!");
                return;
            }
        }

        employees.add(emp);
        System.out.println(emp.getEmpName() + " allocated successfully!");
    }

    void displayTeam() {
        System.out.println("\n---- Team Members ----");

        for (Employee e : employees) {
            System.out.println("Employee ID: " + e.getEmpId());
            System.out.println("Employee Name: " + e.getEmpName());
            System.out.println("Department: " + e.getDepartment());
            System.out.println("--------------------");
        }
    }
}

class ProjectManager extends Employee {
    private Project project;
    private Team team;

    ProjectManager(int id, String name, String department, Project project) {
        super(id, name, department);
        this.project = project;
        this.team = new Team();
    }

    void allocateEmployee(Employee emp) {
        team.addEmployee(emp);
    }

    void displayReport() {
        System.out.println("\n===== PROJECT ALLOCATION REPORT =====");
        System.out.println("Project Manager: " + getEmpName());
        System.out.println("Project Name: " + project.getProjectName());
        System.out.println("Duration: " + project.getDuration() + " months");
        System.out.println("Status: " + project.getStatus());

        team.displayTeam();
    }
}

public class EmployeeProject {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Siri", "Development");
        Employee e2 = new Employee(102, "Rahul", "Testing");
        Employee e3 = new Employee(103, "Priya", "Design");

        Project p1 = new Project(1, "Website Development", 6, "In Progress");

        ProjectManager pm = new ProjectManager(
            501, "Kiran", "Management", p1
        );

        System.out.println("---- Employee Allocation ----");

        pm.allocateEmployee(e1);
        pm.allocateEmployee(e2);
        pm.allocateEmployee(e3);

        System.out.println("\n---- Duplicate Allocation ----");
        pm.allocateEmployee(e1);

        pm.displayReport();
    }
}
