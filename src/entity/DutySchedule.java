/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedListInterface;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author yys87
 */
public class DutySchedule implements  Comparable<DutySchedule>{
    
    private LocalTime timeDuty;
    private Doctor doctor;

    public DutySchedule(LocalTime timeDuty, Doctor doctor) {
        this.timeDuty = timeDuty;
        this.doctor = doctor;
    }

    public LocalTime getTimeDuty() {
        return timeDuty;
    }

    public void setTimeDuty(LocalTime timeDuty) {
        this.timeDuty = timeDuty;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    @Override
    public int compareTo(DutySchedule s) {
        return timeDuty.compareTo(s.timeDuty);
    }
    
}
