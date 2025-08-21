/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ng jun yong
 */
public class Patient extends User{
    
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
    private int appointmentFrequency = 0;

    public Patient(String patientID, BloodType bloodType, double height, double weight, String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status, int appointmentFrequency) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
        this.patientID = patientID;
        this.bloodType = bloodType;
        this.height = height;
        this.weight = weight;
        this.appointmentFrequency = appointmentFrequency;
    }
    
    public Patient(String patientID, BloodType bloodType, double height, double weight, String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
        this.patientID = patientID;
        this.bloodType = bloodType;
        this.height = height;
        this.weight = weight;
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
    
    public double getBMI(){
        double heightInMeter = this.height / 100.0;
        return this.weight / (heightInMeter * heightInMeter);
    }
    
    public void addAppointmentFreq(){
        appointmentFrequency++;
    }

    public int getAppointmentFrequency() {
        return appointmentFrequency;
    }

    public void setAppointmentFrequency(int appointmentFrequency) {
        this.appointmentFrequency = appointmentFrequency;
    }

}
