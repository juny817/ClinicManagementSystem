package control;

/**
 *
 * @author lim yong zhe
 */

import adt.ListInterface;
import adt.SortedArrayInterface;
import adt.SortedArrayList;
import adt.QueueInterface;
import adt.SortedLinkedList;
import adt.SortedListInterface;
import dao.Initializer;
import entity.Consultation;
import entity.Patient;
import entity.Doctor;
import entity.Appointment;
import java.time.LocalDate;




public class ManageConsultation {

    private SortedArrayInterface<Consultation> consultations;
    
    private QueueInterface<Appointment> consultationAppointmentQueue;
    
    private SortedListInterface<Doctor> doctorList = new SortedLinkedList<>();
    
    public SortedListInterface<Doctor> getAllDoctors() {
        return doctorList;
    }

    public ManageConsultation(QueueInterface<Appointment> consultationAppointmentQueue, SortedListInterface<Doctor> doctorList) { 
        this.consultations = new SortedArrayList<>();
        
        SortedListInterface<Doctor> initializedDoctors = Initializer.initializeDoctor();
        for (int i = 0; i < initializedDoctors.getNumberOfEntries(); i++) {
            doctorList.add(initializedDoctors.getData(i));
        }
      
        Consultation c1 = new Consultation("C1", consultationAppointmentQueue.dequeue(), doctorList.getData(0), "Depression");
        Consultation c2 = new Consultation("C2", consultationAppointmentQueue.dequeue(), doctorList.getData(1), "Anxiety Disorders");
        Consultation c3 = new Consultation("C3", consultationAppointmentQueue.dequeue(), doctorList.getData(2), "Bipolar Disorder");
        Consultation c4 = new Consultation("C4", consultationAppointmentQueue.dequeue(), doctorList.getData(3), "chizophrenia and other Psychotic Disorders");
        Consultation c5 = new Consultation("C5", consultationAppointmentQueue.dequeue(), doctorList.getData(4), "Obsessive-Compulsive Disorder");
        
        consultations.add(c1);
        consultations.add(c2);
        consultations.add(c3);
        consultations.add(c4);
        consultations.add(c5);
        this.consultationAppointmentQueue = consultationAppointmentQueue;
    }

    
    // add consultation (from appointment)
    public boolean addConsultation(Consultation consultation) {
        return consultations.add(consultation);
    }
    
    
    
    public int printConsultationQueueNumbered() {
        if (consultationAppointmentQueue == null || consultationAppointmentQueue.isEmpty()) {
            System.out.println("No appointments available.");
            return 0;
        }

        int size = consultationAppointmentQueue.getSize();
        if (size == 0) {
            System.out.println("No appointments available.");
            return 0;
        }
    
        Appointment[] arr = consultationAppointmentQueue.toArray(new Appointment[consultationAppointmentQueue.getSize()]);
        for (int i = 0; i < arr.length; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }
        return arr.length;
    }


    public int getNumberOfConsultations() {
        return consultations.getNumberOfEntries();
    }

    
     public Appointment getNextAppointment() {
        if (consultationAppointmentQueue == null || consultationAppointmentQueue.isEmpty()) {
            return null;
        }
        return consultationAppointmentQueue.dequeue();
    }
     
    // list doctor names
    public String[] listDoctorNames() {
        if (doctorList.isEmpty()) {
            return new String[0];
        }

        String[] doctorNames = new String[doctorList.getNumberOfEntries()];
        int uniqueCount = 0;

        for (int i = 0; i < doctorList.getNumberOfEntries(); i++) {
            Doctor d = doctorList.getData(i);
            if (d == null) continue;

            String name = d.getName();

            boolean exists = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (doctorNames[j].equalsIgnoreCase(name)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                doctorNames[uniqueCount] = name;
                uniqueCount++;
            }
        }

        // trim to size
        String[] result = new String[uniqueCount];
        System.arraycopy(doctorNames, 0, result, 0, uniqueCount);
        return result;
    }

     
    // view all consultations
    public void viewConsultations() {
        if (consultations.isEmpty()) {
            System.out.println("No consultations found.");
            return;
        }

        System.out.println("=== Consultation Records ===");
        System.out.printf("%-6s %-15s %-12s %-12s %-6s %-15s %-30s %-20s%n",
                "ID", "AppointmentID", "Patient", "Date", "Time", "Doctor", "Purpose", "Notes");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c == null)continue;
            
            Appointment a = c.getAppointment();
            
