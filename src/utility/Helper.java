/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author ng jun yong
 */
public class Helper {
    
    public static void displayTitle(){
        System.out.println("\n==============================");
        System.out.println("   Clinic Management System");
        System.out.println("==============================");
    }
    
    public static void displayExitMessage(){
        System.out.println("\nThank you for using our system");
        System.out.println("Exiting system");
    }
    
    public static void displayInvalidChoiceMessage(){
        System.out.println("Invalid choice, please try again");
    }
    
    public static void displayCancelledMessage(){
        System.out.println("Cancelled");
    }
    
    public static void displaySuccessfulMessage(){
        System.out.println("Successful");
    }
    
    public static void displayIdNotFoundMessage(){
        System.out.println("ID not found, please try again");
    }
    
}
