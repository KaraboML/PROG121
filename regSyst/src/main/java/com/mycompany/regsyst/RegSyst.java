/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.regsyst;
//Call out required classes in my program//
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.ArrayList;


/**
 *
 * @author ULEMPKA
 */
public class RegSyst {
// Scanner is used to read user input from the keyboard
   static Scanner scanner = new Scanner(System.in);
   // This list stores all registered users
   static ArrayList<User> users = new ArrayList<>();
   // This stores the login status message to show after login
   static String loginStatusMessage = "";
   // This is the first method that runs when the program starts
 
    public static void main(String[] args) {
         // Call the registerUser method and save its return message
       String regResult = registerUser();
       // Print the registration message
       System.out.println(regResult);
       // Call the loginUser method to log in the user
       boolean loggedIn = loginUser();
       // Show the login result using the returnLoginStatus method
       System.out.println(returnLoginStatus(loggedIn));
   }
   // This inner class stores user information like name, phone number, etc.
   static class User {
       String firstName;
       String lastName;
       String phoneNumber;
       String username;
       String password;
       // Constructor to save user information when a new user is created
       User(String firstName, String lastName, String phoneNumber, String username, String password) {
           this.firstName = firstName;
           this.lastName = lastName;
           this.phoneNumber = phoneNumber;
           this.username = username;
           this.password = password;
       }
   }
   // This method checks if the username has an underscore and is 5 characters or less
   public static boolean checkUserName(String username) {
       if (username.contains("_")) {
           if (username.length() <= 5) {
               return true;
           } else {
               return false;
           }
       } else {
           return false;
       }
   }
   // This method checks if the password is strong using a pattern (regex)
   public static boolean checkPasswordComplexity(String password) {
       // Password must have a capital letter, number, special character, and be 8+ characters long
       String pattern = "^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+=\\-{}\\[\\]:;\"'<>,.?/~`|]).{8,}$";
       boolean matches = Pattern.matches(pattern, password);
       return matches;
   }
   // This method checks if the phone number starts with +27 and has exactly 9 digits after
   public static boolean checkCellPhoneNumber(String phoneNumber) {
       String pattern = "^\\+27\\d{9}$";
       return Pattern.matches(pattern, phoneNumber);
   }
   // This method handles the registration process for a new user
   public static String registerUser() {
       System.out.println("--- User Registration ---");
       // Ask for first name and save it
       System.out.print("Enter First Name: ");
       String firstName = scanner.nextLine();
       // Ask for last name and save it
       System.out.print("Enter Last Name: ");
       String lastName = scanner.nextLine();
       // Loop to keep asking until a valid username is entered
       String username = "";
       boolean validUsername = false;
       while (validUsername == false) {
           System.out.print("Enter Username (Username must have underscore  _ and maximum of 5 chars): ");
           username = scanner.nextLine();
           validUsername = checkUserName(username);
           if (validUsername == false) {
               System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
           } else {
               System.out.println("Username successfully captured.");
           }
       }
       // Loop to keep asking until a valid password is entered
       String password = "";
       boolean validPassword = false;
       while (validPassword == false) {
           System.out.print("Enter Password: ");
           password = scanner.nextLine();
           validPassword = checkPasswordComplexity(password);
           if (validPassword == false) {
               System.out.println("Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
           } else {
               System.out.println("Password successfully captured.");
           }
       }
       // Loop to keep asking until a valid phone number is entered
       String phoneNumber = "";
       boolean phoneOK = false;
       while (phoneOK == false) {
           System.out.print("Enter Cell Phone (+27xxxxxxxxx): ");
           phoneNumber = scanner.nextLine();
           phoneOK = checkCellPhoneNumber(phoneNumber);
           if (phoneOK == false) {
               System.out.println("Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.");
           } else {
               System.out.println("Cell number successfully captured.");
           }
       }
       // Save the new user in the users list
       users.add(new User(firstName, lastName, phoneNumber, username, password));
       // Return message after registration
       return "Registration complete!";
   }
   // This method handles the login process
   public static boolean loginUser() {
       System.out.println("User Login");
       // Ask the user for their username
       System.out.print("Enter Username: ");
       String usernameInput = scanner.nextLine();
       // Loop through the list of users to find a match
       for (int i = 0; i < users.size(); i++) {
           User currentUser = users.get(i);
           // Check if username matches
           if (currentUser.username.equals(usernameInput)) {
               boolean passwordCorrect = false;
               // Keep asking for password until the correct one is entered
               while (!passwordCorrect) {
                   System.out.print("Enter Password: ");
                   String passwordInput = scanner.nextLine();
                   // If the password matches, set the message and return true
                   if (currentUser.password.equals(passwordInput)) {
                       loginStatusMessage = "Welcome " + currentUser.firstName + ", " + currentUser.lastName + " it is great to see you again.";
                       return true;
                   } else {
                       // If password is wrong, try again
                       System.out.println("Password incorrect. Please try again.");
                   }
               }
           }
       }
       // If username was not found
       loginStatusMessage = "Username not found. Please register first.";
       return false;
   }
   // This method returns the login status message stored earlier
   public static String returnLoginStatus(boolean status) {
       return loginStatusMessage;
   }
}
public RegistrationLoginSystemTest() {
   }
 
