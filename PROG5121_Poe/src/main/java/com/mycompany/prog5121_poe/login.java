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

    boolean checkUserName(String user) {
        boolean valid = false;

        if ((user.contains("_")) & (user.length() <= 5)) {
            valid = true;
        } else {
            valid = false;
        }

        return valid;
    }

    boolean checkPasswordComplexity(String password) {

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

    boolean checkCellPhoneNumber(String cellNo) {
        if ((cellNo == null) || (cellNo.length() != 12)) {
            return false;
        }
        boolean valid = false;
        if ((cellNo.trim().contains("+27"))) {
            valid = true;
        }

        return valid;
    }
    String registerUser(String name, String pass) {
        String regMessage ;
        if (!checkPasswordComplexity(pass) || !checkUserName(name)){
            regMessage = "Incorrect username or password; please re-enter your details and try again.";  
        }else{
            regMessage = "Successful login";
        }
        
    return regMessage ;
    }
}

    
    

/*
    boolean loginUser() {

    }

    String returnLoginStatus() {

    }
    
 */
