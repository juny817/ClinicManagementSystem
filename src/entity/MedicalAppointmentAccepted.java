/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author yys87
 */
public class MedicalAppointmentAccepted implements Comparable<MedicalAppointmentAccepted>{
    Doctor doctor;
    Appointment appointment;

    public MedicalAppointmentAccepted(Doctor doctor, Appointment appointment) {
        this.doctor = doctor;
        this.appointment = appointment;
    }
    
    public MedicalAppointmentAccepted() {
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    @Override
    public int compareTo(MedicalAppointmentAccepted o) {
        return this.doctor.getName().compareTo(o.doctor.getName());
    }
    
}
