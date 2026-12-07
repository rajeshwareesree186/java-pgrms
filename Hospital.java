
import java.util.Scanner;

public class Hospital {

    static class Patient {

        private int patientId;
        private String name;
        private int age;
        private String disease;
        private double consultationFee;

        // Parameterized constructor
        Patient(int patientId, String name, int age,
                String disease, double consultationFee) {

            this.patientId = patientId;
            this.name = name;
            setAge(age);
            this.disease = disease;
            setConsultationFee(consultationFee);
        }

        // Getters
        int getPatientId() {
            return patientId;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        String getDisease() {
            return disease;
        }

        double getConsultationFee() {
            return consultationFee;
        }

        // Setters
        void setPatientId(int patientId) {
            this.patientId = patientId;
        }

        void setName(String name) {
            this.name = name;
        }

        void setAge(int age) {

            if (age > 0 && age <= 120) {
                this.age = age;
            }
            else {
                throw new IllegalArgumentException("Invalid patient age");
            }
        }

        void setDisease(String disease) {
            this.disease = disease;
        }

        void setConsultationFee(double consultationFee) {

            if (consultationFee > 0) {
                this.consultationFee = consultationFee;
            }
            else {
                throw new IllegalArgumentException("Invalid consultation fee");
            }
        }

        // Display patient details
        void displayPatient() {

            System.out.println("\n===== PATIENT DETAILS =====");

            System.out.println("Patient ID: " + getPatientId());
            System.out.println("Name: " + getName());
            System.out.println("Age: " + getAge());
            System.out.println("Disease: " + getDisease());
            System.out.println("Consultation Fee: " + getConsultationFee());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of patients:");
        int n = sc.nextInt();

        Patient[] patients = new Patient[n];

        // Create multiple patient objects
        for (int i = 0; i < n; i++) {

            try {

                System.out.println("\nEnter Patient ID:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Patient Name:");
                String name = sc.nextLine();

                System.out.println("Enter Patient Age:");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Disease:");
                String disease = sc.nextLine();

                System.out.println("Enter Consultation Fee:");
                double fee = sc.nextDouble();

                patients[i] = new Patient(id, name, age, disease, fee);

            }
            catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());
                System.out.println("Please enter patient details again.");

                i--;
            }
        }

        // Display all patient records
        for (int i = 0; i < n; i++) {
            patients[i].displayPatient();
        }

        sc.close();
    }
}
