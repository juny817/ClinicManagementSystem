/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
/**
 *
 * @author choon
 */
public class PatientDiagnosis {
    public enum DiagnosisType{
        INFECTIOUS,
        CHRONIC,
        SKINCONDITION,
        MENTALHEALTH
    }
    
    private String diagnosisID;
    private Appointment appointment;
    private String presentIllness;
    private String bloodPressure;
    private String allergies;
    private String diagnosis;
    private DiagnosisType type;
    private String medications;
    
    public PatientDiagnosis(String diagnosisID, Appointment appointment, String presentIllness, String bloodPressure, String allergies, String diagnosis, DiagnosisType type, String medications){
        this.diagnosisID = diagnosisID;
        this.appointment = appointment;
        this.presentIllness = presentIllness;
        this.bloodPressure = bloodPressure;
        this.allergies = allergies;
        this.diagnosis = diagnosis;
        this.type = type;
        this.medications = medications;
    }

    public String getDiagnosisID() {
        return diagnosisID;
    }

    public void setDiagnosisID(String diagnosisID) {
        this.diagnosisID = diagnosisID;
    }

    public String getPresentIllness() {
        return presentIllness;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }
    
    public void setPresentIllness(String presentIllness) {
        this.presentIllness = presentIllness;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public DiagnosisType getType() {
        return type;
    }

    public void setType(DiagnosisType type) {
        this.type = type;
    }

    public String getMedications() {
        return medications;
    }

    public void setMedications(String medications) {
        this.medications = medications;
    }

    @Override
    public String toString() {
        return  "Diagnosis ID             :" + diagnosisID +
                "\n Appointment           :" + appointment +
                "\n Present Illness       : " + presentIllness +
                "\n Blood Pressure        : " + bloodPressure + 
                "\n Allergies             : " + allergies +
                "\n Diagnosis             : " + diagnosis +
                "\n Diagnosis Type        : " + type +
                "\n Medications           : " + medications;
    }
}
