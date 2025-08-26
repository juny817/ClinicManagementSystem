/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.ArrayList;
import adt.ListInterface;
import adt.SortedListInterface;

/**
 *
 * @author yys87
 */
public class Doctor extends User implements Comparable<Doctor>{

    @Override
    public int compareTo(Doctor doctor) {
        return this.getName().compareTo(doctor.getName());
    }
    
    public enum Specialization{
        Pediatrician,
        Obstetrician,
        Cardiologist,
        Gastroenterologist
    }
    
    public enum Qualification{
        MBBS,
        MD,
        PhD
    }
    
    private Qualification qualification;
    private Specialization specialization;
    public ListInterface appointmentList=new ArrayList<>();

    public Doctor(String name, String icNo, User.Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, User.Role role, User.Status status, Qualification qualification,Specialization specialization) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
        this.qualification = qualification;
        this.specialization = specialization;
    }

     public void addAppointment(Appointment a){
        appointmentList.add((Comparable) a);
    }
     
     public Qualification getQualification() {
        return qualification;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setQualification(Qualification qualification) {
        this.qualification = qualification;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }
    
     public void changeStatus(SortedListInterface<Doctor> doctorList,int i, Appointment.AppointmentStatus s){
        Appointment a = (Appointment) doctorList.getData(i).appointmentList.getEntry(i);
        a.setStatus(s);
    }
    
    @Override
    public String toString(){
        return  super.toString() + "\nSpecialize on: " +specialization + "\nQualification: " + qualification;
    }
    
   
}
