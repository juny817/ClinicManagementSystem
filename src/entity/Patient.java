/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ng jun yong
 */
public class Patient extends User implements Comparable<Patient>{
    
    public enum BloodType{
        A,
        B,
        AB,
        O,
        UNKNOWN
    }
    
    private String patientID;
    private BloodType bloodType;          
    private double height;              
    private double weight;      
    private int appointmentCount = 0;
    
    // COnstructor for pass into ArrayList adt find or contains function
    public Patient(String patientID){
        this(patientID, BloodType.UNKNOWN, 0.0, 0.0, "", "", Gender.OTHER, "", "", "", "", Role.PATIENT, Status.ACTIVE, 0);
    }
    
    public Patient(String patientID, BloodType bloodType, double height, double weight, String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
        this.patientID = patientID;
        this.bloodType = bloodType;
        this.height = height;
        this.weight = weight;
    }
    
    public Patient(String patientID, BloodType bloodType, double height, double weight, String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status, int appointmentCount) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
        this.patientID = patientID;
        this.bloodType = bloodType;
        this.height = height;
        this.weight = weight;
        this.appointmentCount = appointmentCount;
    }
    
    public Patient(Patient other) {
    super(
            other.getName(), 
            other.getIcNo(),
            other.getGender(), 
            other.getPhoneNo(),
            other.getEmail(),
            other.getDateOfBirth(),
            other.getEmergencyContact(),
            other.getRole(),
            other.getStatus()
    );
        this.patientID = other.patientID;
        this.height = other.height;
        this.weight = other.weight;
        this.appointmentCount = other.appointmentCount;
        this.bloodType = other.bloodType;
    }
    
    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public BloodType getBloodType() {
        return bloodType;
    }

    public void setBloodType(BloodType bloodType) {
        this.bloodType = bloodType;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientID + 
                "\n" +
                super.toString() +
                "\nBlood type: " + bloodType + 
                "\nHeight: " + height + 
                "\nWeight: " + weight;
    }
    
    @Override
    public int compareTo(Patient o) {
        return this.patientID.compareTo(o.patientID);
    }
    
    public double getBMI(){
        double heightInMeter = this.height / 100.0;
        return this.weight / (heightInMeter * heightInMeter);
    }
    
    public void addAppointmentCount(){
        appointmentCount++;
    }

    public int getAppointmentFrequency() {
        return appointmentCount;
    }
}
