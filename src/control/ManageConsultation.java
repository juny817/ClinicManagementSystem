package control;

/**
 *
 * @author lim yong zhe
 */

import adt.SortedArrayInterface;
import adt.SortedArrayList;
import adt.QueueInterface;
import entity.Consultation;
import entity.Patient;
import entity.Doctor;
import entity.Appointment;
import java.time.LocalDate;

public class ManageConsultation {

    private SortedArrayInterface<Consultation> consultations;
    private QueueInterface<Appointment> consultationAppointmentQueue;
    
    public ManageConsultation(QueueInterface<Appointment> consultationAppointmentQueue) { 
        this.consultationAppointmentQueue = consultationAppointmentQueue;
        this.consultations = new SortedArrayList<>();
    }

    
    // add consultation (from appointment)
    public boolean addConsultation(Consultation consultation) {
        return consultations.add(consultation);
    }
    
    /* outdated code
    public Consultation addConsultation(Appointment appointment, Doctor doctor, String notes) {
        String consultationId = "C" + (consultations.getNumberOfEntries() + 1);
        Consultation consultation = new Consultation(consultationId, appointment, doctor, notes);
        consultations.add(consultation);
        return consultation;
    }
    */
    
    public int printConsultationQueueNumbered() {
        if (consultationAppointmentQueue == null || consultationAppointmentQueue.isEmpty()) {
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
    

    // patient consultation history report by patient name
    public void generatePatientHistoryReport(String patientName) {
        boolean found = false;
        System.out.println("\n=== Consultation History for " + patientName + " ===");

        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            Patient p = c.getAppointment().getPatient();

            if (p.getName().equalsIgnoreCase(patientName)) {
                System.out.println(c);
                System.out.println("------------------------");
                found = true;
            }
        }

        if (!found) {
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
