
class Person {
    private int id;
    private String name;
    private int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Doctor extends Person {
    private String specialization;
    private double consultationFee;

    Doctor(int id, String name, int age, String specialization, double consultationFee) {
        super(id, name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }
}

class Patient extends Person {
    private String disease;

    Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }
}

class Appointment {
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String date;
    private String time;
    private boolean booked;

    Appointment(int appointmentId, Doctor doctor, Patient patient, String date, String time) {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.time = time;
        this.booked = false;
    }

    void bookAppointment(Doctor d, Patient p) {
        if (!booked) {
            doctor = d;
            patient = p;
            booked = true;
            System.out.println("Appointment booked successfully!");
        } else {
            System.out.println("Appointment slot is already booked!");
        }
    }

    void displayAppointment() {
        if (booked) {
            System.out.println("Appointment ID: " + appointmentId);
            System.out.println("Doctor Name: " + doctor.getName());
            System.out.println("Specialization: " + doctor.getSpecialization());
            System.out.println("Patient Name: " + patient.getName());
            System.out.println("Patient Disease: " + patient.getDisease());
            System.out.println("Date: " + date);
            System.out.println("Time: " + time);
            System.out.println("Consultation Fee: " + doctor.getConsultationFee());
        } else {
            System.out.println("No appointment booked for this slot.");
        }
    }
}

public class Hospital1 {
    public static void main(String[] args) {

        Doctor d1 = new Doctor(101, "Ravi", 40, "Cardiologist", 800);
        Patient p1 = new Patient(201, "Siri", 20, "Heart Checkup");
        Patient p2 = new Patient(202, "Rahul", 25, "Fever");

        Appointment a1 = new Appointment(1, null, null, "10-12-2026", "10:00 AM");

        System.out.println("---- Booking Appointment ----");
        a1.bookAppointment(d1, p1);

        System.out.println("\n---- Trying Same Slot Again ----");
        a1.bookAppointment(d1, p2);

        System.out.println("\n---- Appointment Details ----");
        a1.displayAppointment();
    }
}
