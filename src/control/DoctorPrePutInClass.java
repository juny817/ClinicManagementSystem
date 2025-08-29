/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import adt.ArrayList;
import adt.CircularLinkedQueue;
import adt.ListInterface;
import adt.QueueInterface;
import adt.SortedLinkedList;
import adt.SortedListInterface;
import boundary.ClinicManagementSystemUI;
import control.ClinicManagementSystem;
import dao.Initializer;
import entity.Appointment;
import entity.Doctor;
import entity.DutySchedule;
import entity.MedicalAppointmentAccepted;
import entity.Patient;
import entity.User;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;
import utility.Helper;

/**
 *
 * @author yys87
 */
public class DoctorPrePutInClass {

    Scanner scanner = new Scanner(System.in);
    private SortedListInterface<Doctor> doctorList = new SortedLinkedList<>();
    private ClinicManagementSystemUI systemUI = new ClinicManagementSystemUI();
    private ClinicManagementSystem control = new ClinicManagementSystem();
    ListInterface<DutySchedule> schedules = new ArrayList<>();
    private StringBuilder sb = new StringBuilder();
    private ListInterface medicalAppointmentAcceptedList = new ArrayList<>();
    private QueueInterface<Appointment> medicalAppointmentQueue = new CircularLinkedQueue<>();
    private ListInterface<Patient> patientList = new ArrayList<>();

    public DoctorPrePutInClass() {
        patientList = Initializer.initializePatients();
        medicalAppointmentQueue = Initializer.initializeMedicalAppointments(patientList);
        doctorList = Initializer.initializeDoctor();
        medicalAppointmentQueue = Initializer.initializeMedicalAppointments(patientList);
    }

    public int getDoctorMenuChoice() { //UI
        int choice;
        Helper.displayTitle();
        System.out.println("    Dcotor Management ");
        System.out.println("0. Main Menu ");
        System.out.println("1. Register new doctor ");
        System.out.println("2. Doctor Record Maintenance");
        System.out.println("3. Duty Schedules ");
        System.out.println("4. Track Availability ");
        System.out.println("5. Report");
        System.out.println("6. Accept Appointment");
        System.out.println("Enter Choice:");
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException x) {
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }

    public void runDoctorModule() { //Control
        int choice;
        do {
            choice = getDoctorMenuChoice();

            switch (choice) {
                case 0 -> {
                }
                case 1 ->
                    doctorRegistration();
                case 2 ->
                    doctorRecordMaintenance();
                case 3 ->
                    addDutySchedule();
                case 4 ->
                    checkDoctorAvailable();
                case 5 ->
                    reportDoctor();
                case 6 ->
                    acceptAppointment();
                default ->
                    Helper.displayInvalidChoiceMessage();

            }
        } while (choice != 0);
    }

    public void doctorRegistration() { //Control
        Doctor d = inputDoctorDetails();

        previewDoctorRegistration(d);
        while (true) {
            int choice = systemUI.getConfirmationChoice();
            switch (choice) {
                case 1 -> {
                    doctorList.add(d);
                    Helper.displaySuccessfulMessage();
                    return;
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                    return;
                }
                default ->
                    Helper.displayCancelledMessage();
            }
        }
    }

    public Doctor inputDoctorDetails() { //UI
        Helper.displayTitle();
        System.out.println("    Doctor Registration");
        System.out.println("Fill in doctor details");
        String name = systemUI.inputName();
        String icNo = systemUI.inputICNo();
        int gender = systemUI.selectGender();
        String phoneNo = systemUI.inputPhoneNo();
        String email = systemUI.inputEmail();
        String emergencyContact = systemUI.inputEmergencyContact();
        String dob = systemUI.inputDayOfBirth();
        int specialization = selectSpecialization();
        int qualification = selectQualification();
        return new Doctor(name, icNo, User.Gender.values()[gender - 1], phoneNo, email, dob, emergencyContact, User.Role.DOCTOR, User.Status.ACTIVE, Doctor.Qualification.values()[qualification - 1], Doctor.Specialization.values()[specialization - 1]);
    }

    public void previewDoctorRegistration(Doctor d) { //UI
        System.out.println("\nDoctor Registration Preview");
        printDoctorDetails(d);
    }

