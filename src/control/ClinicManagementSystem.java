/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import adt.ArrayList;
import adt.CircularLinkedQueue;
import adt.ListInterface;
import adt.QueueInterface;
import adt.StackInterface;
import adt.ArrayStack;
import adt.SortedLinkedList;
import adt.SortedListInterface;
import utility.Helper;
import boundary.ClinicManagementSystemUI;
import entity.Patient;
import dao.Initializer;
import entity.Appointment;
import entity.Appointment.AppointmentType;
import entity.Doctor;
import boundary.ManageConsultationUI;
import entity.DutySchedule;
import entity.MedicalAppointmentAccepted;
import entity.Patient.BloodType;
import entity.PatientDiagnosis;
import entity.User.Gender;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

/**
 *
 * @author ng jun yong
 */
public class ClinicManagementSystem {
    
    private final ClinicManagementSystemUI systemUI = new ClinicManagementSystemUI();
    
    private ListInterface<Patient> patientList = new ArrayList<>();
    private ListInterface<MedicalAppointmentAccepted> medicalAppointmentAcceptedList = new ArrayList<>();
    private ListInterface<DutySchedule> schedules = new ArrayList<>();
    private ListInterface<MedicalAppointmentAccepted> medicalAppointmentCompletedList = new ArrayList<>();
    
    private QueueInterface<Appointment> medicalAppointmentQueue = new CircularLinkedQueue<>();
    private QueueInterface<Appointment> consultationAppointmentQueue = new CircularLinkedQueue<>();
    
    private StackInterface<PatientDiagnosis> diagnosisStack = new ArrayStack<>();
    
    private SortedListInterface<Doctor> doctorList = new SortedLinkedList<>();
    
    private final LocalDate today = LocalDate.now();
    
    private StringBuilder sb = new StringBuilder();
    
    public ClinicManagementSystem(){
        patientList = Initializer.initializePatients();
        medicalAppointmentQueue = Initializer.initializeMedicalAppointments(patientList);
        consultationAppointmentQueue = Initializer.initializeConsultationAppointments(patientList);
        doctorList = Initializer.initializeDoctor();
        medicalAppointmentAcceptedList = Initializer.initiallizeAcceptedMedicalAppointment(doctorList, medicalAppointmentQueue);
        for (int i = 0; i < 5; i++) {
            medicalAppointmentCompletedList.add(medicalAppointmentAcceptedList.remove(i));
        }
        diagnosisStack = Initializer.initializeDiagnosis(medicalAppointmentCompletedList);
        manageConsultation = new ManageConsultation(consultationAppointmentQueue, doctorList);
        
        schedules.add(new DutySchedule(LocalTime.parse("12:30"), doctorList.getData(0)));
        schedules.add(new DutySchedule(LocalTime.parse("13:30"), doctorList.getData(0)));
        schedules.add(new DutySchedule(LocalTime.parse("14:30"), doctorList.getData(0)));
        schedules.add(new DutySchedule(LocalTime.parse("12:00"), doctorList.getData(1)));
        schedules.add(new DutySchedule(LocalTime.parse("13:00"), doctorList.getData(1)));
        schedules.add(new DutySchedule(LocalTime.parse("15:30"), doctorList.getData(2)));
        schedules.add(new DutySchedule(LocalTime.parse("10:00"), doctorList.getData(3)));
        schedules.add(new DutySchedule(LocalTime.parse("16:00"), doctorList.getData(4)));
        schedules.add(new DutySchedule(LocalTime.parse("14:00"), doctorList.getData(5)));
        schedules.add(new DutySchedule(LocalTime.parse("16:30"), doctorList.getData(5)));
        
    }
    
