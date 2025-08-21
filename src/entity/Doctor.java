/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ng jun yong
 */
public class Doctor extends User{
    
    public Doctor(String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status) {
        super(name, icNo, gender, phoneNo, email, dateOfBirth, emergencyContact, role, status);
    }
    
}