    public void doctorRecordMaintenance() { //control
        int choice;
        while (true) {
            displayDoctorRecordMaintenanceList(getDoctorOutputString());
            choice = getDoctorRecordMaintenanceListChoice();
            if (choice == 0) {
                runDoctorModule();
                scanner.nextLine();
            }
            if (choice > 0 && choice <= doctorList.getNumberOfEntries()) {
                int selection = displayDoctorRecordMaintenanceMenu(doctorList.getData(choice - 1));

                switch (selection) {
                    case 1 ->
                        updateDoctorRecord(choice - 1);
                    case 2 ->
                        deleteDoctorRecord(choice - 1);
                    default -> {
                    }
                }

            }
        }
    }

    public int displayDoctorRecordMaintenanceMenu(Doctor d) { //UI
        Helper.displayTitle();
        System.out.println("    Doctor Record Maintenance");
        printDoctorDetails(d);
        System.out.println("0. Doctor Management Menu");
        System.out.println("1. Update Record");
        System.out.println("2. Delete Record");
        int choice;
        while (true) {
            try {
                System.out.print("Enter choice: ");
                choice = scanner.nextInt();
                if (choice < 0 || choice > 2) {
                    scanner.nextLine();
                    Helper.displayInvalidChoiceMessage();
                    continue;
                }
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                Helper.displayInvalidChoiceMessage();
            }
        }
        return choice;
    }

    public int getDeleteDoctorRecordChoice() { //UI
        int choice;
        System.out.println("Confirm delete this doctor's record?");
        System.out.println("1. Confirm");
        System.out.println("2. Cancel");
        System.out.print("Enter choice: ");
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }

    public Doctor inputUpdateDoctorRecord(Doctor d) { //UI
        Helper.displayTitle();
        System.out.println("    Update Doctor's Record");
        System.out.println("(Leave blank if unchange)");
        System.out.println("Current Name: " + d.getName());
        String name = systemUI.inputName();
        name = name.isBlank() ? d.getName() : name;

        System.out.println("\nCurrent IC No: " + d.getIcNo());
        String icNo = systemUI.inputICNo();
        icNo = icNo.isBlank() ? d.getIcNo() : icNo;

        System.out.println("\nCurrent Gender: " + d.getGender());
        System.out.println("1. Male");
        System.out.println("2. Female");
        System.out.println("3. Other");
        System.out.print("Select gender: ");
        String gender = scanner.nextLine();
        int genderNum = d.getGender().ordinal();
        if (!gender.isBlank()) {
            try {
                genderNum = Integer.parseInt(gender) - 1;
            } catch (NumberFormatException e) {
            }
        }
        System.out.println("\nCurrent Date Of Birth: " + d.getDateOfBirth());
        String dob = systemUI.inputDayOfBirth();
        dob = dob.isBlank() ? d.getDateOfBirth() : dob;

        System.out.println("\nCurrent Phone No: " + d.getPhoneNo());
        String phoneNo = systemUI.inputPhoneNo();
        phoneNo = phoneNo.isBlank() ? d.getPhoneNo() : phoneNo;

        System.out.println("\nCurrent Email: " + d.getEmail());
        String email = systemUI.inputEmail();
        email = email.isBlank() ? d.getEmail() : email;

        System.out.println("\nCurrent Emergency Contact: " + d.getEmergencyContact());
        String emergencyContact = systemUI.inputEmergencyContact();
        emergencyContact = emergencyContact.isBlank() ? d.getEmergencyContact() : emergencyContact;

        System.out.println("Current Specialization:" + d.getSpecialization());
        System.out.println("1. Pediatrician");
        System.out.println("2. Obsterician");
        System.out.println("3. Cardiologist");
        System.out.println("4. Gastroenterologist");
        String specialization = scanner.nextLine();
        int specializationNum = d.getSpecialization().ordinal();
        if (!specialization.isBlank()) {
            try {
                specializationNum = Integer.parseInt(specialization) - 1;
            } catch (NumberFormatException e) {
            }
        }

        System.out.println("Current Qualification:" + d.getQualification());
        System.out.println("1. MBBS");
        System.out.println("2. MD");
        System.out.println("3. PhD");
        String qualification = scanner.nextLine();
        int qualificationNum = d.getQualification().ordinal();
        if (!qualification.isBlank()) {
            try {
                qualificationNum = Integer.parseInt(qualification) - 1;
            } catch (NumberFormatException e) {

            }
        }
        return new Doctor(name, icNo, User.Gender.values()[genderNum], phoneNo, email, dob, emergencyContact, User.Role.DOCTOR, User.Status.ACTIVE, Doctor.Qualification.values()[qualificationNum], Doctor.Specialization.values()[specializationNum]);
    }

