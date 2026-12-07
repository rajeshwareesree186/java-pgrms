
class Course {
    int courseId;
    String courseName;
    double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    double calculateFinalFee() {
        return courseFee;
    }

    void displayDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: " + courseFee);
    }
}

class OnlineCourse extends Course {
    String platformName;
    int duration;

    OnlineCourse(int courseId, String courseName, double courseFee,
                 String platformName, int duration) {

        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Online Course Details ---");
        super.displayDetails();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Final Fee: " + calculateFinalFee());
    }
}

class OfflineCourse extends Course {
    String classroomLocation;
    String batchTiming;

    OfflineCourse(int courseId, String courseName, double courseFee,
                  String classroomLocation, String batchTiming) {

        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 2000;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Offline Course Details ---");
        super.displayDetails();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: " + calculateFinalFee());
    }
}

public class Main2{
    public static void main(String[] args) {

        OnlineCourse online = new OnlineCourse(
            101, "Java Full Stack", 10000, "Udemy", 6
        );

        OfflineCourse offline = new OfflineCourse(
            102, "Python Programming", 12000, "Room A-101", "9 AM - 11 AM"
        );

        online.displayDetails();
        offline.displayDetails();
    }
}
