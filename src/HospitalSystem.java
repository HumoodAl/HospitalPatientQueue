import java.util.Scanner;


public class HospitalSystem {

    private static final Scanner input = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      Hospital Patient Waiting Line");
        System.out.println("=========================================");

        WaitingList line = chooseImplementation();
        System.out.println("Using " + line.getName());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: registerPatient(line); break;
                case 2: callNextPatient(line); break;
                case 3: showNextPatient(line); break;
                case 4: System.out.println("Patients waiting: " + line.size()); break;
                case 5: loadSamplePatients(line); break;
                case 6:
                    line = chooseImplementation();
                    nextId = 1;
                    System.out.println("Switched to " + line.getName() + " (line is now empty)");
                    break;
                case 0: running = false; break;
                default: System.out.println("Invalid option, try again.");
            }
        }
        System.out.println("Goodbye.");
    }

    private static WaitingList chooseImplementation() {
        while (true) {
            System.out.println();
            System.out.println("Select implementation:");
            System.out.println("  1) Alternative A - Array Queue");
            System.out.println("  2) Alternative B - Linked List Queue");
            int choice = readInt("Choice: ");
            if (choice == 1) return new ArrayPatientQueue();
            if (choice == 2) return new LinkedPatientQueue();
            System.out.println("Please enter 1 or 2.");
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("---------------- MENU ----------------");
        System.out.println("1) Register new patient (enqueue)");
        System.out.println("2) Call next patient (dequeue)");
        System.out.println("3) Show next patient (first)");
        System.out.println("4) Number of waiting patients (size)");
        System.out.println("5) Load sample patients");
        System.out.println("6) Change implementation");
        System.out.println("0) Exit");
    }

    private static void registerPatient(WaitingList line) {
        System.out.print("Patient name: ");
        String name = input.nextLine();
        int age = readInt("Age: ");
        try {
            Patient p = new Patient(nextId, name, age);
            line.enqueue(p);
            nextId++;
            System.out.println("Registered: " + p + " - position in line: " + line.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void callNextPatient(WaitingList line) {
        try {
            System.out.println("Now treating: " + line.dequeue());
        } catch (IllegalStateException e) {
            System.out.println("No patients are waiting.");
        }
    }

    private static void showNextPatient(WaitingList line) {
        try {
            System.out.println("Next patient: " + line.first());
        } catch (IllegalStateException e) {
            System.out.println("No patients are waiting.");
        }
    }

    private static void loadSamplePatients(WaitingList line) {
        String[] names = {"Ahmad", "Fatma", "Yousef", "Noura", "Khaled", "Maryam"};
        int[] ages = {45, 30, 70, 8, 55, 25};
        for (int i = 0; i < names.length; i++) {
            line.enqueue(new Patient(nextId++, names[i], ages[i]));
        }
        System.out.println("Loaded " + names.length + " sample patients. Waiting: " + line.size());
    }

    /** Reads an integer and keeps asking until the input is valid.*/
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
