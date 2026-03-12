import java.util.*;

class Patient {
    String name;
    String email;
    String password;

    Patient(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
}

class Doctor {
    int id;
    String name;
    String specialty;

    Doctor(int id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }
}

class Appointment {
    String patientName;
    String doctorName;
    String date;

    Appointment(String patientName, String doctorName, String date) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
    }
}

public class HospitalSystem {

    static Scanner sc = new Scanner(System.in);

    // Data Structures
    static HashMap<String, Patient> patients = new HashMap<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static ArrayList<String> hospitals = new ArrayList<>();
    static ArrayList<String> reviews = new ArrayList<>();
    static Queue<String> reminders = new LinkedList<>();

    static String currentUser = null;
    static boolean darkMode = false;

    public static void main(String[] args) {

        initializeDoctors();
        initializeHospitals();

        while (true) {
            System.out.println("\n===== Patient Appointment Management System =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Hospital Finder");
            System.out.println("4. Search Hospital");
            System.out.println("5. Book Appointment");
            System.out.println("6. Patient Dashboard");
            System.out.println("7. Upload Medical Report");
            System.out.println("8. Doctor Reviews");
            System.out.println("9. Appointment Reminder");
            System.out.println("10. Toggle Dark Mode");
            System.out.println("11. Emergency Contacts");
            System.out.println("12. Health Tips");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> hospitalFinder();
                case 4 -> hospitalSearch();
                case 5 -> bookAppointment();
                case 6 -> dashboard();
                case 7 -> uploadReport();
                case 8 -> doctorReviews();
                case 9 -> appointmentReminder();
                case 10 -> toggleDarkMode();
                case 11 -> emergencyContacts();
                case 12 -> healthTips();
                case 0 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    static void initializeDoctors() {
        doctors.add(new Doctor(1, "Dr Smith", "Cardiology"));
        doctors.add(new Doctor(2, "Dr John", "Dentist"));
        doctors.add(new Doctor(3, "Dr Sara", "Neurology"));
        doctors.add(new Doctor(4, "Dr Lee", "Pediatrics"));
        doctors.add(new Doctor(5, "Dr Adams", "Orthopedics"));
    }

    static void initializeHospitals() {
        hospitals.add("City Hospital");
        hospitals.add("Sunrise Medical Center");
        hospitals.add("Global Health Clinic");
        hospitals.add("Care Hospital");
    }

    // 1 Registration
    static void register() {

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        patients.put(email, new Patient(name, email, pass));

        System.out.println("Registration successful.");
    }

    // 2 Login
    static void login() {

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (patients.containsKey(email) && patients.get(email).password.equals(pass)) {
            currentUser = email;
            System.out.println("Login successful.");
        } else {
            System.out.println("Invalid login.");
        }
    }

    // 3 Hospital Finder
    static void hospitalFinder() {
        System.out.println("\nNearby Hospitals:");
        for (String h : hospitals) {
            System.out.println("- " + h);
        }
    }

    // 4 Hospital Search
    static void hospitalSearch() {

        System.out.print("Enter hospital name: ");
        String search = sc.nextLine().toLowerCase();

        for (String h : hospitals) {
            if (h.toLowerCase().contains(search)) {
                System.out.println("Found: " + h);
            }
        }
    }

    // 5 Appointment Booking
    static void bookAppointment() {

        if (currentUser == null) {
            System.out.println("Please login first.");
            return;
        }

        System.out.println("Available Doctors:");

        for (Doctor d : doctors) {
            System.out.println(d.id + ". " + d.name + " - " + d.specialty);
        }

        System.out.print("Choose doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Doctor selected = null;

        for (Doctor d : doctors) {
            if (d.id == id) {
                selected = d;
            }
        }

        if (selected == null) {
            System.out.println("Invalid doctor.");
            return;
        }

        System.out.print("Enter appointment date: ");
        String date = sc.nextLine();

        appointments.add(new Appointment(patients.get(currentUser).name, selected.name, date));

        reminders.add("Reminder: Appointment with " + selected.name + " on " + date);

        System.out.println("Appointment booked successfully.");
    }

    // 6 Dashboard
    static void dashboard() {

        if (currentUser == null) {
            System.out.println("Please login first.");
            return;
        }

        System.out.println("\n--- Patient Dashboard ---");

        for (Appointment a : appointments) {
            if (a.patientName.equals(patients.get(currentUser).name)) {
                System.out.println("Doctor: " + a.doctorName + " | Date: " + a.date);
            }
        }
    }

    // 7 Medical Report Upload
    static void uploadReport() {
        System.out.print("Enter report name: ");
        String report = sc.nextLine();

        System.out.println("Report '" + report + "' uploaded successfully.");
    }

    // 8 Doctor Reviews
    static void doctorReviews() {

        System.out.print("Write review: ");
        String review = sc.nextLine();

        reviews.add(review);

        System.out.println("Review submitted.");

        System.out.println("\nAll Reviews:");
        for (String r : reviews) {
            System.out.println("- " + r);
        }
    }

    // 9 Reminder
    static void appointmentReminder() {

        if (reminders.isEmpty()) {
            System.out.println("No reminders.");
            return;
        }

        System.out.println("Reminders:");
        for (String r : reminders) {
            System.out.println(r);
        }
    }

    // 10 Dark Mode
    static void toggleDarkMode() {

        darkMode = !darkMode;

        if (darkMode)
            System.out.println("Dark Mode Enabled");
        else
            System.out.println("Light Mode Enabled");
    }

    // 11 Emergency
    static void emergencyContacts() {

        System.out.println("Emergency Contacts:");
        System.out.println("Ambulance: 108");
        System.out.println("Police: 100");
        System.out.println("Fire: 101");
    }

    // 12 Health Tips
    static void healthTips() {

        System.out.println("Health Tips:");
        System.out.println("• Drink plenty of water.");
        System.out.println("• Exercise daily.");
        System.out.println("• Sleep at least 7 hours.");
        System.out.println("• Eat balanced meals.");
    }
}