    // System Start
    public void runSystem(){
        int choice;
        do {
            choice = systemUI.getMainMenuChoice();
            switch(choice){
                case 0 -> Helper.displayExitMessage(); // exit program
                case 1 -> runPatientModule(); // patient module
                case 2-> runDoctorModule();
                case 3 -> runConsultationModule();
                case 4 -> runMedicalTreatmentModule();
                default -> Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }
    
    // Patient Module
    public void runPatientModule(){
        int choice;
        do {
            choice = systemUI.getPatientMenuChoice();
            switch(choice){
                case 0 -> {}
                case 1 -> patientRegistration();
                case 2 -> patientRecordMaintenance();
                case 3 -> queuingManagement();
                case 4 -> patientReport();
                default -> Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }
    
    // Patient Module - Patient Registration
    public void patientRegistration(){
        Patient p = systemUI.inputPatientDetails();
        systemUI.previewPatientRegistration(p);
        int choice;
        while(true) {
            choice = systemUI.getConfirmationChoice();
            switch(choice){
                case 1 -> {
                    p.setPatientID(systemUI.generatePatientID());
                    patientList.add(p); // patient registered
                    Helper.displaySuccessfulMessage();
                    return;
                }
                case 2 ->{
                    Helper.displayCancelledMessage();
                    return;
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }
    }
    
    // Patient Module - Record Maintenance
    public void patientRecordMaintenance(){
        int choice;
        Patient p;
        while(true){
            systemUI.displayPatientRecordMaintenanceTitle();
            choice = systemUI.getSearchingChoice();
            switch (choice){
                case 0 -> { return; }
                case 1 -> { // select search by patient id
                    while(true){
                        String searchID = systemUI.displaySearchPatientID().strip().toUpperCase();
                        if (searchID.length() == 1) {
                            if (isGoBack(searchID)) {
                                break;
                            }
                        } 
                        else {
                            p = patientList.find(new Patient(searchID));
                            if (p == null) {
                                Helper.displayIdNotFoundMessage();
                            } 
                            else {
                                int selection = systemUI.displayAfterSelectPatient(p);
                                switch(selection){
                                    case 1 -> updatePatientRecord(patientList.indexOf(p));
                                    case 2 -> deletePatientRecord(patientList.indexOf(p));
                                    default ->{}
                                }
                                break;
                            }
                        }   
                    }
                }
                case 2 -> { // select patient from patient list
                    boolean isAsc = true;
                    systemUI.displayPatientRecordMaintenanceList(getPatientOutputString(isAsc));
                    while(true) {
                        choice = systemUI.getPatientListChoice();
                        // must enter valid patient no. from provided patient list
                        if (choice > 0 && choice <= patientList.getNumberOfEntries()) {
                            int selection = systemUI.displayAfterSelectPatient(patientList.getEntry(choice - 1));
                            switch(selection){
                                case 1 -> updatePatientRecord(choice - 1);
                                case 2 -> deletePatientRecord(choice - 1);
                                default ->{}
                            }
                            break;
                        } 
                        else if (choice == 0) { // back to Patient Record Maintenance menu
                            break;
                        }
                        else if (choice == -1) { // print patient list in ascending order
                            if (!isAsc) { // only is isAsc == false will call function, reduce unnecessary operation.
                                systemUI.displayPatientRecordMaintenanceList(getPatientOutputString(true));
                                isAsc = true;
                            }
                        }
                        else if (choice == -2) { // print patient list in descending order
                            if (isAsc) { // only is isAsc == true will call function, reduce unnecessary operation.
                                systemUI.displayPatientRecordMaintenanceList(getPatientOutputString(false));
                                isAsc = false;
                            }
                        }
                        else {
                            Helper.displayInvalidChoiceMessage();
                        }
                    }
                    patientList = patientList.sortAsc(); // change back order sequence
                }
                default -> Helper.displayInvalidChoiceMessage();
            }       
        }
    }
    
    // Patient Module - Record Maintenance - Update Patient Record
    public void updatePatientRecord(int index){
        Patient p = systemUI.inputUpdatePatientRecord(patientList.getEntry(index));
        systemUI.previewUpdatePatientRecord(p);
        int choice;
        while(true){
            choice = systemUI.getConfirmationChoice();
            switch(choice){
                case 1 -> {
                    patientList.replace(index, p);
                    Helper.displaySuccessfulMessage();
                    return;
                }
                case 2 ->{
                    Helper.displayCancelledMessage();
                    return;
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }
    }
    
    // Patient Module - Record Maintenance - Delete Patient Record
    public void deletePatientRecord(int index){
        int choice;
        do{
            choice = systemUI.getDeletePatientRecordChoice();
            switch(choice){
                case 1 -> {
                    patientList.remove(index);
                    Helper.displaySuccessfulMessage();
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }while(choice != 1 && choice != 2);
    }
    
    // Patient Module - Record Maintenance Function
    public boolean isGoBack(String searchID){
        int choice;
        try{
            choice = Integer.parseInt(searchID);
            if (choice == 0) {
                return true;
            }
            Helper.displayIdNotFoundMessage();
        }
        catch(NumberFormatException e){
            Helper.displayIdNotFoundMessage();
        }
        return false;
    }
    
    // Patient Module - Queuing Management
    public void queuingManagement(){
        int choice;
        while(true){
            choice = systemUI.getQueuingManagementChoice();
            switch(choice){
                case 0 -> {return;}
                case 1 -> makeAppoinment();
                case 2 -> showAppointmentQueue();
                default -> Helper.displayInvalidChoiceMessage();
            }
        }
    }
    
    // Patient Module - Queuing Management - Make Appointment
    public void makeAppoinment(){
        int choice;
        Patient p;
        while(true){
            systemUI.displayQueuingManagementTitle();
            choice = systemUI.getSearchingChoice();
            
            switch (choice){
                case 0 -> { return; }
                case 1 -> { // search by patient id
                    while(true){
                        String searchID = systemUI.displaySearchPatientID().strip().toUpperCase();
                        if (searchID.length() == 1) {
                            if (isGoBack(searchID)) {
                                break;
                            }
                        } 
                        else {
                            p = patientList.find(new Patient(searchID));
                            if (p == null) {
                                Helper.displayIdNotFoundMessage();
                            } 
                            else {
                                Appointment appointment = systemUI.inputMakeAppointment(p);
                                confirmToAddAppointment(p, appointment);
                                break;
                            }
                        }   
                    }
                }
                case 2 -> { // select patient from patient list
                    boolean isAsc = true;
                    systemUI.displayQueuingManagementList(getPatientOutputString(isAsc));
                    while(true) {
                        choice = systemUI.getPatientListChoice();
                        // must enter valid patient no. from provided patient list
                        if (choice > 0 && choice <= patientList.getNumberOfEntries()) {
                            p = patientList.getEntry(choice - 1);
                            Appointment appointment = systemUI.inputMakeAppointment(p);
                            confirmToAddAppointment(p, appointment);
                            break;
                        } 
                        else if (choice == 0) {
                            break;
                        }
                        else if (choice == -1) {
                            if (!isAsc) {
                                systemUI.displayQueuingManagementList(getPatientOutputString(true));
                                isAsc = true;
                            }
                        }
                        else if (choice == -2) {
                            if (isAsc) {
                                systemUI.displayQueuingManagementList(getPatientOutputString(false));
                                isAsc = false;
                            }
                        }
                        else {
                            Helper.displayInvalidChoiceMessage();
                        }
                    }
                    patientList = patientList.sortAsc();
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }
    }
    
    // Patient Module - Queuing Management Function
    public void confirmToAddAppointment(Patient p, Appointment appointment){
        int choice;
        do{
            choice = systemUI.getConfirmationChoice();
            switch(choice){
                case 1 -> {
                    appointment.setAppointmentId(systemUI.generateAppointmentID());
                    if (appointment.getType() == AppointmentType.MEDICAL) { 
                        // if appoinment type is MEDICAL, then enqueue medicalAppointmentQueue
                        medicalAppointmentQueue.enqueue(appointment);
                    }
                    else if (appointment.getType() == AppointmentType.CONSULTATION) {
                        // if appoinment type is CONSULTATION, then enqueue consultationAppointmentQueue
                        consultationAppointmentQueue.enqueue(appointment);
                    }
                    p.addAppointmentCount(); // patient appointment count++
                    Helper.displaySuccessfulMessage();
                }
                case 2 ->{
                    Helper.displayCancelledMessage();
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 1 && choice != 2);
    }
    
    // Patient Module - Queuing Management - Show Appointment Queue
    public void showAppointmentQueue(){
        systemUI.displayAppointmentQueue(medicalAppointmentQueue.toString(15), consultationAppointmentQueue.toString(15));
    }
    
    // Patient Module - Report
    public void patientReport(){
        int choice;
        while(true){
            choice = systemUI.getPatientReportMenuChoice();
            switch(choice){
                case 0 -> {return;}
                case 1 -> patientRegistrationReport();
                case 2 -> patientAppointmentReport();
                default -> Helper.displayInvalidChoiceMessage();
            }
        }
    }
    
    // Patient Module - Report - Patient Registration Report
    public void patientRegistrationReport(){
        systemUI.displayPatientRegistrationReport(getPatientRegistrationReportOutputString());
    }
    
    // Patient Module - Report - Patient Registration Report
    public String getPatientRegistrationReportOutputString(){
        Patient p;
        int ttlPatient = patientList.getNumberOfEntries();
        
        // Gender distribution
        int maleGender = 0;
        int femaleGender = 0;
        int otherGender = 0;
        
        // Blood type distribution
        int bloodTypeA = 0;
        int bloodTypeB = 0;
        int bloodTypeAB = 0;
        int bloodTypeO = 0;
        int bloodTypeU = 0;
        
        // Age distribution
        LocalDate dob;
        int age = 0;
        int ageB20 = 0;
        int ageB30 = 0;
        int ageB40 = 0;
        int ageA40 = 0;
        
        // Height distribution
        double height = 0.0;
        int heightB150 = 0;
        int heightB160 = 0;
        int heightB170 = 0;
        int heightB180 = 0;
        int heightA180 = 0;
        
        // Weight distribution
        double weight = 0.0;
        int weightB50 = 0;
        int weightB60 = 0;
        int weightB70 = 0;
        int weightB80 = 0;
        int weightA80 = 0;
        
        // BMI distribution
        double bmi = 0.0;
        int bmiUnderWeight = 0;
        int bmiNormal = 0;
        int bmiOverWeight = 0;
        int bmiObese = 0;
        
        // Average weight, height, bmi, age
        double avgWeight = 0.0;
        double avgHeight = 0.0;
        double avgBmi = 0.0;
        double avgAge = 0.0;
        
        for (int i = 0; i < patientList.getNumberOfEntries(); i++) {
            p = patientList.getEntry(i);
            
            dob = LocalDate.parse(p.getDateOfBirth());
            // calculate difference between patient dob and current year to get age of patient
            age = Period.between(dob, today).getYears();
            // categorized age
            if (age < 20 ) {
                ageB20++;
            }
            else if (age < 30) {
                ageB30++;
            }
            else if (age < 40) {
                ageB40++;
            }
            else{
                ageA40++;
            }
            avgAge += age;

            // categorized height
            height = p.getHeight();
            if (height < 150 ) {
                heightB150++;
            }
            else if (height < 160) {
                heightB160++;
            }
            else if (height < 170) {
                heightB170++;
            }
            else if (height < 180) {
                heightB180++;
            }
            else{
                heightA180++;
            }
            avgHeight += p.getHeight();
                        
            // categorized weight
            weight = p.getWeight();
            if (weight < 50 ) {
                weightB50++;
            }
            else if (weight < 60) {
                weightB60++;
            }
            else if (weight < 70) {
                weightB70++;
            }
            else if (weight < 80) {
                weightB80++;
            }
            else{
                weightA80++;
            }
            avgWeight += weight;
            
            // categorized BMI
            bmi = p.getBMI();
            if (bmi < 18.5) {
                bmiUnderWeight++;
            }
            else if (bmi < 25) {
                bmiNormal++;
            }
            else if (bmi < 30) {
                bmiOverWeight++;
            }
            else{
                bmiObese++;
            }
            avgBmi += bmi;
            
            // categorized gender
            switch(p.getGender()){
                case Gender.MALE -> maleGender++;
                case Gender.FEMALE -> femaleGender++;
                case Gender.OTHER -> otherGender++;
                default -> otherGender++;
            }
            
            // categorized blood type
            switch(p.getBloodType()){
                case BloodType.A -> bloodTypeA++;
                case BloodType.B -> bloodTypeB++;
                case BloodType.AB -> bloodTypeAB++;
                case BloodType.O -> bloodTypeO++;
                case BloodType.UNKNOWN -> bloodTypeU++;
                default -> bloodTypeU++;
            }
        }
        
        // Convert to percentage
        double maleGenderPct = convertToPercent(maleGender, ttlPatient);
        double femaleGenderPct = convertToPercent(femaleGender, ttlPatient);
        double otherGenderPct = convertToPercent(otherGender, ttlPatient);
        
        double ageB20Pct = convertToPercent(ageB20, ttlPatient);
        double ageB30Pct = convertToPercent(ageB30, ttlPatient);
        double ageB40Pct = convertToPercent(ageB40, ttlPatient);
        double ageA40Pct = convertToPercent(ageA40, ttlPatient);
        
        double bloodTypeAPct = convertToPercent(bloodTypeA, ttlPatient);
        double bloodTypeBPct = convertToPercent(bloodTypeB, ttlPatient);
        double bloodTypeABPct = convertToPercent(bloodTypeAB, ttlPatient);
        double bloodTypeOPct = convertToPercent(bloodTypeO, ttlPatient);
        double bloodTypeUPct = convertToPercent(bloodTypeU, ttlPatient);
        
        double heightB150Pct = convertToPercent(heightB150, ttlPatient);
        double heightB160Pct = convertToPercent(heightB160, ttlPatient);
        double heightB170Pct = convertToPercent(heightB170, ttlPatient);
        double heightB180Pct = convertToPercent(heightB180, ttlPatient);
        double heightA180Pct = convertToPercent(heightA180, ttlPatient);
        
        double weightB50Pct = convertToPercent(weightB50, ttlPatient);
        double weightB60Pct = convertToPercent(weightB60, ttlPatient);
        double weightB70Pct = convertToPercent(weightB70, ttlPatient);
        double weightB80Pct = convertToPercent(weightB80, ttlPatient);
        double weightA80Pct = convertToPercent(weightA80, ttlPatient);
        
        double bmiUnderWeightPct = convertToPercent(bmiUnderWeight, ttlPatient);
        double bmiNormalPct = convertToPercent(bmiNormal, ttlPatient);
        double bmiOverWeightPct = convertToPercent(bmiOverWeight, ttlPatient);
        double bmiObesePct = convertToPercent(bmiObese, ttlPatient);
        
        // Calculate average of weight, height, age, and BMI
        avgWeight /= ttlPatient;
        avgHeight /= ttlPatient;
        avgAge /= ttlPatient;
        avgBmi /= ttlPatient;
        
        String outputString = "";
        
        sb.append(String.format("%-20s%s %d%n%n", "Total Patients", ":", ttlPatient));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%n", "Gender Distribution", "Male", ":", maleGender, maleGenderPct, "Female", ":", femaleGender,femaleGenderPct, "Other", ":", otherGender, otherGenderPct));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %.0f%n%n", "Age Distribution", "Below 20", ":", ageB20,ageB20Pct, "20 - 29", ":", ageB30,ageB30Pct, "30 - 39", ":", ageB40,ageB40Pct, "40 and Above", ":", ageA40, ageA40Pct, "Average Age", ":", avgAge));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%n", "Blood Type Distribution", "Blood Type A", ":", bloodTypeA,bloodTypeAPct, "Blood Type B", ":", bloodTypeB,bloodTypeBPct, "Blood Type AB", ":", bloodTypeAB,bloodTypeABPct, "Blood Type O", ":", bloodTypeO,bloodTypeOPct, "Unknown", ":", bloodTypeU, bloodTypeUPct));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %.2fcm%n%n", "Height Distribution", "Below 150cm", ":", heightB150, heightB150Pct, "150cm - 159cm", ":", heightB160,heightB160Pct, "160cm - 169cm", ":", heightB170,heightB170Pct, "170cm - 179cm", ":", heightB180,heightB180Pct, "180cm and Above", ":", heightA180,heightA180Pct, "Average Height", ":", avgHeight));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %.2fkg%n%n", "Weight Distribution", "Below 50kg", ":", weightB50,weightB50Pct, "50kg - 59kg", ":", weightB60,weightB60Pct, "60kg - 69kg", ":", weightB70,weightB70Pct, "70kg - 79kg", ":", weightB80,weightB80Pct, "80kg and Above", ":", weightA80,weightA80Pct, "Average Weight", ":", avgWeight));
        sb.append(String.format("%s%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %d(%.2f%%)%n%-20s%s %.2f%n", "BMI Distribution", "Underweight(< 18.5)", ":", bmiUnderWeight,bmiUnderWeightPct, "Normal(18.5 - 24.9)", ":", bmiNormal,bmiNormalPct, "Overweight(25 - 29)", ":", bmiOverWeight,bmiOverWeightPct, "Obese(>= 30)", ":", bmiObese,bmiObesePct, "Average BMI", ":", avgBmi));
        outputString += sb.toString();
        sb.setLength(0);
        return outputString;
    }
    
    // Patient Module - Report - Patient Appointment Report
    public void patientAppointmentReport(){
        systemUI.displayPatientAppointmentReport(getPatientAppointmentReportOutputString());
    }
    
    // Patient Module - Report - Patient Appointment Report
    public String getPatientAppointmentReportOutputString(){
        Appointment[] medicalAppointments = medicalAppointmentQueue.toArray(new Appointment[medicalAppointmentQueue.getSize()]);
        Appointment[] consultationAppointments = consultationAppointmentQueue.toArray(new Appointment[consultationAppointmentQueue.getSize()]);
        Appointment[] appointments = new Appointment[medicalAppointments.length + consultationAppointments.length];
        
        // copy medicalAppointments to appointments
        System.arraycopy(medicalAppointments, 0, appointments, 0, medicalAppointments.length);
        // copy consultationAppointments to appointments
        System.arraycopy(consultationAppointments, 0, appointments, medicalAppointments.length, consultationAppointments.length);
        
        // To store no duplicate date
        ListInterface<LocalDate> uniqueDate = new ArrayList<>();
        int[] freq = new int[appointments.length]; // count of appointments in each unique day
        int uniqueCount = 0;

        for (Appointment a : appointments) {
            int index = -1;

            for (int i = 0; i < uniqueCount; i++) {
                // check whether uniqueDate list have same date with appointment created date
                // if no match, index remain -1
                if (uniqueDate.getEntry(i).equals(a.getCreatedDate())) {
                    index = i;
                    break;
                }
            }
            
            // no match date, means is unique date, then add into unique date list
            if (index == -1) { 
                uniqueDate.add(a.getCreatedDate());
                freq[uniqueCount] = 1;
                uniqueCount++;
            } else { // have match date, then the count of appointment of unique date increase
                freq[index]++;
            }
        }

        for (int i = 0; i < uniqueCount - 1; i++) {
            for (int j = i + 1; j < uniqueCount; j++) {
                // if first date smaller than second date
                if (uniqueDate.getEntry(i).compareTo(uniqueDate.getEntry(j)) < 0) {
                    LocalDate tmpDate = uniqueDate.getEntry(i);
                    // swap recent date(j) and past date(i)
                    uniqueDate.replace(i, uniqueDate.getEntry(j));
                    uniqueDate.replace(j, tmpDate);
                    // also swap count of appointments
                    int tmpFreq = freq[i];
                    freq[i] = freq[j];
                    freq[j] = tmpFreq;
                }
            }
        }
        
        // int limit = Math.min(5, uniqueCount);
        String outputString = "";
        for (int i = 0; i < uniqueCount; i++) {
            sb.append(String.format("%-10s: %d%s%n", uniqueDate.getEntry(i), freq[i], " Appointments"));
        }
        
        int ttlMedicalAppointment = medicalAppointmentQueue.getSize();
        int ttlConsultationAppointment = consultationAppointmentQueue.getSize();
        int ttlAppointment = ttlMedicalAppointment + ttlConsultationAppointment;
        double medicalAppointmentPct = convertToPercent(ttlMedicalAppointment, ttlAppointment);
        double consultationAppointmentPct = convertToPercent(ttlConsultationAppointment, ttlAppointment);
        
        sb.append(String.format("%n%-25s: %d%n", "Total Appointments", ttlAppointment, medicalAppointmentPct));
        sb.append(String.format("%-25s: %d(%.2f%%)%n", "Medical Appointments", ttlMedicalAppointment, medicalAppointmentPct));
        sb.append(String.format("%-25s: %d(%.2f%%)%n", "Consultation Appointments", ttlConsultationAppointment, consultationAppointmentPct));
        
        outputString += sb.toString();
        sb.setLength(0);
        return outputString;
    }
    
    // Patient Module
    public String getPatientOutputString(boolean isAsc){
        Patient p;
        if (isAsc) {
            patientList = patientList.sortAsc();
        } else {
            patientList =  patientList.sortDesc();
        }
        
        for (int i = 0; i < patientList.getNumberOfEntries(); i++) {
            p = patientList.getEntry(i);
            sb.append(String.format("%-4s %-14s %-20s %-20s %-10s %-10s %-15s %-13s %-20s %-30s%n", 
     (i + 1) + ".", p.getPatientID(), p.getName(), p.getIcNo(), p.getGender(), p.getBloodType(), p.getDateOfBirth(), p.getPhoneNo(), p.getEmergencyContact(), p.getEmail()));
        }
        String outputStr = sb.toString();
        sb.setLength(0);
        return outputStr;
    }
    
    // Patient Module
    public double convertToPercent(int num, int ttl){
        return (double)(num * 100) / ttl;
    }
    
    // Medical Treatment Module
    public void runMedicalTreatmentModule(){
        int choice;
        do {
            choice = systemUI.getMedicalTreatmentMenuChoice();
            switch(choice){
                case 0 -> {}
                case 1 -> createDiagnosis();
                case 2 -> diagnosisDeletion();
                case 3 -> allPatientDiagnosis();
                case 4 -> medicalTreatmentReportMenu();
                default -> Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }
   
    // Medical Treatment Module
    public void createDiagnosis(){
        
        systemUI.diagosisRecord(getAppoinmentOutputString());
        int choice;
        while(true) {
            int selection = systemUI.getAppoinmentListChoice();        
            if (selection > 0 && selection <= medicalAppointmentCompletedList.getNumberOfEntries()) {
                
                MedicalAppointmentAccepted a = medicalAppointmentCompletedList.getEntry(selection - 1);
                
                PatientDiagnosis pd = systemUI.inputDiagnosisRecord(a);
                systemUI.printPatientDiagnosisDetails(pd);
                choice = systemUI.getConfirmationChoice();
                switch(choice){
                    case 1 -> {
                        pd.setDiagnosisID(systemUI.generateDiagnosisID());
                        diagnosisStack.push(pd);
                        medicalAppointmentCompletedList.remove(selection - 1);
                        Helper.displaySuccessfulMessage();
                        return;
                    }
                    case 2 ->{
                        Helper.displayCancelledMessage();
                        return;
                    }
                    default -> Helper.displayInvalidChoiceMessage();
                }
            } 
            else if (selection == 0) {
                return;
            }
            else {
                Helper.displayInvalidChoiceMessage();
            }
        }
        
    }
    
    // Medical Treatment Module
    public String getAppoinmentOutputString(){
        MedicalAppointmentAccepted a;
        for (int i = 0; i < medicalAppointmentCompletedList.getNumberOfEntries(); i++) {
            a = medicalAppointmentCompletedList.getEntry(i);
            sb.append(String.format("%-4s %-14s %-20s %-20s %-20s %-20s %-20s %-15s%n", 
     (i + 1) + ".", a.getAppointment().getAppointmentId(), a.getAppointment().getPatient().getName(), a.getDoctor().getName(), a.getAppointment().getAppointmentDate(), 
     a.getAppointment().getAppointmentTime(), a.getAppointment().getType(), a.getAppointment().getPurpose()));
        }
        String outputStr = sb.toString();
        sb.setLength(0);
        return outputStr;
    }
    
    // Medical Treatment Module
    public void diagnosisDeletion(){
        if (diagnosisStack.isEmpty()) {
            System.out.println("No diagnosis records to delete.");
            return;
        }
        
        // Show the diagnosis record that will be deleted
        PatientDiagnosis diagnosisToDelete = diagnosisStack.peek();
        System.out.println("\n=== Diagnosis Record to Delete ===");
        System.out.println("Diagnosis ID: " + diagnosisToDelete.getDiagnosisID());
        System.out.println("Patient Name: " + diagnosisToDelete.getAcceptedAppointment().getAppointment().getPatient().getName());
        System.out.println("Diagnosis Type: " + diagnosisToDelete.getType());
        System.out.println("Diagnosis Date: " + diagnosisToDelete.getAcceptedAppointment().getAppointment().getAppointmentDate());
        System.out.println("==================================\n");
        
        deleteDiagnosis(); 
    }
    
    // Medical Treatment Module
    public void deleteDiagnosis(){
        int choice;
        do{
            choice = systemUI.getDeleteDiagnosisRecordChoice();
            switch(choice){
                case 1 -> {
                    diagnosisStack.pop();
                    Helper.displaySuccessfulMessage();
                }
                case 2 -> {
                    Helper.displayCancelledMessage();
                }
                default -> Helper.displayInvalidChoiceMessage();
            }
        }while(choice != 1 && choice != 2);
    }
    
    // Medical Treatment Module
    public void medicalTreatmentReportMenu(){
       int choice;
        do {
            choice = systemUI.getMedicalTreatmentReportMenuChoice();
            switch(choice){
                case 0 -> {}
                case 1 -> diagnosisTypeReport();
                case 2 -> medicalHistoryReport();
                default -> Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }
     
    // Medical Treatment Module
    public void allPatientDiagnosis(){
        systemUI.displayAllPatientDiagnosis(getAllPatientDiagnosis());
    }
    
    // Medical Treatment Module
    public void medicalHistoryReport(){
         systemUI.displayMedicalHistoryReport(getMedicalHistoryReport());
    }
    
    // Medical Treatment Module
    public void diagnosisTypeReport(){
         systemUI.displayDiagnosisTypeReport(getDiagnosisTypeReport());
    }
    
    // Medical Treatment Module
    public String getAllPatientDiagnosis(){
        if (diagnosisStack.isEmpty()) {
            return "No diagnosis records found.";
        }

        StringBuilder localBuilder = new StringBuilder();
        PatientDiagnosis[] diagnosis = diagnosisStack.toArray(new PatientDiagnosis[diagnosisStack.getSize()]);

        localBuilder.append(String.format("%-20s: %d%n%n", "Total Diagnosis Records", diagnosis.length));
        localBuilder.append(String.format("%-4s %-15s %-20s %-15s %-20s %-15s %-15s %-20s%n", "No.", "Diagnosis ID", "Patient Name", "Diagnosis Type", "Diagnosis Date", "Blood Pressure", "Allergies", "Medication"));

        for (int i = 0; i < diagnosis.length; i++) {
            PatientDiagnosis pd = diagnosis[i];
            localBuilder.append(String.format("%-4s %-15s %-20s %-15s %-20s %-15s %-15s %-20s%n",
                (i + 1) + ".", pd.getDiagnosisID(), pd.getAcceptedAppointment().getAppointment().getPatient().getName(),
                pd.getType(), pd.getAcceptedAppointment().getAppointment().getAppointmentDate(), pd.getBloodPressure(),
                pd.getAllergies(), pd.getMedications()));
        }

        return localBuilder.toString();
    }
    
    // Medical Treatment Module
    public String getMedicalHistoryReport(){
        String outputString = "";
        
        if (diagnosisStack.isEmpty()) {
            outputString = "No medical history records found.";
            return outputString;
        }
        
        PatientDiagnosis[] diagnoses = diagnosisStack.toArray(new PatientDiagnosis[diagnosisStack.getSize()]);
        
        // Group by patient
        ListInterface<Patient> uniquePatients = new ArrayList<>();
        ListInterface<Integer> patientDiagnosisCounts = new ArrayList<>();
        
        for (PatientDiagnosis pd : diagnoses) {
            Patient patient = pd.getAcceptedAppointment().getAppointment().getPatient();
            int patientIndex = -1;
            
            // Check if patient already exists in uniquePatients
            for (int i = 0; i < uniquePatients.getNumberOfEntries(); i++) {
                if (uniquePatients.getEntry(i).getPatientID().equals(patient.getPatientID())) {
                    patientIndex = i;
                    break;
                }
            }
            
            if (patientIndex == -1) {
                // New patient
                uniquePatients.add(patient);
                patientDiagnosisCounts.add(1);
            } else {
                // Existing patient, increment count
                int currentCount = patientDiagnosisCounts.getEntry(patientIndex);
                patientDiagnosisCounts.replace(patientIndex, currentCount + 1);
            }
        }
        
        sb.append(String.format("%-20s: %d%n", "Total Patients with History", uniquePatients.getNumberOfEntries()));
        sb.append(String.format("%-20s: %d%n%n", "Total Diagnosis Records", diagnoses.length));
        sb.append(String.format("%-4s %-20s %-15s %-20s %-15s%n", "No.", "Patient Name", "Patient ID", "Diagnosis Count", "Last Visit"));
        
        for (int i = 0; i < uniquePatients.getNumberOfEntries(); i++) {
            Patient patient = uniquePatients.getEntry(i);
            int diagnosisCount = patientDiagnosisCounts.getEntry(i);
            
            // Find the most recent diagnosis for this patient
            LocalDate lastVisit = null;
            for (PatientDiagnosis pd : diagnoses) {
                if (pd.getAcceptedAppointment().getAppointment().getPatient().getPatientID().equals(patient.getPatientID())) {
                    LocalDate visitDate = pd.getAcceptedAppointment().getAppointment().getAppointmentDate();
                    if (lastVisit == null || visitDate.isAfter(lastVisit)) {
                        lastVisit = visitDate;
                    }
                }
            }
            
            sb.append(String.format("%-4s %-20s %-15s %-20s %-15s%n", 
                (i + 1) + ".", patient.getName(), patient.getPatientID(), 
                diagnosisCount, lastVisit != null ? lastVisit.toString() : "N/A"));
        }
        
        outputString = sb.toString();
        sb.setLength(0);
        return outputString;
    }
    
    // Medical Treatment Module
    public String getDiagnosisTypeReport(){
        String outputString = "";
        
        if (diagnosisStack.isEmpty()) {
            outputString = "No diagnosis records found.";
            return outputString;
        }
        
        PatientDiagnosis[] diagnoses = diagnosisStack.toArray(new PatientDiagnosis[diagnosisStack.getSize()]);
        
        // Count diagnosis types
        int infectiousCount = 0;
        int chronicCount = 0;
        int skinConditionCount = 0;
        
        for (PatientDiagnosis pd : diagnoses) {
            switch (pd.getType()) {
                case INFECTIOUS -> infectiousCount++;
                case CHRONIC -> chronicCount++;
                case SKINCONDITION -> skinConditionCount++;
            }
        }
        
        int totalDiagnoses = diagnoses.length;
        double infectiousPct = convertToPercent(infectiousCount, totalDiagnoses);
        double chronicPct = convertToPercent(chronicCount, totalDiagnoses);
        double skinConditionPct = convertToPercent(skinConditionCount, totalDiagnoses);
        
        sb.append(String.format("%-20s: %d%n%n", "Total Diagnosis Records", totalDiagnoses));
        sb.append(String.format("%-20s: %d(%.2f%%)%n", "Infectious Diseases", infectiousCount, infectiousPct));
        sb.append(String.format("%-20s: %d(%.2f%%)%n", "Chronic Conditions", chronicCount, chronicPct));
        sb.append(String.format("%-20s: %d(%.2f%%)%n", "Skin Conditions", skinConditionCount, skinConditionPct));
        
        outputString = sb.toString();
        sb.setLength(0);
        return outputString;
    }
    
    // Medical Treatment Module - End
    
    /*
    ================================================================
    */

    // Consultation Module
    private ManageConsultation manageConsultation;

    // Consultation Module
    private void runConsultationModule() {  
        ManageConsultationUI consultationUI = new ManageConsultationUI(manageConsultation);
        consultationUI.start();
    }
    
    // Consultation Module
    public Appointment getMedicalAppointmentFront(){
        Appointment a = medicalAppointmentQueue.getFront();
        return a;
    }
    
    // Consultation Module
    public void acceptAppointment() {//CTRL
        Doctor d = selectDoctor(getDoctorOutputString());
        systemUI.displayAcceptAppointment();
        Appointment a = returnFrontAppointmentQueue();
        System.out.println(a);

        System.out.println("Do you want to accept this appointment(0 - back, 1 - accept, 2 - reject)?");
        int choice = systemUI.getChoice();
        switch (choice) {
            case 0 -> {
                return;
            }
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
     
    // Consultation Module
    public void updateAcceptedAppointment(){
         
         for (int i = 0; i < medicalAppointmentAcceptedList.getNumberOfEntries(); i++) {
             sb.append(String.format("%d. Appointment ID: %s Doctor Name: %s%n",
                    i + 1,
                    medicalAppointmentAcceptedList.getEntry(i).getAppointment().getAppointmentId(),
                    medicalAppointmentAcceptedList.getEntry(i).getDoctor().getName()));
         }
         
        String outputStr = sb.toString();
        sb.setLength(0);
        int selection = systemUI.displayUpdateAcceptedAppointment(outputStr);
         if (selection == 0 || selection - 1 >= medicalAppointmentAcceptedList.getNumberOfEntries()) {
             return;
         }
        System.out.println("Appointment completed(1 - yes, 2 - no)?");
        int choice = systemUI.getChoice();
        switch (choice) {
            case 1 -> {
                medicalAppointmentCompletedList.add(medicalAppointmentAcceptedList.remove(selection - 1));
            }
            case 2 -> {
                return;
            }
            default ->
                Helper.displayInvalidChoiceMessage();
        }
     }
     
    // Consultation Module
    public Appointment returnFrontAppointmentQueue() {//Ctrl
        return medicalAppointmentQueue.getFront();
    }
     
    // Consultation Module - End
    
    // Doctor Module
    public String schedulesTimeOutputString() {
        sb.setLength(0);
        sb.append("\nCurrent Duty Schedules:\n");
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
    
    // Doctor Module
    public void addDutySchedule() { //ctrl

        String scheduleOutput = schedulesTimeOutputString();
        int choice = systemUI.displayTodayDateAndTimeUI(scheduleOutput);
        switch (choice) {
            case 1 -> {
                String outputString = getDoctorOutputString();
                Doctor doctor = selectDoctor(outputString);
                LocalTime time = systemUI.selectTime();

                schedules.add(new DutySchedule(time, doctor));
            }
            case 0 -> {
                return;
            }
            default ->
                Helper.displayInvalidChoiceMessage();
        }

    }
     
    // Doctor Module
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
      
    // Doctor Module
    public Doctor selectDoctor(String outputString){
        int doctorSelect = systemUI.getSelectDoctor(outputString);
        try {
            if (doctorSelect > 0 || doctorSelect < doctorList.getNumberOfEntries()) {
                Doctor doctor = doctorList.getData(doctorSelect);
                return doctor;
            }
        } catch (Exception e) {
        }
        return null;
        
    }
    
    // Doctor Module
    public void runDoctorModule() { //Control
        int choice;
        do {
            choice = systemUI.getDoctorMenuChoice();

            switch (choice) {

                case 0 -> {
                    return;
                }
                case 1 ->
                    doctorRegistration();
                case 2 ->
                    doctorRecordMaintenance();
                case 3 ->
                    addDutySchedule();
                case 4 ->
                    checkDoctorAvailable();
                case 5 ->acceptAppointment();
                case 6 ->updateAcceptedAppointment();
                case 7 ->
                    reportDutyDoctor();
                case 8->
                    doctorSummaryReport();
                default ->
                    Helper.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }
    
    // Doctor Module
    public void doctorRegistration() { //Control
        Doctor d = systemUI.inputDoctorDetails();

        systemUI.previewDoctorRegistration(d);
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
    
    // Doctor Module
    public void doctorRecordMaintenance() { //control
        int choice;
        while (true) {
            systemUI.displayDoctorRecordMaintenanceList(getDoctorOutputString());
            choice = systemUI.getDoctorRecordMaintenanceListChoice();
            if (choice == 0) {
                runDoctorModule();
            }
            if (choice > 0 && choice <= doctorList.getNumberOfEntries()) {
                int selection = systemUI.displayDoctorRecordMaintenanceMenu(doctorList.getData(choice - 1));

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
    
    // Doctor Module
    private void deleteDoctorRecord(int i) { //Control
        int choice;
        do {
            choice = systemUI.getDeleteDoctorRecordChoice();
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
    
    // Doctor Module
    private void updateDoctorRecord(int i) { //Control
        Doctor d = systemUI.inputUpdateDoctorRecord(doctorList.getData(i));
        systemUI.previewUpdateDoctorRecord(d);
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
    
    // Doctor Module
    public void checkDoctorAvailable() { //Ctrl
        String doctorName = systemUI.displayDoctorAvailable();
        String doctorListName;
        for (int i = 0; i < schedules.getNumberOfEntries(); i++) {
            doctorListName = schedules.getEntry(i).getDoctor().getName();
            if (doctorListName.equals(doctorName)) {
                System.out.println("\n" + (i + 1) + ". " + schedules.getEntry(i).getTimeDuty());

            } else {
                System.out.println("Duty for the doctor not found.");
                return;
            }
        }
    }
    
    // Doctor Module
    private String reportDoctor() {
    int[] freq = new int[doctorList.getNumberOfEntries()];

    // Count how many times each doctor appears in schedules
    for (int i = 0; i < schedules.getNumberOfEntries(); i++) {
        DutySchedule s = schedules.getEntry(i);
        for (int j = 0; j < doctorList.getNumberOfEntries(); j++) {
            Doctor d = doctorList.getData(j);
            if (d.getName().equals(s.getDoctor().getName())) {
                freq[j]++;
            }
        }
    }

    sb.setLength(0); 
    sb.append("Doctor Duty Frequency Report\n");
    sb.append("=====================================\n");

    for (int j = 0; j < doctorList.getNumberOfEntries(); j++) {
        Doctor d = doctorList.getData(j);
        sb.append(String.format("%-20s : %d duties%n", d.getName(), freq[j]));
    }
    
    String output = sb.toString();
    sb.setLength(0);
    return output;
}

    // Doctor Module
    public void reportDutyDoctor(){
        String reportString = reportDoctor();
        systemUI.displayDoctorReport(reportString);
    }
    
    // Doctor Module
    private String reportDoctorSummary() {
        int totalDoctors = doctorList.getNumberOfEntries();
        int totalDuties = schedules.getNumberOfEntries();

        StringBuilder sb = new StringBuilder();
        sb.append("Duty Summary Statistics\n");
        sb.append("=====================================\n");
        sb.append("Total Doctors         : ").append(totalDoctors).append("\n");
        sb.append("Total Duties Assigned : ").append(totalDuties).append("\n");

        return sb.toString();
    }

    // Doctor Module
    public void doctorSummaryReport() {
        String reportOutput = reportDoctorSummary();
        System.out.println(reportOutput);
    }
    
    // Doctor Module - End
    
    public static void main(String[] args){
        ClinicManagementSystem system = new ClinicManagementSystem();
        system.runSystem();
    }
}
