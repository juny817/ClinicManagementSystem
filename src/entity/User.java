/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author ng jun yong
 */
public class User {
    
    public enum Status{
        ACTIVE,
        INACTIVE,
        SUSPEND
    }
    
    public enum Role{
        PATIENT,
        DOCTOR,
        ADMIN
    }
    
    public enum Gender{
        MALE,
        FEMALE,
        OTHER
    }
    
    private String name;
    private String icNo;
    private String phoneNo;
    private String email;
    // private String address;        
    private String dateOfBirth;       
    private String emergencyContact;
    private Gender gender;
    private Role role;            
    private Status status;

    public User(String name, String icNo, Gender gender, String phoneNo, String email, String dateOfBirth, String emergencyContact, Role role, Status status) {
        this.name = name;
        this.icNo = icNo;
        this.gender = gender;
        this.phoneNo = phoneNo;
        this.email = email;
        // this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.emergencyContact = emergencyContact;
        this.role = role;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcNo() {
        return icNo;
    }

    public void setIcNo(String icNo) {
        this.icNo = icNo;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Name: " + name + 
                "\nIC No: " + icNo + 
                "\nGender: " + gender + 
                "\nPhone No: " + phoneNo + 
                "\nEmail: " + email + 
                "\nDate of birth: " + dateOfBirth + 
                "\nEmergency contact: " + emergencyContact + 
                "\nRole: " + role + 
                "\nStatus: " + status;
    }
}
