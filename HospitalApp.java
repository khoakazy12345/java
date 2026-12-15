
class Doctor {
    // Fields
    String name;
    String specialty;

    // Parameterized constructor
    public Doctor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    // Display doctor's information
    public void displayInfo() {
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialty: " + specialty);
    }

    // Display doctor's duty
    public void performDuty() {
        System.out.println("Doctor provides general medical care.");
    }
}

// Surgeon inherits from Doctor
class Surgeon extends Doctor {
    // Subclass-specific field
    int surgeriesCompleted;

    // Constructor
    public Surgeon(String name, String specialty, int surgeriesCompleted) {
        super(name, specialty);
        this.surgeriesCompleted = surgeriesCompleted;
    }

    // Display surgeon's information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Surgeries Completed: " + surgeriesCompleted);
    }

    // Display surgeon's duty
    @Override
    public void performDuty() {
        System.out.println("Surgeon performs surgical operations.");
    }
}

// Driver class
public class HospitalApp {
    public static void main(String[] args) {

        // Create a Doctor object
        Doctor doctor = new Doctor("Doctor Name", "Doctor Specialty");

        // Create a Surgeon object
        Surgeon surgeon = new Surgeon("Surgeon Name", "Surgeon Specialty", 100);

        // Display Doctor information
        System.out.println("=== Doctor Information ===");
        doctor.displayInfo();
        doctor.performDuty();

        System.out.println();

        // Display Surgeon information
        System.out.println("=== Surgeon Information ===");
        surgeon.displayInfo();
        surgeon.performDuty();

        System.out.println();

        // Polymorphism
        System.out.println("=== Polymorphism ===");
        Doctor specialist = new Surgeon("David", "Orthopedic Surgery", 85);

        specialist.displayInfo();
        specialist.performDuty();
    }
}
