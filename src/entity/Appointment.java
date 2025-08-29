/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author ng jun yong
 */
public class Appointment implements Comparable<Appointment>{

    @Override
    public int compareTo(Appointment o) {
        return this.appointmentId.compareTo(o.appointmentId);
    }
    
    public enum AppointmentType{
        MEDICAL,
        CONSULTATION
    }
    
    public enum AppointmentStatus{
        PENDING,
        COMPLETED
    }
    
    private String appointmentId;
    private Patient patient;
    // private Doctor doctor;
    private LocalDate appointmentDate;
    private LocalDate createdDate;
    private LocalTime appointmentTime;
    private AppointmentType type;
    private AppointmentStatus status;
    private String purpose;

    public Appointment(){
        
    }
    
    public Appointment(String appointmentId, Patient patient, LocalDate appointmentDate, LocalTime appointmentTime, AppointmentType type, String purpose, LocalDate createdDate, AppointmentStatus status) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        // this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.type = type;
        this.status = status;
        this.purpose = purpose;
        this.createdDate = createdDate;
    }
    
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

//    public Doctor getDoctor() {
//        return doctor;
//    }
//
//    public void setDoctor(Doctor doctor) {
//        this.doctor = doctor;
//    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public AppointmentType getType() {
        return type;
    }

    public void setType(AppointmentType type) {
        this.type = type;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
       return String.format("%-14s %-20s %-20s %-20s %-20s %-30s%n", appointmentId, patient.getName(), appointmentDate, appointmentTime, type, purpose); 
    }
    
}
