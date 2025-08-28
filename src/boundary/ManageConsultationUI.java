package boundary;

import adt.CircularLinkedQueue;
import adt.QueueInterface;
import entity.Consultation;
import entity.Patient;
import entity.Doctor;
import entity.Appointment;
import control.ManageConsultation;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import entity.User.Gender;
import entity.User.Role;
import entity.User.Status;

public class ManageConsultationUI {

    private ManageConsultation manageConsultation;
    private Scanner sc;

    private QueueInterface<Appointment> consultationAppointmentQueue;
    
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


    public void start() {
        int choice;
        do {
            System.out.println("\n--- Consultation Management ---");
            System.out.println("1. Quick Add Consultation from Appointment");
            System.out.println("2. Manual Add Consultation from Appointment");
            System.out.println("3. View Consultations");
            System.out.println("4. Search Consultation by ID");
            System.out.println("5. Update Consultation Notes");
            System.out.println("6. Delete Consultation");
            System.out.println("0. Exit");
            choice = readIntInput("Enter choice: ", 0, 7);


            switch (choice) {
                case 1:
                    addConsultationUI();
                    break;
                case 2:
                    manualAddConsultationUI();
                    break;
                case 3:
                    viewConsultationsUI();
                    break;
                case 4:
                    searchConsultationUI();
                    break;
                case 5:
                    updateConsultationNotesUI();
                    break;
                case 6:
                    deleteConsultationUI();
                    break;
                case 7: 
                   // reportConsultationUI();
                    break;
                case 0:
                    System.out.println("Exiting Consultation Management.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }

    private void addConsultationUI() {
        System.out.println("=== Quick Add Consultation ===");
        
         System.out.println("Consultation Appointment Queue");
         
         QueueInterface<Appointment> queue = manageConsultation.getConsultationAppointmentQueue();
         System.out.println(queue.toString(15)); 
         
         if (queue.isEmpty()) {
            System.out.println("No consultation appointments in the queue.");
            return;
        }

         String confirm = "";
         while (true) {
                System.out.print("Proceed to accept the first appointment on the list? (Y = Yes / N = No): ");
                confirm = sc.nextLine().trim().toUpperCase();

                if (confirm.equals("Y") || confirm.equals("N")) {
                    break; // 
                } else {
                    System.out.println("Invalid input. Please enter 'Y' for Yes or 'N' for No.");
                }
        }

        if (confirm.equals("N")) {
                System.out.println("Operation cancelled. Returning to menu...");
                return;
        }
    
        Appointment appointment = queue.dequeue();

        
        System.out.println("Using Appointment: " + appointment.getAppointmentId());
        System.out.println("Patient: " + appointment.getPatient().getName());
        System.out.println("Purpose: " + appointment.getPurpose());

       
        String doctorName = readNonEmptyString("Enter doctor name: ");

        
        Doctor doctor = new Doctor(doctorName, "", Gender.MALE, "", "", "", "", Role.DOCTOR, Status.ACTIVE, null, null);

        
        String notes = readNonEmptyString("Enter consultation notes: ");

        String consultationId = "C" + (manageConsultation.getNumberOfConsultations() + 1);
        Consultation consultation = new Consultation(consultationId, appointment, doctor, notes);

        manageConsultation.addConsultation(consultation);
        System.out.println("Consultation added successfully!");
        System.out.println(consultation);
    }

   // Manually add consultation
    private void manualAddConsultationUI() {
        System.out.println("=== Manual Add Consultation ===");
        System.out.println("Consultation Appointment Queue");

        // Print queue with numbers
        int count = manageConsultation.printConsultationQueueNumbered();
        if (count == 0) return;

        // Ask user to choose an appointment
        System.out.print("Enter the number of the appointment to add as consultation: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        if (choice < 1 || choice > count) {
            System.out.println("Invalid choice! Returning to menu...");
            return;
        }

        // Retrieve chosen appointment
        Appointment selectedAppointment = manageConsultation.getAppointmentByIndex(choice);
        if (selectedAppointment == null) {
            System.out.println("Error: Appointment not found.");
            return;
        }

        // Ask for doctor name and notes
        
        String doctorName = readNonEmptyString("Enter doctor name: ");
        Doctor doctor = new Doctor(doctorName, "", Gender.MALE, "", "", "", "", Role.DOCTOR, Status.ACTIVE, null, null);

        
        String notes = readNonEmptyString("Enter consultation notes: ");

        // Build and save consultation
        String consultationId = "C" + (manageConsultation.getNumberOfConsultations() + 1);
        Consultation consultation = new Consultation(consultationId, selectedAppointment, doctor, notes);
        manageConsultation.addConsultation(consultation);

        // Remove the selected appointment from the queue
        manageConsultation.removeAppointment(selectedAppointment);

        System.out.println("Consultation added successfully:\n" + consultation);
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

    private void deleteConsultationUI() {
        String id = readNonEmptyString("Enter Consultation ID: ");

        boolean deleted = manageConsultation.deleteConsultation(id);
        if (deleted) {
            System.out.println("Consultation deleted successfully!");
        } else {
            System.out.println("Consultation not found.");
        }
    }
}
