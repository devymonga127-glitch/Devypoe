/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poeproject;

/**
 *
 * @author Student
 */

import java.util.Scanner;
import java.util.regex.Pattern;

class login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String cellNumber;
    
    public void setloginInfo(String userName, String passWord, String cellNumber, String fName, String lName){
            this.username = userName;
            this.password = passWord;
            this.firstName = fName;
            this.lastName = lName;
            this.cellNumber = cellNumber;
    }
    
    
    public boolean checkUserName(String username){
        return username.contains("_")&& username.length()<=5;
    }
    public boolean checkpasswordcomplexity(String password){
        if (password == null || password.length() <8) return false;
        boolean hasUpperCase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c: password.toCharArray()){
        if (Character.isUpperCase(c)) hasUpperCase = true;
        else if(Character.isDigit(c)) hasDigit = true;
        else if (!Character.isLetterOrDigit(c)) hasSpecial = true; 
        
    }
        return hasUpperCase && hasDigit && hasSpecial;
    }
    public boolean checkcellphoneNumber(String cellNumber){
        String Regex = "^\\+27[0-9]{9}$";
        return Pattern.compile(Regex).matcher(cellNumber).matches();
    }
    public String registeruser(){
        if (!checkUserName(username)){
            return "UserName is not correctly formatted; please ensure thatyour UserName contains an underscore and is not";
        } else if (!checkpasswordcomplexity(password)){
            return "password is not correcty formatted; please ensure that the password contains at least eight characters";
        } else if (!checkcellphoneNumber(cellNumber)) {
            return "cell phone number incorrectly formatted or does not contain international code.";
        } else {
            
            return"the condition have been met, and the user has been registred successfully.";
        }
    }
    public boolean loginUser (String enterdUser,String enteredpass){
        return enterdUser.equals(this.username)&& enteredpass.equals(this.password);
    }
    
    public String returnLoginStatus(boolean loginSuccessful){
        if (loginSuccessful){
            return"welcome " + firstName + "," + lastName + "it is great to see you again.";
        } else{
            return "Username or password incorrect,please try ageain.";
        }
    }
}

    
public class POEproject {

public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        login auth = new login();
        System.out.println("--- REGITRATION ---");
        System.out.println("EnterFist Name: ");
        String fName = sc.next();
        System.out.println("Enter Last Name: " );
        String lName = sc.next();
        System.out.println("Enter Username:(max 5 chars,must have_) ");
        String user = sc.next();
        System.out.println("Enter password:(8+ chars,Upper,Number,special)");
        String pass = sc.next();
        System.out.println("Enter cell Number :(+27xxxxxxxxxxx) ");
        String cell = sc.next();
        
        auth.setloginInfo(user, pass, cell, lName, fName);
        String regMessage = auth.registeruser();
        System.out.println("\n" + regMessage);
        
        if (regMessage.contains("successfilly")){
            System.out.println("\n--- LOGIN ---");
            System.out.print("Username: (max 5 chars,upper,Number,special) ");
            String loginUser = sc.next();
            System.out.print("password: 8+ chars,Upper,Number,special) ");
            String loginPass = sc.next();
            
            boolean success = auth.loginUser(loginUser, loginPass);
            System.out.println(auth.returnLoginStatus(success));
        }
    }
}
    