   @BeforeAll
   public static void setUpClass() {
       // Setup before all tests (not needed now)
   }
 
   @AfterAll
   public static void tearDownClass() {
       // Cleanup after all tests (not needed now)
   }
 
   @BeforeEach
   public void setUp() {
       // Setup before each test (not needed now)
   }
 
   @AfterEach
   public void tearDown() {
       // Cleanup after each test (not needed now)
   }
 
 
   @Test
   public void testMain() {
       // Not testing main() method
   }
 
   // Test of checkUserName method
   @Test
   public void testCheckUserName_Valid() {
       String username = "kyl_1";
       boolean expResult = true;
       boolean result = RegistrationLoginSystem.checkUserName(username);
       assertEquals(expResult, result);
   }
 
   @Test
   public void testCheckUserName_Invalid() {
       String username = "kyle!!!!!!!";
       boolean expResult = false;
       boolean result = RegistrationLoginSystem.checkUserName(username);
       assertEquals(expResult, result);
   }
 
   // of checkPasswordComplexity method
   @Test
   public void testCheckPasswordComplexity_Valid() {
       String password = "Ch&&sec@ke99!";
       boolean expResult = true;
       boolean result = RegistrationLoginSystem.checkPasswordComplexity(password);
       assertEquals(expResult, result);
   }
 
   @Test
   public void testCheckPasswordComplexity_Invalid() {
       String password = "password";
       boolean expResult = false;
       boolean result = RegistrationLoginSystem.checkPasswordComplexity(password);
       assertEquals(expResult, result);
   }
 
   // Test of checkCellPhoneNumber method
   @Test
   public void testCheckCellPhoneNumber_Valid() {
       String phoneNumber = "+27838968976";
       boolean expResult = true;
       boolean result = RegistrationLoginSystem.checkCellPhoneNumber(phoneNumber);
       assertEquals(expResult, result);
   }
 
   @Test
   public void testCheckCellPhoneNumber_Invalid() {
       String phoneNumber = "08966553";
       boolean expResult = false;
       boolean result = RegistrationLoginSystem.checkCellPhoneNumber(phoneNumber);
       assertEquals(expResult, result);
   }
 
   @Test
   public void testRegisterUser() {
       System.out.println("registerUser");
       System.out.println("Skipped: cannot test interactive Scanner input.");
   }
 
   @Test
   public void testLoginUser() {
       System.out.println("loginUser");
       System.out.println("Skipped: cannot test interactive Scanner input.");
   }
 
   //Test of returnLoginStatus method
 
   @Test
   public void testReturnLoginStatus() {
       boolean status = true;
       RegistrationLoginSystem.loginStatusMessage = "Welcome Test User!";
       String expResult = "Welcome Test User!";
       String result = RegistrationLoginSystem.returnLoginStatus(status);
       assertEquals(expResult, result);
   }
}