            System.out.printf("%-6s %-15s %-12s %-12s %-6s %-15s %-30s %-20s%n",
                    c.getConsultationId(),
                    a.getAppointmentId(),
                    a.getPatient().getName(),
                    a.getAppointmentDate(),
                    a.getAppointmentTime(),
                    c.getDoctor().getName(),
                    a.getPurpose(),
                    c.getNotes());
        }
    }


    // view consultations on a specific date
    public void viewConsultationsByDate(LocalDate date) {
        boolean found = false;
        System.out.println("\n--- Consultations on " + date + " ---");
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c.getAppointment().getAppointmentDate().equals(date)) {
                System.out.println(c);
                System.out.println("------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No consultations found on this date.");
        }
    }

    // view consultations within a date range
    public void viewConsultationsByDateRange(LocalDate startDate, LocalDate endDate) {
        boolean found = false;
        System.out.println("\n--- Consultations from " + startDate + " to " + endDate + " ---");

        
        System.out.printf("%-6s %-14s %-12s %-12s %-6s %-14s %-30s %-20s\n",
                          "ID", "AppointmentID", "Patient", "Date", "Time", "Doctor", "Purpose", "Notes");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c == null) continue;

            Appointment a = c.getAppointment();
            LocalDate cDate = a.getAppointmentDate();

            if ((cDate.isEqual(startDate) || cDate.isAfter(startDate)) &&
                (cDate.isEqual(endDate) || cDate.isBefore(endDate))) {

                System.out.printf("%-6s %-14s %-12s %-12s %-6s %-14s %-30s %-20s\n",
                        c.getConsultationId(),
                        a.getAppointmentId(),
                        a.getPatient().getName(),
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        c.getDoctor().getName(),
                        a.getPurpose(),
                        c.getNotes()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No consultations found in this date range.");
        }
    }

    
    

    // search consultation by ID
    public Consultation searchConsultation(String consultationId) {
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c.getConsultationId().equals(consultationId)) {
                return c;
            }
        }
        return null;
    }

    // update consultation notes by ID
    public boolean updateConsultationNotes(String consultationId, String newNotes) {
        Consultation c = searchConsultation(consultationId);
        if (c != null) {
            c.setNotes(newNotes);
            return true;
        }
        return false;
    }

    // delete consultation by ID
    public boolean deleteConsultation(String consultationId) {
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c.getConsultationId().equals(consultationId)) {
                consultations.remove(i);
                return true;
            }
        }
        return false;
    }
    
    // list patient names added to consultations
    public String[] listPatientsWithConsultations() {
        if (consultations.isEmpty()) {
            return new String[0];
        }

        String[] patientNames = new String[consultations.getNumberOfEntries()];
        int uniqueCount = 0;

        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c == null) continue;

            String name = c.getAppointment().getPatient().getName();

            boolean exists = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (patientNames[j].equalsIgnoreCase(name)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                patientNames[uniqueCount] = name;
                uniqueCount++;
            }
        }

        // trim to size
        String[] result = new String[uniqueCount];
        System.arraycopy(patientNames, 0, result, 0, uniqueCount);
        return result;
    }

    // patient consultation history report
    public void generatePatientHistoryReport(String patientName) {
        boolean found = false;
        int count = 0;

        System.out.printf("\n=== Consultation History for %s ===\n", patientName);
        System.out.printf("%-6s %-14s %-12s %-12s %-6s %-14s %-30s %-20s\n",
                "ID", "AppointmentID", "Patient", "Date", "Time", "Doctor", "Purpose", "Notes");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c == null) continue;

            Appointment a = c.getAppointment();
            Patient p = a.getPatient();

            if (p.getName().equalsIgnoreCase(patientName)) {
                System.out.printf("%-6s %-14s %-12s %-12s %-6s %-14s %-30s %-20s\n",
                        c.getConsultationId(),
                        a.getAppointmentId(),
                        p.getName(),
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        c.getDoctor().getName(),
                        a.getPurpose(),
                        c.getNotes());
                found = true;
                count++;
            }
        }

        if (found) {
            System.out.println("\n" + patientName + " has a total of " + count + " consultations done.");
        } else {
            System.out.println("No consultations found for " + patientName);
        }
    }


    // common health concerns report
    public void generateConsultationsByPurposeReport() {
        if (consultations.isEmpty()) {
            System.out.println("No consultations available.");
            return;
        }

        System.out.println("\n=== Common Health Concerns Report ===");

        // simple arrays
        String[] purposes = new String[consultations.getNumberOfEntries()];
        int[] counts = new int[purposes.length];
        int uniqueCount = 0;

        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            String purpose = consultations.getEntry(i).getAppointment().getPurpose();

            // check if purpose already exists
            boolean exists = false;
            for (int j = 0; j < uniqueCount; j++) {
                if (purposes[j].equalsIgnoreCase(purpose)) {
                    counts[j]++;
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                purposes[uniqueCount] = purpose;
                counts[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        int maxIndex = 0;
         
        // print results
        for (int i = 0; i < uniqueCount; i++) {
            System.out.println(purposes[i] + " : " + counts[i] + " consultations");
            if (counts[i] > counts[maxIndex]) {
            maxIndex = i;
            }
        }
        // Print highest count message
        System.out.println("\n[" + purposes[maxIndex] + "] has the highest count among the health concerns, showing " 
                           + counts[maxIndex] + " cases.");
        
    }
    
}
