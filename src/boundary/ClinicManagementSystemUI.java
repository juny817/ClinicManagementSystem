/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import entity.Appointment;
import entity.Appointment.AppointmentType;
import entity.MedicalAppointmentAccepted;
import entity.Doctor;
import entity.Patient;
import entity.PatientDiagnosis;
import entity.PatientDiagnosis.DiagnosisType;
import entity.Patient.BloodType;
import entity.User;
import entity.User.Gender;
import entity.User.Role;
import entity.User.Status;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
import utility.Helper;
/**
 *
 * @author ng jun yong
 */
public class ClinicManagementSystemUI {
    Scanner scanner = new Scanner(System.in);
    private static int patientCounter = 0; // counter for patient registration id
    private static int appointmentCounter = 0; // counter for patient appointment id
    private static int diagnosisCounter = 0; // counter for patient diagnosis id
    private static final String CURRENTDAY = new SimpleDateFormat("yyyyMMdd").format(new Date()); // for generate unique id
    private final LocalDate today = LocalDate.now();
    
    // Main Menu
    public int getMainMenuChoice(){
        int choice;
        Helper.displayTitle();
        System.out.println("\t Main Menu");
        System.out.println("0. Exit");
        System.out.println("1. Patient Management");
        System.out.println("2. Doctor Management");
        System.out.println("3. Consultant Management");
        System.out.println("4. Medical Treatment Management");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    // Patient Module - Main Menu
    public int getPatientMenuChoice(){
        int choice;
        Helper.displayTitle();
        System.out.println("      Patient Management");
        System.out.println("0. Main Menu");
        System.out.println("1. Patient Registration");
        System.out.println("2. Record Maintenance");
        System.out.println("3. Queuing Management");
        System.out.println("4. Report");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    // Patient Module - Patient Registration
    public Patient inputPatientDetails(){
        Helper.displayTitle();
        System.out.println("     Patient Registration");
        System.out.println("Fill in patient details");
        String name = inputName();
        String icNo = inputICNo();
        int gender = selectGender();
        int bloodType = selectBloodType();
        double weight = inputWeight();
        double height = inputHeight();
        String dob = inputDayOfBirth();
        String phoneNo = inputPhoneNo();
        String email = inputEmail();
        // String address = inputAddress();
        String emergencyContact = inputEmergencyContact();
        return new Patient("", BloodType.values()[bloodType - 1], height, weight, name, icNo, Gender.values()[gender - 1], phoneNo, email, dob, emergencyContact, Role.PATIENT, Status.ACTIVE);
    }
    
    // Patient Module - Patient Registration - Patient Registration Preview
    public void previewPatientRegistration(Patient p){
        System.out.println("\nPatient Registration Preview");
        printPatientDetails(p);
    }   
    
    // Patient Module - Record Maintenance - Title
    public void displayPatientRecordMaintenanceTitle(){
        Helper.displayTitle();
        System.out.println("  Patient Record Maintenance");
    }
    
    // Patient Module - Record Maintenance - After Selected Patient
    public int displayAfterSelectPatient(Patient p){
        displayPatientRecordMaintenanceTitle();
        printPatientDetails(p);
        System.out.println("0. Go Back");
        System.out.println("1. Update Record");
        System.out.println("2. Delete Record");
        int choice = getChoice();
        return choice;
    }
    
    // Patient Module - Record Maintenance - Update Patient Record
    public Patient inputUpdatePatientRecord(Patient p){
        Helper.displayTitle();
        System.out.println("    Update Patient's Record");
        System.out.println("(Leave blank if unchange)");
        System.out.println("Current Name: " + p.getName());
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
        
        return new Patient(p.getPatientID(), BloodType.values()[bloodTypeNum], heightNum, weightNum, name, icNo, Gender.values()[genderNum], phoneNo, email, dob, emergencyContact, Role.PATIENT, Status.ACTIVE);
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
    
    // Patient Module - Record Maintenance - Patient List
    public void displayPatientRecordMaintenanceList(String outputStr){
        displayPatientRecordMaintenanceTitle();
        listAllPatient(outputStr);
    }
        
    // Patient Module - Queuing Management - Title
    public void displayQueuingManagementTitle(){
        Helper.displayTitle();
        System.out.println("      Queuing Management");
    }

    // Patient Module - Queuing Management - Menu
    public int getQueuingManagementChoice(){
        int choice;
        displayQueuingManagementTitle();
        System.out.println("0. Patient Management Menu");
        System.out.println("1. Make Appointment");
        System.out.println("2. Show Appointment Queue");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    // Patient Module - Queuing Management - Patient List
    public void displayQueuingManagementList(String outputStr){
        displayQueuingManagementTitle();
        listAllPatient(outputStr);
    }
    
    // Patient Module - Queuing Management - Make Appointment
    public Appointment inputMakeAppointment(Patient p){
       Helper.displayTitle();
       System.out.println("       Make Appointment");
       printPatientDetails(p);
       
       LocalDate date = inputDate();
       LocalTime time = inputTime();
       AppointmentType appointmentType = selectAppointmentType();
       String purpose = inputAppointmentPurpose();
       
       return new Appointment("", p, date, time, appointmentType, purpose, today, Appointment.AppointmentStatus.PENDING);
    }
    
    // Patient Module - Queuing Management - Appointment Queue
    public void displayAppointmentQueue(String medicalOutputString, String consultationOutputString){
        Helper.displayTitle();
        System.out.println("      Appointment Queue");
        System.out.println("Medical Appointment Queue");
        listAppointmentQueue(medicalOutputString);
        System.out.println("\nConsultation Appointment Queue");
        listAppointmentQueue(consultationOutputString);
    }
    
    // Patient Module - Queuing Management - Print Appointment Queue
    public void listAppointmentQueue(String outputStr){
        System.out.printf("%-4s %-14s %-20s %-20s %-20s %-20s %-30s%n", "No.", "Appointment ID", "Patient Name", "Appointment Date", "Appointment Time", "Appointment Type", "Purpose");
        System.out.print(outputStr);
    }
    
    // Patient Module - Report - Menu
    public int getPatientReportMenuChoice(){
        int choice;
        Helper.displayTitle();
        System.out.println("       Patient Report");
        System.out.println("0. Patient Management Menu");
        System.out.println("1. Patient Registration Report");
        System.out.println("2. Patient Appointment Report");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    // Patient Module - Report - Patient Registration Report
    public void displayPatientRegistrationReport(String outputString){
        Helper.displayTitle();
        System.out.println("  Patient Registration Report");
        System.out.print(outputString);
    }
    
    // Patient Module - Report - Patient Appointment Report
    public void displayPatientAppointmentReport(String outputString){
        Helper.displayTitle();
        System.out.println("  Patient Appointment Report");
        System.out.print(outputString);
    }
    
    // Patient Module - List All Patients
    public void listAllPatient(String outputStr){
        System.out.printf("%-4s %-14s %-20s %-20s %-10s %-10s %-15s %-13s %-20s %-30s%n", "No.", "Patient ID", "Name", "IC No.", "Gender", "Blood Type", "Date Of Birth", "Phone No", "Emergency Contact", "Email");
        System.out.print(outputStr);
    }
    
    // Confirmation Message
    public int getConfirmationChoice(){
        int choice;
        System.out.println("\nConfirm?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    // Patient Module - Print Patient Details
    public void printPatientDetails(Patient p){
        if (!p.getPatientID().isBlank()) {
            System.out.printf("%-20s: %s\n", "Patient ID", p.getPatientID());   
        }
        System.out.printf("%-20s: %s\n", "Name", p.getName());
        System.out.printf("%-20s: %s\n", "IC No", p.getIcNo());
        System.out.printf("%-20s: %s\n", "Day of birth", p.getDateOfBirth());
        System.out.printf("%-20s: %s\n", "Gender", p.getGender());
        System.out.printf("%-20s: %s\n", "Blood type", p.getBloodType());
        System.out.printf("%-20s: %scm\n", "Height", p.getHeight());
        System.out.printf("%-20s: %skg\n", "Weight", p.getWeight());
        System.out.printf("%-20s: %s\n", "Phone No", p.getPhoneNo());
        System.out.printf("%-20s: %s\n", "Email", p.getEmail());
        System.out.printf("%-20s: %s\n", "Emergency Contact", p.getEmergencyContact());
    }
    
    // Patient Module - Patient Registration - Generate Patient ID
    public String generatePatientID(){
        patientCounter++;
        String patientId = String.format("P%s-%04d", CURRENTDAY, patientCounter);
        return patientId;
    }
    
    // Patient Module - Queuing Management - Generate Appointment ID
    public String generateAppointmentID(){
        appointmentCounter++;
        String appointmentId = String.format("A%s-%04d", CURRENTDAY, appointmentCounter);
        return appointmentId;
    }
    
    // Patient Module - Input Fields
    public LocalDate inputDate() {
        while (true) {
            System.out.print("Enter date (yyyy-MM-dd): ");
            String dateStr = scanner.nextLine();

            try {
                return LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format! Try again (yyyy-MM-dd).");
            }
        }
    }
    
    public LocalTime inputTime() {
        while (true) {
            System.out.print("Enter time (HH:mm): ");
            String timeStr = scanner.nextLine();

            try {
                return LocalTime.parse(timeStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format! Try again (HH:mm).");
            }
        }
    }
    
    public String inputAppointmentPurpose(){
        System.out.print("Enter appointment purpose: ");
        String purpose = scanner.nextLine();
        return purpose;
    }
    
    public AppointmentType selectAppointmentType(){
        System.out.println("Appointment Type");
        System.out.println("1. Medical");
        System.out.println("2. Consultation");
        System.out.print("Select appointment type: ");
        int appoinmentType = scanner.nextInt();
        if (appoinmentType <= 0 || appoinmentType > 2) {
            appoinmentType = 2;
        }
        scanner.nextLine();
        
        return AppointmentType.values()[appoinmentType - 1];
    }
    
    public String inputName(){
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        return name;
    }
    
    public String inputICNo(){
        System.out.print("Enter IC No: ");
        String icNo = scanner.nextLine();
        return icNo;
    }
    
    public double inputWeight(){
        System.out.print("Enter weight(kg): ");
        double weight = scanner.nextDouble();
        scanner.nextLine();
        return weight;
    }
    
    public double inputHeight(){
        System.out.print("Enter height(cm) : ");
        double height = scanner.nextDouble();
        scanner.nextLine();
        return height;
    }
    
    public String inputDayOfBirth(){
        System.out.print("Enter day of birth(yyyy-MM-dd): ");
        String dateOfBirth = scanner.nextLine();
        return dateOfBirth;
    }
    
    public String inputPhoneNo(){
        System.out.print("Enter phone number: ");
        String phoneNo = scanner.nextLine();
        return phoneNo;
    }
    
    public String inputEmail(){
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        return email;
    }
    
    public String inputAddress(){
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        return address;
    }
    
    public String inputEmergencyContact(){
        System.out.print("Enter emergency contact: ");
        String emergencyContact = scanner.nextLine();
        return emergencyContact;
    }
    
    public int selectGender(){
        System.out.println("Gender");
        System.out.println("1. Male");
        System.out.println("2. Female");
        System.out.println("3. Other");
        System.out.print("Select gender: ");
        int gender = scanner.nextInt();
        if (gender <= 0 || gender > 3) {
            gender = 3;
        }
        scanner.nextLine();
        return gender;
    }
    
    public int selectBloodType(){
        System.out.println("Blood Type");
        System.out.println("1. A");
        System.out.println("2. B");
        System.out.println("3. AB");
        System.out.println("4. O");
        System.out.println("5. Unknown");
        System.out.print("Select blood type: ");
        int bloodType = scanner.nextInt();
        if (bloodType <= 0 || bloodType > 5) {
            bloodType = 5;
        }
        scanner.nextLine();
        return bloodType;
    }
    
    public int getChoice(){
        int choice;
        while(true){
            try{
                System.out.print("Enter choice: ");
                choice = scanner.nextInt();
                if (choice < 0 || choice > 2) {
                    scanner.nextLine();
                    Helper.displayInvalidChoiceMessage();
                    continue;
                }
                scanner.nextLine();
                break;
            }catch(InputMismatchException e){
                scanner.nextLine();
                Helper.displayInvalidChoiceMessage();
            }
        }
        return choice;
    }

    public int getSearchingChoice(){
        System.out.println("0. Go Back");
        System.out.println("1. Search patient by ID");
        System.out.println("2. Select patient from list");
        int choice = getChoice();
        return choice;
    }
    
    public int getPatientListChoice(){
        System.out.print("Enter patient No. to select(0 - Go Back, A - Ascending Order, D - Descending Order): ");
        while(true){
            String input = scanner.nextLine().trim().toUpperCase();
            switch(input) {
                case "A" -> {
                    return -1;
                }
                case "D" -> {
                    return -2;
                }
                case "0" -> {
                    return 0;
                }
                case "" ->{}
                default -> {
                    try {
                        int choice = Integer.parseInt(input);
                        if (choice < 0) {
                            return -3;
                        }
                        return choice;
                    } catch(NumberFormatException e) {
                        return -3;
                    }
                }
            }
        }
    }
    
    public String displaySearchPatientID(){
        System.out.print("Enter patient ID (0 - Go Back): ");
        String searchID = scanner.nextLine();
        return searchID;
    }
    
    // Patient Module - End
    
    //Medical Treatment Module
    public int getMedicalTreatmentMenuChoice(){
        int choice;
        
        Helper.displayTitle();
        System.out.println(" Medical Treatment Management");
        System.out.println("0. Main Menu");
        System.out.println("1. Create Patient Diagnosis");
        System.out.println("2. Delete Latest Patient Diagnosis");
        System.out.println("3. Show All Patient Diagnosis");
        System.out.println("4. Medical Treatment Report");
        System.out.println("Enter choice: ");
        
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        
        return choice;
    }
    
    public void diagosisRecord(String outputStr){
        Helper.displayTitle();
        System.out.println("    Create Patient Diagosis");
        listAcceptedAppointment(outputStr);
    }
    
    public void listAcceptedAppointment(String outputStr){
        System.out.printf("%-4s %-14s %-20s %-20s %-20s %-20s %-20s %-30s%n", "No.", "Appointment ID", "Patient Name", "Doctor Name", "Appointment Date", "Appointment Time", "Appointment Type", "Purpose");
        System.out.print(outputStr);
    }
    
    public int getAppoinmentListChoice(){
        int choice;
        System.out.print("Enter appointment No. to select(0 - Patient Diagnosis Management Menu): ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    public PatientDiagnosis inputDiagnosisRecord(MedicalAppointmentAccepted a){
        
        System.out.println("Fill up the patient diagnosis details");
        String illness = inputIllness();
        String bloodPressure = inputBloodPressure();
        String allergies = inputAllergies();
        String diagnosis = inputDiagnosis();
        DiagnosisType type = selectDiagnosisType();
        String medications = inputMedications();
        
        
        return new PatientDiagnosis("", a, illness, bloodPressure, allergies, diagnosis, type, medications);
    }
    
    public String generateDiagnosisID(){
        diagnosisCounter++;
        String diagnosisId = String.format("PD%s-%04d", CURRENTDAY, diagnosisCounter);
        return diagnosisId;
    }
    
    public String inputIllness(){
        System.out.println("Enter the present illness of patient: ");
        String illness = scanner.nextLine();
        return illness;
    }
    
    public String inputBloodPressure(){
        System.out.println("Enter the blood pressure of patient: ");
        String bloodPressure = scanner.nextLine();
        return bloodPressure;
    }
    
    public String inputAllergies(){
        System.out.println("Enter the allergies of patient: ");
        String allergies = scanner.nextLine();
        return allergies;
    }
    
    public String inputDiagnosis(){
        System.out.println("Enter the diagnosis of patient: ");
        String diagnosis = scanner.nextLine();
        return diagnosis;
    }
    
    public String inputMedications(){
        System.out.println("Enter the medications: ");
        String medications = scanner.nextLine();
        return medications;
    }
    
    public DiagnosisType selectDiagnosisType(){
        System.out.println("Diagnosis Type");
        System.out.println("1. Infectious Diseases");
        System.out.println("2. Chronic Diseases");
        System.out.println("3. Skin Condition");
        System.out.print("Select diagnosis type: ");
        int diagnosisType = scanner.nextInt();
        if (diagnosisType <= 0 || diagnosisType > 3) {
            diagnosisType = 3;
        }
        scanner.nextLine();
        
        return DiagnosisType.values()[diagnosisType - 1];
    }
    
    public void listAllDiagnosis(String outputStr){
        System.out.printf("%-4s %-14s %-20s %-20s %-10s %-10s %-15s %-13s %-20s%n", "No.", "Diagnosis ID", "Name", "Present Illness", "Blood Pressure", "Allergies", "Diagnosis", "Diagnosis Type", "Medication");
        System.out.print(outputStr);
    }
    
    public int getDeleteDiagnosisRecordChoice(){
        int choice;
        System.out.println("Confirm delete this diagnosis record?");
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

    public void displayDiagnosisRecordList(String outputStr){
        Helper.displayTitle();
        System.out.println("  Diagnosis Record");
        listAllDiagnosis(outputStr);
    }

    public int getDiagnosisRecordListChoice(){
        int choice;
        System.out.print("Enter diagnosis No. to select(0 - Patient Diagnosis Management Menu): ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
         scanner.nextLine();
        return choice;
      }

    public void printPatientDiagnosisDetails(PatientDiagnosis pd){
        if (!pd.getDiagnosisID().isBlank()) {
            System.out.printf("%-20s: %s\n", "Patient ID", pd.getDiagnosisID());   
        }
        System.out.printf("%-20s: %s\n", "Patient Name", pd.getAcceptedAppointment().getAppointment().getPatient().getName());
        System.out.printf("%-20s: %s\n", "Doctor Name", pd.getAcceptedAppointment().getDoctor().getName());
        System.out.printf("%-20s: %s\n", "Present Illness", pd.getPresentIllness());
        System.out.printf("%-20s: %s\n", "Blood Pressure", pd.getBloodPressure());
        System.out.printf("%-20s: %s\n", "Allergies", pd.getAllergies());
        System.out.printf("%-20s: %s\n", "Diagnosis", pd.getDiagnosis());
        System.out.printf("%-20s: %s\n", "Diagnosis Type", pd.getType());
        System.out.printf("%-20s: %s\n", "Medications", pd.getMedications());
    }
    
    public int getMedicalTreatmentReportMenuChoice(){
        int choice;
        Helper.displayTitle();
        System.out.println("   Medical Treatment Report");
        System.out.println("0. Patient Management Menu");
        System.out.println("1. Diagnosis Type Report");
        System.out.println("2. Medical History Report");
        System.out.print("Enter choice: ");
        try{
            choice = scanner.nextInt();
        }catch(InputMismatchException e){
            choice = -1;
        }
        scanner.nextLine();
        
        return choice;
    }
  
    public void displayAllPatientDiagnosis(String outputString){
        Helper.displayTitle();
        System.out.println("       Patient Diagnosis");
        System.out.print(outputString);
    }

    public void displayMedicalHistoryReport(String outputString){
        Helper.displayTitle();
        System.out.println("    Medical History Report");
        System.out.print(outputString);
    }

    public void displayDiagnosisTypeReport(String outputString){
        Helper.displayTitle();
        System.out.println("     Diagnosis Type Report");
        System.out.print(outputString);
    }

    // Medical Treatment Module - End
    /*
    ==============================================
     */
    
    /*
    ==============================================
    */
    
    // Doctor Module
    
    public void displayAcceptAppointment() {//UI
        Helper.displayTitle();
        System.out.println("      Appointment Queue");
        System.out.println("Now Serving");
    }
    
    public int displayUpdateAcceptedAppointment(String outputStr) {//UI
        int choice;
        Helper.displayTitle();
        System.out.println("      Accepted Appointment");
        System.out.println(outputStr);
        if (!outputStr.isBlank()) {
            System.out.println("Select completed appointment(0 - back): ");
            choice = scanner.nextInt();
            scanner.nextLine();
        }
        else{
            System.out.println("No accepted appointment");
            return 0;
        }
        return choice;
    }
    
    public int getSelectDoctor(String outputString) { //UI
        listAllDoctor(outputString);
        System.out.println("Select Doctor :");
        int doctorSelect;

        doctorSelect = scanner.nextInt() - 1;
        
        return doctorSelect;

    }
 
    public LocalTime selectTime() { //UI
        System.out.println("Select Time (hour)");
        int timeHour = scanner.nextInt();
        System.out.println("Select Time (minute)");
        int timeMinute = scanner.nextInt();
        scanner.nextLine();
        return LocalTime.of(timeHour, timeMinute);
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
        return getChoice();
    }

    public void listAllDoctor(String outputStr) { //UI
        System.out.printf("%-4s %-20s %-20s %-10s %-15s %-15s %-25s %-30s %-20s %-201s%n", "No.", "Name", "IC No.", "Gender", "Date Of Birth", "Phone No", "Emergency Contact", "Email", "Specialization", "Qualification");
        System.out.print(outputStr);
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
        System.out.println("5. Accept Appointment");
        System.out.println("6. Update Accepted Appointment Status");
        System.out.println("7. Duty Frequency Report");
        System.out.println("8. Doctor Duty Summary Statistics");
        System.out.println("Enter Choice:");
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException x) {
            choice = -1;
        }
        scanner.nextLine();
        return choice;
    }
    
    public Doctor inputDoctorDetails() { //UI
        Helper.displayTitle();
        System.out.println("    Doctor Registration");
        System.out.println("Fill in doctor details");
        String name = inputName();
        String icNo = inputICNo();
        int gender = selectGender();
        String phoneNo = inputPhoneNo();
        String email = inputEmail();
        String emergencyContact = inputEmergencyContact();
        String dob = inputDayOfBirth();
        int specialization = selectSpecialization();
        int qualification = selectQualification();
        return new Doctor(name, icNo, User.Gender.values()[gender - 1], phoneNo, email, dob, emergencyContact, User.Role.DOCTOR, User.Status.ACTIVE, Doctor.Qualification.values()[qualification - 1], Doctor.Specialization.values()[specialization - 1]);
    }
    
    public void previewDoctorRegistration(Doctor d) { //UI
        System.out.println("\nDoctor Registration Preview");
        printDoctorDetails(d);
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
        String name = inputName();
        name = name.isBlank() ? d.getName() : name;

        System.out.println("\nCurrent IC No: " + d.getIcNo());
        String icNo = inputICNo();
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
        String dob = inputDayOfBirth();
        dob = dob.isBlank() ? d.getDateOfBirth() : dob;

        System.out.println("\nCurrent Phone No: " + d.getPhoneNo());
        String phoneNo = inputPhoneNo();
        phoneNo = phoneNo.isBlank() ? d.getPhoneNo() : phoneNo;

        System.out.println("\nCurrent Email: " + d.getEmail());
        String email = inputEmail();
        email = email.isBlank() ? d.getEmail() : email;

        System.out.println("\nCurrent Emergency Contact: " + d.getEmergencyContact());
        String emergencyContact = inputEmergencyContact();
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
    
    public String displayDoctorAvailable() {
        String doctorName;
        System.out.println("Enter doctor's name to get all of the doctor busy time: ");
        doctorName = scanner.nextLine();

        return doctorName;
    }
    
    public void displayDoctorReport(String reportOutput) {
        System.out.println(reportOutput);
    }

    // Doctor Module - End
}
