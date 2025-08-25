/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import adt.SortedLinkedList;
import adt.SortedListInterface;
import entity.Doctor;
import entity.Patient;
import entity.User;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;
import utility.Helper;

/**
 *
 * @author yys87
 */
public class DoctorPrePutInClass {

    Scanner scanner = new Scanner(System.in);
    private final LocalDate today = LocalDate.now();
    private SortedListInterface<Doctor> doctorList = new SortedLinkedList<>();
    private ClinicManagementSystemUI systemUI = new ClinicManagementSystemUI();
    private StringBuilder sb = new StringBuilder();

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
            choice = systemUI.getDoctorMenuChoice();;
            
            switch (choice) {
                case 0 -> {
                }
                case 1 ->
                    doctorRegistration();
                case 2 ->
                    doctorRecordMaintenance();
                case 3 ->
                    addDuty();
                case 4 ->
                    checkDoctorAvailable();
                case 5->
                    reportDoctor();
                default ->
                    Helper.displayInvalidChoiceMessage();

            }
        } while (choice != 0);
    }

    public void doctorRegistration() { //Control
        Doctor d = inputDoctorDetails();
        
        previewDoctorRegistration(d);
        while(true){
        int choice = systemUI.getConfirmationChoice();
        switch(choice){
            case 1->{
                doctorList.add(d);
                Helper.displaySuccessfulMessage();
                return;
            }
            case 2-> {
                Helper.displayCancelledMessage();
                return;
            }
            default -> Helper.displayCancelledMessage();
        }
        }
    }

 

    public void addDuty() {
      
    }

    public void checkDoctorAvailable() {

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
        String dob = systemUI.inputDayOfBirth().toString();
        int specialization = selectSpecialization();
        int qualification = selectQualification();
        return new Doctor(name, icNo, User.Gender.values()[gender - 1], phoneNo, email, dob, emergencyContact, User.Role.DOCTOR, User.Status.ACTIVE, Doctor.Qualification.values()[qualification - 1], Doctor.Specialization.values()[specialization-1]);

    }

    public void previewDoctorRegistration(Doctor d) { //UI
        System.out.println("\nDoctor Registration Preview");
        printDoctorDetails(d);
    }
   public void doctorRecordMaintenance() {
        systemUI.displayDoctorRecordMaintenanceList(getDoctorOutputString());
        int choice;
        while(true){
            choice = systemUI.getDoctorRecordMaintenanceListChoice();
            if(choice == 0){
                runDoctorModule();
                scanner.nextLine();
            }
            if (choice > 0 && choice <= doctorList.getNumberOfEntries()) { 
                int selection = displayDoctorRecordMaintenanceMenu(doctorList.getData(choice - 1));
                
                switch(selection){
                    case 1 -> updateDoctorRecord(choice - 1);
                    case 2 -> deleteDoctorRecord(choice - 1);
                    default ->{}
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
        String dob = systemUI.inputDayOfBirth().toString();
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

        System.out.println("Current Specialization" + d.getSpecialization());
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

        System.out.println("Current Qualification" + d.getQualification());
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
        System.out.println("\nPatient Record Update Preview");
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
        System.out.printf("%-4s %-20s %-20s %-10s %-15s %-13s %-20s %-30s %-20s %-20s%n", "No.", "Name", "IC No.", "Gender", "Date Of Birth", "Phone No", "Emergency Contact", "Email", "Specialization", "Qualification");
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
        System.out.println(doctorList.getNumberOfEntries());
        for (int i = 0; i < doctorList.getNumberOfEntries(); i++) {
            d = doctorList.getData(i);
            sb.append(String.format("%-4s %-14s %-20s %-20s %-10s %-10s %-15s %-13s %-20s %-30s%n",
                    (i + 1) + ".", d.getName(), d.getIcNo(), d.getGender(), d.getDateOfBirth(), d.getPhoneNo(), d.getEmergencyContact(), d.getEmail(), d.getQualification(), d.getSpecialization()));
        }
        String outputStr = sb.toString();
        sb.setLength(0);
        return outputStr;
    }

    private void deleteDoctorRecord(int i) { //Control
              int choice;
        do{
            choice = systemUI.getDeleteDoctorRecordChoice();
            switch(choice){
                case 1 -> {
                    doctorList.remove(i);
                    Helper.displaySuccessfulMessage();
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }while(choice != 1 && choice != 2);
    }

    private void updateDoctorRecord(int i) { //Control
        Helper.displayTitle();
        System.out.println("    Update Doctor's Record");
        System.out.println("(Leave blank if unchange)");
        System.out.println("Current Name: " + d.getName());
        String name = inputName();
        name = name.isBlank() ? p.getName(): name;
        
        System.out.println("\nCurrent IC No: " + p.getIcNo());
        String icNo = inputICNo();
        icNo = icNo.isBlank() ? p.getIcNo() : icNo;
        
        System.out.println("\nCurrent Gender: " + p.getGender());
        System.out.println("1. Male");
        System.out.println("2. Female");
        System.out.println("3. Other");
        System.out.print("Select gender: ");
        String gender = scanner.nextLine();
        int genderNum = p.getGender().ordinal();
        if (!gender.isBlank()) {
            try{
                genderNum = Integer.parseInt(gender) - 1;
            }catch (NumberFormatException e){
            }
        }
        
        System.out.println("\nCurrent Blood Type: " + p.getBloodType());
        System.out.println("1. A");
        System.out.println("2. B");
        System.out.println("3. AB");
        System.out.println("4. O");
        System.out.println("5. Unknown");
        System.out.print("Select blood type: ");
        String bloodType = scanner.nextLine();
        int bloodTypeNum = p.getBloodType().ordinal();
        if (!bloodType.isBlank()) {
            try{
                bloodTypeNum = Integer.parseInt(bloodType) - 1;
            }catch (NumberFormatException e){
            }
        }
        
        System.out.println("\nCurrent Weight: " + p.getWeight() + "kg");
        System.out.print("Enter weight(kg) : ");
        String weight = scanner.nextLine();
        double weightNum = p.getWeight();
        if (!weight.isBlank()) {
            try {
                weightNum = Double.parseDouble(weight);
            } catch (NumberFormatException e) {
            }
        }
        
        System.out.println("\nCurrent Height: " + p.getHeight() + "cm");
        System.out.print("Enter height(cm) : ");
        String height = scanner.nextLine();
        double heightNum = p.getHeight();
        if (!height.isBlank()) {
            try {
                heightNum = Double.parseDouble(height);
            } catch (NumberFormatException e) {
            }
        }
        
        System.out.println("\nCurrent Date Of Birth: " + p.getDateOfBirth());
        String dob = inputDayOfBirth();
        dob = dob.isBlank() ? p.getDateOfBirth(): dob;
        
        System.out.println("\nCurrent Phone No: " + p.getPhoneNo());
        String phoneNo = inputPhoneNo();
        phoneNo = phoneNo.isBlank() ? p.getPhoneNo(): phoneNo;
        
        System.out.println("\nCurrent Email: " + p.getEmail());
        String email = inputEmail();
        email = email.isBlank() ? p.getEmail(): email;
        
        System.out.println("\nCurrent Emergency Contact: " + p.getEmergencyContact());
        String emergencyContact = inputEmergencyContact();
        emergencyContact = emergencyContact.isBlank() ? p.getEmergencyContact() : emergencyContact;
        
        return new Patient(p.getPatientID(), Patient.BloodType.values()[bloodTypeNum], heightNum, weightNum, name, icNo, User.Gender.values()[genderNum], phoneNo, email, dob, emergencyContact, User.Role.PATIENT, User.Status.ACTIVE);
    }
    
    // Patient Module - Record Maintenance - Update Patient Preview
    public void previewUpdatePatientRecord(Patient p){
        System.out.println("\nPatient Record Update Preview");
        printPatientDetails(p);
    }   
    
    // Patient Module - Record Maintenance - Delete Patient Record
    public int getDeletePatientRecordChoice(){
        int choice;
        System.out.println("Confirm delete this patient's record?");
        System.out.println("1. Confirm");
        System.out.println("2. Cancel");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
        
    }

    private void reportDoctor() { //Control
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public static void main(String[] args) {
        DoctorPrePutInClass tryA = new DoctorPrePutInClass();
        tryA.runDoctorModule();
    }
}
