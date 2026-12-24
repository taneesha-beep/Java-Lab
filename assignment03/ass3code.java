package mpjass3;

import java.util.Scanner;

class Patient {
    int patientId;
    double threshold;
    int frequency;

    Patient(int patientId, double threshold, int frequency) {
        this.patientId = patientId;
        this.threshold = threshold;
        this.frequency = frequency;
    }

    // method Overloading
    void checkParameter(int value) {
        if (value > threshold) {
            System.out.println("Alert! Value exceeds threshold.");
        } else {
            System.out.println("Value is normal.");
        }
    }

    void checkParameter(double value) {
        if (value > threshold) {
            System.out.println("Alert! Value exceeds threshold.");
        } else {
            System.out.println("Value is normal.");
        }
    }

    void monitor() {
        System.out.println("Monitoring patient...");
    }
}

// general patient
class GeneralPatient extends Patient {

    GeneralPatient(int patientId, double threshold, int frequency) {
        super(patientId, threshold, frequency);
    }

    // method overriding
    void monitor() {
        System.out.println("General patient monitored every " + frequency + " hours.");
    }
}

// critical patient
class CriticalPatient extends Patient {

    CriticalPatient(int patientId, double threshold, int frequency) {
        super(patientId, threshold, frequency);
    }

    // method overriding
    void monitor() {
        System.out.println("Critical patient monitored every " + frequency + " hour. Immediate care required!");
    }
}

// elderly patient
class ElderlyPatient extends Patient {

    ElderlyPatient(int patientId, double threshold, int frequency) {
        super(patientId, threshold, frequency);
    }

    // method overriding
    void monitor() {
        System.out.println("Elderly patient monitored every " + frequency + " hours with extra care.");
    }
}

public class mpjass3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Threshold Value: ");
        double threshold = sc.nextDouble();

        System.out.print("Enter Monitoring Frequency (in hours): ");
        int frequency = sc.nextInt();

        System.out.println("Select Patient Type:");
        System.out.println("1. General");
        System.out.println("2. Critical");
        System.out.println("3. Elderly");
        int choice = sc.nextInt();

        Patient p = null;

        if (choice == 1) {
            p = new GeneralPatient(id, threshold, frequency);
        } else if (choice == 2) {
            p = new CriticalPatient(id, threshold, frequency);
        } else if (choice == 3) {
            p = new ElderlyPatient(id, threshold, frequency);
        } else {
            System.out.println("Invalid choice.");
            sc.close();
            return;
        }

        System.out.print("Enter Health Parameter Value: ");
        double value = sc.nextDouble();

        System.out.println("\nPatient ID: " + p.patientId);
        p.monitor();
        p.checkParameter(value);   // method overloading

        sc.close();
    }
}