    public void previewUpdateDoctorRecord(Doctor d) { //UI
        System.out.println("\nDoctor Record Update Preview");
        printDoctorDetails(d);
    }

    public void displayDoctorRecordMaintenanceList(String outputStr) { //UI
        Helper.displayTitle();
        System.out.println("  Doctor Record Maintenance");
        listAllDoctor(outputStr);
    }

    public int getDoctorRecordMaintenanceListChoice() { //UI
        int choice;
        System.out.print("Enter Doctor No. to select(0 - Doctor Management Menu): ");
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }

    public void printDoctorDetails(Doctor d) { //UI

        System.out.printf("%-20s: %s\n", "Name", d.getName());
        System.out.printf("%-20s: %s\n", "IC No", d.getIcNo());
        System.out.printf("%-20s: %s\n", "Day of birth", d.getDateOfBirth());
        System.out.printf("%-20s: %s\n", "Gender", d.getGender());
        System.out.printf("%-20s: %s\n", "Phone No", d.getPhoneNo());
        System.out.printf("%-20s: %s\n", "Email", d.getEmail());
        System.out.printf("%-20s: %s\n", "Emergency Contact", d.getEmergencyContact());
        System.out.printf("%-20s: %s\n", "Specialization", d.getSpecialization());
        System.out.printf("%-20s: %s\n", "Qualification", d.getQualification());
    }

    public void listAllDoctor(String outputStr) { //UI
        System.out.printf("%-4s %-20s %-20s %-10s %-15s %-15s %-25s %-30s %-20s %-201s%n", "No.", "Name", "IC No.", "Gender", "Date Of Birth", "Phone No", "Emergency Contact", "Email", "Specialization", "Qualification");
        System.out.print(outputStr);
    }

    /*
    ==============================================
     */
    private int selectSpecialization() { //UI

        System.out.println("Select Specialization:");
        System.out.println("1. Pediatrician");
        System.out.println("2. Obstetrician");
        System.out.println("3. Cardiologist");
        System.out.println("4. Gastroenterologist");
        int specialization = scanner.nextInt();
        scanner.nextLine();

        return specialization;
    }

    private int selectQualification() { //UI
        System.out.println("Select Qualification:");
        System.out.println("1. MBBS");
        System.out.println("2. MD");
        System.out.println("3. PhD");
        int qualification = scanner.nextInt();
        scanner.nextLine();

        return qualification;
    }

    public String getDoctorOutputString() { //Control
        Doctor d;
        for (int i = 0; i < doctorList.getNumberOfEntries(); i++) {
            d = doctorList.getData(i);
            sb.append(String.format("%-4s %-20s %-20s %-10s %-15s %-15s %-25s %-30s %-20s %-20s%n",
                    (i + 1) + ".", d.getName(), d.getIcNo(), d.getGender(), d.getDateOfBirth(), d.getPhoneNo(), d.getEmergencyContact(), d.getEmail(), d.getQualification(), d.getSpecialization()));
        }
        String outputStr = sb.toString();
        sb.setLength(0);
        return outputStr;
    }

