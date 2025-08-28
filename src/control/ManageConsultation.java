package control;

import adt.SortedArrayInterface;
import adt.SortedArrayList;
import adt.QueueInterface;
import entity.Consultation;
import entity.Patient;
import entity.Doctor;
import entity.Appointment;
import java.time.LocalDate;
import adt.CircularLinkedQueue;

public class ManageConsultation {

    private SortedArrayInterface<Consultation> consultations;
    private QueueInterface<Appointment> consultationAppointmentQueue;
    
    public ManageConsultation(QueueInterface<Appointment> consultationAppointmentQueue) { 
        this.consultationAppointmentQueue = consultationAppointmentQueue;
        this.consultations = new SortedArrayList<>();
    }

    
    // Add consultation (from appointment)
    public boolean addConsultation(Consultation consultation) {
        return consultations.add(consultation);
    }
    
    public Consultation addConsultation(Appointment appointment, Doctor doctor, String notes) {
        String consultationId = "C" + (consultations.getNumberOfEntries() + 1);
        Consultation consultation = new Consultation(consultationId, appointment, doctor, notes);
        consultations.add(consultation);
        return consultation;
    }



     // expose queue to UI
    public QueueInterface<Appointment> getConsultationAppointmentQueue() {
        return consultationAppointmentQueue;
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
     
     
    // Return the appointment at a 1-based index from the consultation queue.
    // Uses toArray() so we don't modify the queue and we don't need Iterable.
    public Appointment getAppointmentByIndex(int index) {
        if (consultationAppointmentQueue == null || consultationAppointmentQueue.isEmpty()) return null;
        int size = consultationAppointmentQueue.getSize();
        if (index < 1 || index > size) return null;

        Appointment[] arr = consultationAppointmentQueue.toArray(new Appointment[size]);
        return arr[index - 1];
    }

    // Utility: print the queue with numbers and return how many items were printed.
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

    public boolean removeAppointment(Appointment target) {
        if (consultationAppointmentQueue == null || consultationAppointmentQueue.isEmpty()) {
            return false;
        }

        int size = consultationAppointmentQueue.getSize();
        Appointment[] arr = consultationAppointmentQueue.toArray(new Appointment[size]);

        // clear the queue and rebuild it without the target
        consultationAppointmentQueue.clear();

        boolean removed = false;
        for (Appointment appt : arr) {
            if (!removed && appt.equals(target)) {
                removed = true; // skip 
            } else {
                consultationAppointmentQueue.enqueue(appt);
            }
        }

        return removed;
    }

     
    // View all consultations
    public void viewConsultations() {
        if (consultations.isEmpty()) {
            System.out.println("No consultations available.");
        } else {
            for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
                System.out.println(consultations.getEntry(i));
                System.out.println("------------------------");
            }
        }
    }

    // View consultations on a specific date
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


    
    // View consultations within a date range
    public void viewConsultationsByDateRange(LocalDate startDate, LocalDate endDate) {
        boolean found = false;
        System.out.println("\n--- Consultations from " + startDate + " to " + endDate + " ---");
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            LocalDate cDate = c.getAppointment().getAppointmentDate();
            if ((cDate.isEqual(startDate) || cDate.isAfter(startDate)) &&
                (cDate.isEqual(endDate) || cDate.isBefore(endDate))) {
                System.out.println(c);
                System.out.println("------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No consultations found in this date range.");
        }
    }

    // Search consultation by ID
    public Consultation searchConsultation(String consultationId) {
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c.getConsultationId().equals(consultationId)) {
                return c;
            }
        }
        return null;
    }

    // Update consultation notes by ID
    public boolean updateConsultationNotes(String consultationId, String newNotes) {
        Consultation c = searchConsultation(consultationId);
        if (c != null) {
            c.setNotes(newNotes);
            return true;
        }
        return false;
    }

    // Delete consultation by ID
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

    // Get consultations by patient
    public SortedArrayList<Consultation> getConsultationsByPatient(Patient patient) {
        SortedArrayList<Consultation> result = new SortedArrayList<>();
        for (int i = 0; i < consultations.getNumberOfEntries(); i++) {
            Consultation c = consultations.getEntry(i);
            if (c.getAppointment().getPatient().equals(patient)) {
                result.add(c);
            }
        }
        return result;
    }
    
   
}
