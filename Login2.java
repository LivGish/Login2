/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login2;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Login2 {
//Declare the attributes
    private String firstName = " ";
    private String lastName = " ";
    private String username = " ";
    private String loginUsername = " ";
    private String password = " ";
    private String loginPassword = " ";
    private String cellNumber = " ";
    
    //Constructor
    public Login2 (String username, String password, String cellNumber, String firstName, String lastName){
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    //method to greet user
    public static void greetings() {
        System.out.println("Welcome to the chat app.");
    }
    
    //Check the format of the username
    public boolean checkUserName() {
        return username.matches("^.{0,5}_.*$");
    }
    
    //Check the format of the password
    public boolean checkPasswordComplexity() {
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$");
    }
    
    //Check the format of the password
    public boolean checkcellPhoneNumber() {
        return cellNumber.matches("^(\\+)\\d{0,13}$");
    }
    
    public String registerUser(Scanner input) {
        
        //Ask user for a username
        System.out.println("Enter a username (Must contain an underscore ('_') and be no longer than 5 characters): ");
        //Store username
        username = input.nextLine();
        
        //Check if username matches the conditions given
        if (checkUserName()) {
            System.out.println("Username successfully captured.");
            
            //Ask user for a password 
            System.out.println("Enter a password (Must be at least 8 characters in length, and contain a capital letter, a number, and a special character): ");
            //Store password
            password = input.nextLine();
            
            //Check if password matches the conditions given
            if (checkPasswordComplexity()) {
                System.out.println("Password successfully captured.");
                
                //Ask user for a cell number 
                System.out.println("Enter a cell phone number (Must start with an international country code and be followed by no more than 10 numbers): ");
                //Store cell number
                cellNumber = input.nextLine();
                
                //Check if password matches the conditions given
                if (checkcellPhoneNumber()) {
                    System.out.println("Cell phone number successfully captured");
                } else {
                    System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
                }
            } else {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character");
            }
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
        }
        
        return "Registration complete.";
   }
    
    //Check that the username and password match those entered during registration
    public boolean loginUser() {
        return loginUsername.equals(username) && loginPassword.equals(password);
    }
    
    public String returnLoginStatus(Scanner input) {

        //Ask user for their username and store it in the loginUsername variable
        System.out.println("Enter your username: ");
        loginUsername = input.nextLine();
        
        //Ask user for their password and store it in the loginPassword variable
        System.out.println("Enter your password: ");
        loginPassword = input.nextLine();
        
        //Check if username matches the conditions given
        if (loginUser()) {
            return "Welcome " + firstName + " " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
        
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //display the welcome message
        greetings();
        
        //Ask user for their first name and store it in the firstName variable
        System.out.println("Enter your first name: ");
        String firstName = input.nextLine();
        
        //Ask user for their last name and store it in the lastName variable
        System.out.println("Enter your last name: ");
        String lastName = input.nextLine();
        
        // Pass names into the object
        Login2 user = new Login2("", "", "", firstName, lastName);

        // Registration (username, password, cell number)
        System.out.println(user.registerUser(input));

        // Login (username, password)
        System.out.println(user.returnLoginStatus(input));

        input.close();   
    }
}