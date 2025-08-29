package entity;


/**
 * 
 * @author LIM11
 */

public class Consultation implements Comparable<Consultation> {
    private String consultationId;
    private Appointment appointment; // link to Appointment
    private Doctor doctor;
    private String notes;

     public Consultation(String consultationId, Appointment appointment, Doctor doctor, String notes) {
        this.consultationId = consultationId;
        this.appointment = appointment;
        this.doctor = doctor;
        this.notes = notes;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getConsultationId() {
        return consultationId;
    }

    @Override
    public int compareTo(Consultation other) {
        int dateCompare = this.appointment.getAppointmentDate()
                             .compareTo(other.getAppointment().getAppointmentDate());
        if (dateCompare != 0) return dateCompare;
        return this.appointment.getAppointmentTime()
                             .compareTo(other.getAppointment().getAppointmentTime());
    }

    @Override
    public String toString() {
        return String.format("Consultation ID: %s%nAppointment ID: %s%nPatient: %s%nDate: %s %s%nDoctor: %s%nPurpose: %s%nNotes: %s%n",
                consultationId,
                appointment.getAppointmentId(),
                appointment.getPatient().getName(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                doctor.getName(),
                appointment.getPurpose(),
                notes);
    }
}
