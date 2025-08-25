/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author choon
 */
public class MedicalHistory {
    private PatientDiagnosis diagnosis;
    private LocalDate treatmentDate;
    private LocalTime treatmentTime;

    public MedicalHistory(PatientDiagnosis diagnosis, LocalDate treatmentDate, LocalTime treatmentTime) {
        this.diagnosis = diagnosis;
        this.treatmentDate = treatmentDate;
        this.treatmentTime = treatmentTime;
    }

    public PatientDiagnosis getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(PatientDiagnosis diagnosis) {
        this.diagnosis = diagnosis;
    }

    public LocalDate getTreatmentDate() {
        return treatmentDate;
    }

    public void setTreatmentDate(LocalDate treatmentDate) {
        this.treatmentDate = treatmentDate;
    }

    public LocalTime getTreatmentTime() {
        return treatmentTime;
    }

    public void setTreatmentTime(LocalTime treatmentTime) {
        this.treatmentTime = treatmentTime;
    }
    
    
}
