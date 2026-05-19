/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog5121_poe;

/**
 *
 * @author Shyam
 */
public class login {
    String user, password, cellPhone;

    public login(String user, String password, String cellPhone) {
        this.user = user;
        this.password = password;
        this.cellPhone = cellPhone;
    }
    
    boolean checkUserName() {
        boolean valid = false;
  
        if ((user.contains("_")) & (user.length() <= 5)) {
            valid = true;
        } else {
            valid = false;
        }

        return valid;
    }

    boolean checkPasswordComplexity() {

        if (password == null || password.length() <= 8) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                hasSpecial = true;
            }
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    boolean checkCellPhoneNumber() {
        boolean valid = false; 
        if ((cellPhone == null) || (cellPhone.length() != 12)) {
            valid = false;
        }
        else if ((cellPhone.trim().contains("+27"))) {
            valid =  true;
        }
      return valid ;
    }

    String registerUser() {
        String regMessage;
        if (!checkPasswordComplexity() || !checkUserName()) {
            return "Incorrect username or password; please re-enter your details and try again.";
        } else {
            return "Successful register";
        }

        
    }
    
   boolean loginUser(String userName, String pass) {
       if ((user == userName) && (pass == password)) {
           return true;
           
       } else { return false ; }
   }
   
   String returnLoginStatus(String userName, String passwordd){
       if (loginUser(userName, passwordd)) {
           
           return ("Successful Login");
           
       }else { return ("Incorrect login info"); }
   }
    
    
}