    private void deleteDoctorRecord(int i) { //Control
        int choice;
        do {
            choice = getDeleteDoctorRecordChoice();
            switch (choice) {
                case 1 -> {
                    doctorList.remove(i);
                    Helper.displaySuccessfulMessage();
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                }
                default ->
                    Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 1 && choice != 2);
    }

    private void updateDoctorRecord(int i) { //Control
        Doctor d = inputUpdateDoctorRecord(doctorList.getData(i));
        previewUpdateDoctorRecord(d);
        int choice;
        while (true) {
            choice = systemUI.getConfirmationChoice();
            switch (choice) {
                case 1 -> {
                    doctorList.replace(i, d);
                    Helper.displaySuccessfulMessage();
                    return;
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                    return;
                }

                default ->
                    Helper.displayInvalidChoiceMessage();
            }
        }

    }

    private void reportDoctor() { //Control
        
        for (int i = 0; i < schedules.getNumberOfEntries(); i++) {
             schedules.getEntry(i);
        }
       
    }

    public static void main(String[] args) {
        DoctorPrePutInClass tryA = new DoctorPrePutInClass();
        tryA.runDoctorModule();
    }

    public String displayDoctorAvailable() {
        String doctorName;
        System.out.println("Enter doctor's name to get all of the doctor busy time: ");
        doctorName = scanner.nextLine();

        return doctorName;
    }

    public void checkDoctorAvailable() { //Ctrl
        String doctorName = displayDoctorAvailable();
        String doctorListName;
        for (int i = 0; i < schedules.getNumberOfEntries(); i++) {
            doctorListName = schedules.getEntry(i).getDoctor().getName();
            if (doctorListName.equals(doctorName)) {
                System.out.println("\n" + i + 1 + "." + schedules.getEntry(i).getTimeDuty());

            } else {
                System.out.println("Duty for the doctor not found.");
                return;
            }
        }
    }

    public void addDutySchedule() { //ctrl

         String scheduleOutput = schedulesTimeOutputString();
        int choice = displayTodayDateAndTimeUI(scheduleOutput);
        switch (choice) {
            case 1 -> {
                String outputString = getDoctorOutputString();
                Doctor doctor = selectDoctor(outputString);
                scanner.nextLine();
                LocalTime time = selectTime();

                schedules.add(new DutySchedule(time, doctor));
            }
            case 0 -> {
                return;
            }
            default ->
                Helper.displayInvalidChoiceMessage();
        }

    }

    public int displayTodayDateAndTimeUI(String scheduleOutput) {
    LocalDate today = LocalDate.now();

    System.out.println("    " + today + "'s Schedule");
    System.out.println("=====================================");

    if (scheduleOutput == null || scheduleOutput.isBlank()) {
        System.out.println("No duty schedules available.");
    } else {
        System.out.println(scheduleOutput);
    }

    System.out.println("\nDo you want to add duty? (1=yes 0=no) :");
    return systemUI.getChoice();
}
    public String schedulesTimeOutputString() {
        sb.setLength(0); 
        for (int i = 0; i < schedules.getNumberOfEntries(); i++) {
            sb.append(String.format("%d. Time: %s\tDoctor: %s%n",
                    i + 1,
                    schedules.getEntry(i).getTimeDuty().toString(),
                    schedules.getEntry(i).getDoctor().getName()));
        }
        String outputString = sb.toString();
        sb.setLength(0); 
        return outputString;
    }

    public void listAllSchedule(String outputString) {
        if (schedules.getNumberOfEntries() == 0) {
            System.out.println("No duty schedules available.");
        } else {
            System.out.println("\nCurrent Duty Schedules:");
            System.out.println(outputString);
        }
    }


    public LocalTime selectTime() { //UI
        System.out.println("Select Time (hour)");
        int timeHour = scanner.nextInt();
        System.out.println("Select Time (minute)");
        int timeMinute = scanner.nextInt();
        scanner.nextLine();
        return LocalTime.of(timeHour, timeMinute);
    }

    public Doctor selectDoctor(String outputString) { //UI
        listAllDoctor(outputString);
        System.out.println("Select Doctor :");
        int doctorSelect;

        doctorSelect = scanner.nextInt() - 1;

        try {
            if (doctorSelect > 0 || doctorSelect < doctorList.getNumberOfEntries()) {
                Doctor doctor = doctorList.getData(doctorSelect);
                return doctor;
            }
        } catch (Exception e) {
        }
        return null;

    }

    public Appointment returnFrontAppointmentQueue() {//Ctrl
        return medicalAppointmentQueue.getFront();
    }

    public void displayAcceptAppointment() {//UI
        Helper.displayTitle();
        System.out.println("      Appointment Queue");
        System.out.println("Medical Appointment Queue");
    }

    public void acceptAppointment() {//CTRL
        Doctor d = selectDoctor(getDoctorOutputString());
        displayAcceptAppointment();
        Appointment a = returnFrontAppointmentQueue();
        System.out.println(a);

        System.out.println("Do you want to accept this appointment?");
        int choice = systemUI.getChoice();
        switch (choice) {
            case 1 -> {
                Appointment ma = medicalAppointmentQueue.dequeue();
                medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(d, ma));
            }

            case 2 -> {
                medicalAppointmentQueue.dequeue();
                System.out.println("Appointment Rejected");
                return;
            }
            default ->
                Helper.displayInvalidChoiceMessage();
        }

    }
}
