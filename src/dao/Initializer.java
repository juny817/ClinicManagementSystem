/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.ArrayList;
import adt.CircularLinkedQueue;
import adt.ListInterface;
import adt.QueueInterface;
import entity.Appointment;
import entity.Appointment.AppointmentType;
import entity.Patient;
import entity.Patient.BloodType;
import entity.User.Gender;
import entity.User.Role;
import entity.User.Status;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author ng jun yong
 */
public class Initializer {
    public static ListInterface<Patient> initializePatients(){
        ListInterface<Patient> pList = new ArrayList<>();
        pList.add(new Patient("P20250815-0001", BloodType.A, 170, 70, "Alexandra", "000101-10-1111", Gender.MALE,   "012-3456789", "alex123@gmail.com",    "2000-12-31", "011-1111111", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0002", BloodType.B, 165, 55, "Benjamin",  "990202-11-2222", Gender.MALE,   "012-3456790", "benjamin99@gmail.com", "1999-02-02", "011-2222222", Role.PATIENT, Status.ACTIVE, 2));
        pList.add(new Patient("P20250815-0003", BloodType.AB,180, 80, "Charlotte", "980303-12-3333", Gender.FEMALE, "012-3456791", "charlotte98@gmail.com","1998-03-03", "011-3333333", Role.PATIENT, Status.ACTIVE, 4));
        pList.add(new Patient("P20250815-0004", BloodType.O, 175, 68, "Daniel",    "970404-13-4444", Gender.MALE,   "012-3456792", "daniel97@gmail.com",   "1997-04-04", "011-4444444", Role.PATIENT, Status.ACTIVE, 3));
        pList.add(new Patient("P20250815-0005", BloodType.A, 160, 50, "Emma",      "960505-14-5555", Gender.FEMALE, "012-3456793", "emma96@gmail.com",     "1996-05-05", "011-5555555", Role.PATIENT, Status.ACTIVE, 5));
        pList.add(new Patient("P20250815-0006", BloodType.B, 172, 72, "Frederick", "950606-15-6666", Gender.MALE,   "012-3456794", "fred95@gmail.com",     "1995-06-06", "011-6666666", Role.PATIENT, Status.ACTIVE, 6));
        pList.add(new Patient("P20250815-0007", BloodType.AB,168, 60, "Grace",     "940707-16-7777", Gender.FEMALE, "012-3456795", "grace94@gmail.com",    "1994-07-07", "011-7777777", Role.PATIENT, Status.ACTIVE, 7));
        pList.add(new Patient("P20250815-0008", BloodType.O, 182, 85, "Henry",     "930808-17-8888", Gender.MALE,   "012-3456796", "henry93@gmail.com",    "1993-08-08", "011-8888888", Role.PATIENT, Status.ACTIVE, 8));
        pList.add(new Patient("P20250815-0009", BloodType.A, 158, 48, "Isabella",  "920909-18-9999", Gender.FEMALE, "012-3456797", "isabella92@gmail.com", "1992-09-09", "011-9999999", Role.PATIENT, Status.ACTIVE, 9));
        pList.add(new Patient("P20250815-0010", BloodType.B, 177, 75, "James",     "910101-19-0000", Gender.MALE,   "012-3456798", "james91@gmail.com",    "1991-01-01", "011-0000000", Role.PATIENT, Status.ACTIVE, 10));
        return pList;
    }
    
    public static QueueInterface<Appointment> initializeAppointments(ListInterface<Patient> patients) {
        QueueInterface<Appointment> appointmentQueue = new CircularLinkedQueue<>();

        appointmentQueue.enqueue(new Appointment("A20250815-0001", patients.getEntry(0), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("09:00"),
                AppointmentType.BOOKING, "Fever", LocalDate.parse("2025-08-25")));

        appointmentQueue.enqueue(new Appointment("A20250815-0002", patients.getEntry(1), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("09:30"),
                AppointmentType.WALK_IN, "Headache", LocalDate.parse("2025-08-24")));

        appointmentQueue.enqueue(new Appointment("A20250815-0003", patients.getEntry(2), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("10:00"),
                AppointmentType.BOOKING, "Back Pain", LocalDate.parse("2025-08-23")));

        appointmentQueue.enqueue(new Appointment("A20250815-0004", patients.getEntry(3), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("10:30"),
                AppointmentType.WALK_IN, "Cough", LocalDate.parse("2025-08-25")));

        appointmentQueue.enqueue(new Appointment("A20250815-0005", patients.getEntry(4), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("11:00"),
                AppointmentType.BOOKING, "Checkup", LocalDate.parse("2025-08-24")));

        appointmentQueue.enqueue(new Appointment("A20250815-0006", patients.getEntry(5), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("11:30"),
                AppointmentType.WALK_IN,"Flu", LocalDate.parse("2025-08-23")));

        appointmentQueue.enqueue(new Appointment("A20250815-0007", patients.getEntry(6), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("12:00"),
                AppointmentType.BOOKING, "Diabetes Follow-up", LocalDate.parse("2025-08-25")));

        appointmentQueue.enqueue(new Appointment("A20250815-0008", patients.getEntry(7), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("12:30"),
                AppointmentType.WALK_IN, "Injury", LocalDate.parse("2025-08-24")));

        appointmentQueue.enqueue(new Appointment("A20250815-0009", patients.getEntry(8), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("14:00"),
                AppointmentType.BOOKING,  "Allergy", LocalDate.parse("2025-08-23")));

        appointmentQueue.enqueue(new Appointment("A20250815-0010", patients.getEntry(9), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("14:30"),
                AppointmentType.WALK_IN, "Blood Test", LocalDate.parse("2025-08-25")));

        return appointmentQueue;
    }

}
