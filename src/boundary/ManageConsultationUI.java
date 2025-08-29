package boundary;

/**
 *
 * @author lim yong zhe
 */

import entity.Consultation;
import entity.Doctor;
import entity.Appointment;

import control.ManageConsultation;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import entity.User.Gender;
import entity.User.Role;
import entity.User.Status;

public class ManageConsultationUI {

    private ManageConsultation manageConsultation;
    private Scanner sc;

    
    public ManageConsultationUI(ManageConsultation manageConsultation) {
        this.manageConsultation = manageConsultation;
        this.sc = new Scanner(System.in);
    }

    // validation for menu choice
    private int readIntInput(String prompt, int min, int max) {
        int num = -1;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                num = sc.nextInt();
                sc.nextLine(); // consume newline
                if (num >= min && num <= max) {
                    return num;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // discard invalid input
            }
        }
    }
    
    //validation for doctor name and notes
    private String readNonEmptyString(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty! Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    //consultation management menu
    public void start() {
        int choice;
        do {
            System.out.println("\n--- Consultation Management ---");
            System.out.println("1. Quick Add Consultation from Appointment");
            System.out.println("2. View Consultations");
            System.out.println("3. Search Consultation by ID");
            System.out.println("4. Update Consultation Notes");
            System.out.println("5. Delete Consultation");
            System.out.println("6. Consultation Summary Reports");
            System.out.println("0. Exit");
            choice = readIntInput("Enter choice: ", 0, 7);


            switch (choice) {
                case 1:
                    addConsultationUI();
                    break;
                case 2:
                    viewConsultationsUI();
                    break;
                case 3:
                    searchConsultationUI();
                    break;
                case 4:
                    updateConsultationNotesUI();
                    break;
                case 5:
                    deleteConsultationUI();
                    break;
                case 6: 
                    reportConsultationUI();
                    break;
                case 0:
                    System.out.println("Exiting Consultation Management.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }
    
    
    // add consultation from appointment
    private void addConsultationUI() {
        System.out.println("=== Quick Add Consultation ===");

        int queueSize = manageConsultation.printConsultationQueueNumbered();
        if (queueSize == 0) {
            System.out.println("No consultation appointments in the queue.");
            return;
        }

        String confirm = "";
        while (true) {
            System.out.print("Proceed to accept the first appointment on the list? (Y = Yes / N = No): ");
            confirm = sc.nextLine().trim().toUpperCase();

            if (confirm.equals("Y") || confirm.equals("N")) {
                break;
            } else {
                System.out.println("Invalid input. Please enter 'Y' for Yes or 'N' for No.");
            }
        }

        if (confirm.equals("N")) {
            System.out.println("Operation cancelled. Returning to menu...");
            return;
        }

        // get the first appointment 
        Appointment appointment = manageConsultation.getNextAppointment();
        if (appointment == null) {
            System.out.println("No consultation appointments available.");
            return;
        }

        System.out.println("\nUsing Appointment:");
        System.out.println("ID: " + appointment.getAppointmentId());
        System.out.println("Patient: " + appointment.getPatient().getName());
        System.out.println("Purpose: " + appointment.getPurpose());
        
        /*
        // choose doctor
        String[] doctorNames = manageConsultation.listDoctorNames();
        if (doctorNames.length == 0) {
            System.out.println("No doctors available.");
            return;
        }

        System.out.println("\nAvailable Doctors:");
        for (int i = 0; i < doctorNames.length; i++) {
            System.out.println((i + 1) + ". " + doctorNames[i]);
        }

        int choice = -1;
        while (choice < 1 || choice > doctorNames.length) {
            System.out.print("Select a doctor by number: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }
        }

        Doctor doctor = doctorList.getData(choice - 1); 
*/
        /*
        // show doctors
        if (doctorList.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        System.out.println("\nAvailable Doctors:");
        
        for (int i = 0; i < doctorList.getNumberOfEntries(); i++) {
            Doctor d = doctorList.getData(i);
            System.out.println((i + 1) + ". " + d.getName() + " (" + d.getSpecialization() + ")");
        }

        int choice = -1;
        while (choice < 1 || choice > doctorList.getNumberOfEntries()) {
            System.out.print("Select doctor by number: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        Doctor selectedDoctor = doctorList.getData(choice - 1);
        */
         // read doctor and notes
        String doctorName = readNonEmptyString("Enter doctor name: ");
        
        Doctor doctor = new Doctor(doctorName, "", Gender.MALE, "", "", "", "", Role.DOCTOR, Status.ACTIVE, null, null);
         
        // add consultation notes
        String notes = readNonEmptyString("Enter consultation notes: ");

        // create consultation 
        String consultationId = "C" + (manageConsultation.getNumberOfConsultations() + 1);
        Consultation consultation = new Consultation(consultationId, appointment, doctor, notes);
        manageConsultation.addConsultation(consultation);

        System.out.println("\nConsultation added successfully!");
        System.out.println(consultation);
    }


    private LocalDate readDateInput(String prompt) {
        LocalDate date = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (date == null) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            try {
                date = LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format! Please use YYYY-MM-DD (e.g., 2025-09-07).");
            }
        }
        return date;
    }
    
    // view consultations with filter
    private void viewConsultationsUI() {
        int choice;
        do {
            System.out.println("\n--- View Consultations ---");
            System.out.println("1. View All Consultations");
            System.out.println("2. View by Date");
            System.out.println("3. View by Date Range");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    manageConsultation.viewConsultations();
                    break;
                case 2:
                    LocalDate date = readDateInput("Enter date (YYYY-MM-DD): ");
                    manageConsultation.viewConsultationsByDate(date);
                    break;
                case 3:
                    LocalDate start = readDateInput("Enter start date (YYYY-MM-DD): ");
                    LocalDate end = readDateInput("Enter end date (YYYY-MM-DD): ");
                    if (end.isBefore(start)) {
                        System.out.println("End date cannot be before start date!");
                    } else {
                        manageConsultation.viewConsultationsByDateRange(start, end);
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }

    
    // search for consultation via consultation ID
    private void searchConsultationUI() {
        String id = readNonEmptyString("Enter Consultation ID: ");

        Consultation c = manageConsultation.searchConsultation(id);
        if (c != null) {
            System.out.println(c);
        } else {
            System.out.println("Consultation not found.");
        }
    }
    
    //update consultation notes vis consultation ID
    private void updateConsultationNotesUI() {
        String id = readNonEmptyString("Enter Consultation ID: ");

        String notes = readNonEmptyString("Enter consultation notes: ");


        boolean updated = manageConsultation.updateConsultationNotes(id, notes);
        if (updated) {
            System.out.println("Notes updated successfully!");
        } else {
            System.out.println("Consultation not found.");
        }
    }

    //delete consultation via consultation ID
    private void deleteConsultationUI() {
        String id = readNonEmptyString("Enter Consultation ID: ");

       Consultation c = manageConsultation.searchConsultation(id);
        if (c == null) {
            System.out.println("Consultation not found.");
            return;
        }

        //validation
        System.out.println("You are about to delete the following consultation:");
        System.out.println(c);
        String confirm = readNonEmptyString("Type 'yes' to confirm deletion: ");
        if (confirm.equalsIgnoreCase("yes")) {
            boolean deleted = manageConsultation.deleteConsultation(id);
            if (deleted) {
                System.out.println("Consultation deleted successfully!");
            } else {
                System.out.println("Error: Could not delete consultation.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    //summary reports for consultations
    private void reportConsultationUI() {
        int choice;
        do {
            System.out.println("\n--- Consultation Summary Report ---");
            System.out.println("1. Patient Consultation History Report");
            System.out.println("2. Common Health Concerns Report");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    patientConsultationHistoryUI();
                    break;
                case 2:
                    commonHealthConcernsUI();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void patientConsultationHistoryUI() {
        String[] patients = manageConsultation.listPatientsWithConsultations();

        if (patients.length == 0) {
            System.out.println("No consultations available.");
            return;
        }

        System.out.println("\n=== Patients with Consultation Records ===");
        for (int i = 0; i < patients.length; i++) {
            System.out.println((i + 1) + ". " + patients[i]);
        }

        String patientName = readNonEmptyString("\nEnter patient name: ");
        manageConsultation.generatePatientHistoryReport(patientName);
    }



    private void commonHealthConcernsUI() {
        manageConsultation.generateConsultationsByPurposeReport();
    }

   
}
