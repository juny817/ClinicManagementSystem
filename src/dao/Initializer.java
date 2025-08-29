/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.ArrayList;
import adt.ArrayStack;
import adt.CircularLinkedQueue;
import adt.ListInterface;
import adt.QueueInterface;
import adt.SortedLinkedList;
import adt.SortedListInterface;
import adt.StackInterface;
import entity.Appointment;
import entity.Appointment.AppointmentStatus;
import entity.Appointment.AppointmentType;
import entity.Doctor;
import entity.Patient;
import entity.Patient.BloodType;
import entity.MedicalAppointmentAccepted;
import entity.PatientDiagnosis;
import entity.PatientDiagnosis.DiagnosisType;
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
        pList.add(new Patient("P20250815-0002", BloodType.B, 165, 55, "Benjamin",  "990202-11-2222", Gender.MALE,   "012-3456790", "benjamin99@gmail.com", "1999-02-02", "011-2222222", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0003", BloodType.AB,180, 80, "Charlotte", "980303-12-3333", Gender.FEMALE, "012-3456791", "charlotte98@gmail.com","1998-03-03", "011-3333333", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0004", BloodType.O, 175, 68, "Daniel",    "970404-13-4444", Gender.MALE,   "012-3456792", "daniel97@gmail.com",   "1997-04-04", "011-4444444", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0005", BloodType.A, 160, 50, "Emma",      "960505-14-5555", Gender.FEMALE, "012-3456793", "emma96@gmail.com",     "1996-05-05", "011-5555555", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0006", BloodType.B, 172, 72, "Frederick", "950606-15-6666", Gender.MALE,   "012-3456794", "fred95@gmail.com",     "1995-06-06", "011-6666666", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0007", BloodType.AB,168, 60, "Grace",     "940707-16-7777", Gender.FEMALE, "012-3456795", "grace94@gmail.com",    "1994-07-07", "011-7777777", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0008", BloodType.O, 182, 85, "Henry",     "930808-17-8888", Gender.MALE,   "012-3456796", "henry93@gmail.com",    "1993-08-08", "011-8888888", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0009", BloodType.A, 158, 48, "Isabella",  "920909-18-9999", Gender.FEMALE, "012-3456797", "isabella92@gmail.com", "1992-09-09", "011-9999999", Role.PATIENT, Status.ACTIVE, 1));
        pList.add(new Patient("P20250815-0010", BloodType.B, 177, 75, "James",     "910101-19-0000", Gender.MALE,   "012-3456798", "james91@gmail.com",    "1991-01-01", "011-0000000", Role.PATIENT, Status.ACTIVE, 1));
        return pList;
    }
    
    public static QueueInterface<Appointment> initializeMedicalAppointments(ListInterface<Patient> patients) {
        QueueInterface<Appointment> appointmentQueue = new CircularLinkedQueue<>();

        appointmentQueue.enqueue(new Appointment("A20250815-0001", patients.getEntry(0), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("09:00"),
                AppointmentType.MEDICAL, "Fever", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));
        
        appointmentQueue.enqueue(new Appointment("A20250815-0002", patients.getEntry(1), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("09:30"),
                AppointmentType.MEDICAL, "Headache", LocalDate.parse("2025-08-24"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0003", patients.getEntry(2), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("10:00"),
                AppointmentType.MEDICAL, "Back Pain", LocalDate.parse("2025-08-23"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0004", patients.getEntry(3), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("10:30"),
                AppointmentType.MEDICAL, "Cough", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0005", patients.getEntry(4), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("11:00"),
                AppointmentType.MEDICAL, "Checkup", LocalDate.parse("2025-08-24"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0006", patients.getEntry(4), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("11:30"),
                AppointmentType.MEDICAL,"Blood Test", LocalDate.parse("2025-08-23"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0007", patients.getEntry(5), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("12:00"),
                AppointmentType.MEDICAL, "Flu", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0008", patients.getEntry(6), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("12:30"),
                AppointmentType.MEDICAL, "Injury", LocalDate.parse("2025-08-24"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0009", patients.getEntry(7), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("14:00"),
                AppointmentType.MEDICAL,  "Allergy", LocalDate.parse("2025-08-23"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0010", patients.getEntry(8), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("14:30"),
                AppointmentType.MEDICAL, "Diabetes Follow-up", LocalDate.parse("2025-08-26"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0011", patients.getEntry(9), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("15:00"),
                AppointmentType.MEDICAL, "Body Check", LocalDate.parse("2025-08-26"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250815-0012", patients.getEntry(9), 
                LocalDate.parse("2025-08-25"), LocalTime.parse("15:30"),
                AppointmentType.MEDICAL, "X-ray Scan", LocalDate.parse("2025-08-27"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0001", patients.getEntry(0), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("09:00"),
                AppointmentType.MEDICAL, "Flu", LocalDate.parse("2025-08-28"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0002", patients.getEntry(1), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("09:30"),
                AppointmentType.MEDICAL, "Stomach Pain", LocalDate.parse("2025-08-29"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0003", patients.getEntry(2), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("10:00"),
                AppointmentType.MEDICAL, "Muscle Strain Follow-up", LocalDate.parse("2025-08-29"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0004", patients.getEntry(3), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("10:30"),
                AppointmentType.MEDICAL, "Skin Red Stain", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0005", patients.getEntry(4), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("11:00"),
                AppointmentType.MEDICAL, "Checkup result", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0006", patients.getEntry(5), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("11:30"),
                AppointmentType.MEDICAL, "Nouse Pain", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0007", patients.getEntry(6), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("12:00"),
                AppointmentType.MEDICAL, "Hand injuried", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250816-0007", patients.getEntry(7), 
                LocalDate.parse("2025-08-26"), LocalTime.parse("12:30"),
                AppointmentType.MEDICAL, "Leg Injury", LocalDate.parse("2025-08-25"), AppointmentStatus.PENDING));

        return appointmentQueue;
    }
    
    public static QueueInterface<Appointment> initializeConsultationAppointments(ListInterface<Patient> patients) {
        QueueInterface<Appointment> appointmentQueue = new CircularLinkedQueue<>();

        appointmentQueue.enqueue(new Appointment("A20250907-0001", patients.getEntry(0), 
        LocalDate.parse("2025-09-07"), LocalTime.parse("13:30"),
        AppointmentType.CONSULTATION, "General Health Consultation", LocalDate.parse("2025-09-05"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250902-0002", patients.getEntry(1), 
                LocalDate.parse("2025-09-02"), LocalTime.parse("16:00"),
                AppointmentType.CONSULTATION, "Medication Review", LocalDate.parse("2025-08-30"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250901-0003", patients.getEntry(2), 
                LocalDate.parse("2025-09-01"), LocalTime.parse("15:00"),
                AppointmentType.CONSULTATION, "Chronic Back Pain Follow-up", LocalDate.parse("2025-08-31"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250904-0004", patients.getEntry(3), 
                LocalDate.parse("2025-09-04"), LocalTime.parse("11:30"),
                AppointmentType.CONSULTATION, "Post-Treatment Consultation", LocalDate.parse("2025-09-02"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250907-0005", patients.getEntry(4), 
                LocalDate.parse("2025-09-07"), LocalTime.parse("15:00"),
                AppointmentType.CONSULTATION, "Routine Check-up", LocalDate.parse("2025-09-05"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250907-0006", patients.getEntry(5), 
                LocalDate.parse("2025-09-07"), LocalTime.parse("13:00"),
                AppointmentType.CONSULTATION, "Nutrition & Diet Advice", LocalDate.parse("2025-09-06"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250905-0007", patients.getEntry(6), 
                LocalDate.parse("2025-09-05"), LocalTime.parse("09:00"),
                AppointmentType.CONSULTATION, "Diabetes Management", LocalDate.parse("2025-09-03"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250901-0008", patients.getEntry(7), 
                LocalDate.parse("2025-09-01"), LocalTime.parse("16:30"),
                AppointmentType.CONSULTATION, "Recovery Progress Review", LocalDate.parse("2025-08-29"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250901-0009", patients.getEntry(8), 
                LocalDate.parse("2025-09-01"), LocalTime.parse("12:00"),
                AppointmentType.CONSULTATION, "Allergy Consultation", LocalDate.parse("2025-08-31"), AppointmentStatus.PENDING));

        appointmentQueue.enqueue(new Appointment("A20250902-0010", patients.getEntry(9), 
                LocalDate.parse("2025-09-02"), LocalTime.parse("09:30"),
                AppointmentType.CONSULTATION, "Lab Results Discussion", LocalDate.parse("2025-08-31"), AppointmentStatus.PENDING));

        return appointmentQueue;
    }
    
    public static SortedListInterface<Doctor> initializeDoctor(){
        SortedListInterface<Doctor> doctorList = new SortedLinkedList<>();
    
        doctorList.add(new Doctor("Yap YS","050218011010",Gender.MALE,"011-16705535","yys87482@trash.com","2005-02-18","012-6186195",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MBBS,Doctor.Specialization.Gastroenterologist));

        doctorList.add(new Doctor("Lim Wei Ming","900101087654",Gender.MALE,"013-7823456","limwm@gmail.com","1990-01-01","017-8887654",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MD,Doctor.Specialization.Cardiologist));

        doctorList.add(new Doctor("Tan Siew Ling","880505014789",Gender.FEMALE,"012-4456789","tanling@yahoo.com","1988-05-05","016-2345678",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MBBS,Doctor.Specialization.Pediatrician));

        doctorList.add(new Doctor("Raj Kumar","820312065432",Gender.MALE,"014-9988776","rajkumar@hotmail.com","1982-03-12","019-9988776",Role.DOCTOR,Status.INACTIVE,Doctor.Qualification.PhD,Doctor.Specialization.Obstetrician));

        doctorList.add(new Doctor("Chong Mei Yee","950721089012",Gender.FEMALE,"010-2345678","chongmy@gmail.com","1995-07-21","011-5678901",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MD,Doctor.Specialization.Gastroenterologist));

        doctorList.add(new Doctor("Ali Hassan","870830067890",Gender.MALE,"018-7654321","alihassan@outlook.com","1987-08-30","017-6543210",Role.DOCTOR,Status.SUSPEND,Doctor.Qualification.MBBS,Doctor.Specialization.Pediatrician));

        doctorList.add(new Doctor("Siti Nurhaliza","920214056789",Gender.FEMALE,"019-1234567","siti_nur@gmail.com","1992-02-14","016-8765432",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.PhD,Doctor.Specialization.Cardiologist));

        doctorList.add(new Doctor("John Smith","810909014321",Gender.MALE,"017-1122334","johnsmith@mail.com","1981-09-09","018-3344556",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MD,Doctor.Specialization.Obstetrician));

        doctorList.add(new Doctor("Ng Pei Wen","970606089765",Gender.FEMALE,"013-5556677","ngpeiwen@yahoo.com","1997-06-06","014-9988775",Role.DOCTOR,Status.INACTIVE,Doctor.Qualification.MBBS,Doctor.Specialization.Gastroenterologist));

        doctorList.add(new Doctor("Michael Tan","930411077654",Gender.OTHER,"011-2223344","michaeltan@gmail.com","1993-04-11","012-5566778",Role.DOCTOR,Status.ACTIVE,Doctor.Qualification.MD,Doctor.Specialization.Pediatrician));
        
        return doctorList;
    }
    
    public static ListInterface<MedicalAppointmentAccepted> initiallizeAcceptedMedicalAppointment(SortedListInterface<Doctor> doctor, QueueInterface<Appointment> medicalAppointmentQueue){
        ListInterface<MedicalAppointmentAccepted> medicalAppointmentAcceptedList = new ArrayList<>();
        
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(0), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(1), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(2), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(3), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(4), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(4), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(5), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(6), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(7), medicalAppointmentQueue.dequeue()));
        medicalAppointmentAcceptedList.add(new MedicalAppointmentAccepted(doctor.getData(8), medicalAppointmentQueue.dequeue()));
        
        return medicalAppointmentAcceptedList;
    }
    
    public static StackInterface<PatientDiagnosis> initializeDiagnosis(ListInterface<MedicalAppointmentAccepted> medicalAppointmentAcceptedList){
        StackInterface<PatientDiagnosis> diagnosisStack = new ArrayStack<>();
        
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0001",medicalAppointmentAcceptedList.getEntry(0),"Fever, Flu, Cough", "Normal", "None", "Influeza", DiagnosisType.INFECTIOUS, "Fever medicine, Cough medicine, Flu medicine, Antibiotic"));
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0002",medicalAppointmentAcceptedList.getEntry(1),"Headache, Red Stain", "Normal", "Eggs", "Eczema", DiagnosisType.SKINCONDITION, "Antibiotic, Moisturizers"));
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0003",medicalAppointmentAcceptedList.getEntry(2),"Persistent Back Pain", "Normal", "None", "Muscle Strain", DiagnosisType.CHRONIC, "Muscle relaxants, Painkiller"));
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0003",medicalAppointmentAcceptedList.getEntry(3),"Cough, Sore Throat", "Normal", "None", "Laryngeal", DiagnosisType.INFECTIOUS, "Antibiotic, Painkiller"));
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0003",medicalAppointmentAcceptedList.getEntry(4),"Abnormal Blood Pressure", "High", "None", "High Cholesterol", DiagnosisType.CHRONIC, "Lipid-lowering Drugs (Statins)"));
        diagnosisStack.push(new PatientDiagnosis("PD20250815-0003",medicalAppointmentAcceptedList.getEntry(5),"Abnormal Blood Sugar Level", "Normal", "None", "Diabetes", DiagnosisType.CHRONIC, "Antidiabetic Drug (Metforim)"));
        medicalAppointmentAcceptedList.remove(0);
        medicalAppointmentAcceptedList.remove(0);
        medicalAppointmentAcceptedList.remove(0);
        medicalAppointmentAcceptedList.remove(0);
        medicalAppointmentAcceptedList.remove(0);
        medicalAppointmentAcceptedList.remove(0);
        return diagnosisStack;
    }
            
}
