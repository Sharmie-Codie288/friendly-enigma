/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.prog5121_poe;

/**
 *
 * @author Shyam
 */
import java.util.Scanner;

public class PROG5121_Poe {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pass, user, cell;

        System.out.println("Enter your username: ");
        user = sc.nextLine();
        System.out.println("Enter your password: ");
        pass = sc.nextLine();
        System.out.println("Enter your Cell Phone Number: ");
        cell = sc.nextLine();
        
        login l = new login(user, pass, cell);

      
        System.out.println(l.registerUser());
        System.out.println(l.returnLoginStatus(user, pass));
        
        /*    
        if (l.checkUserName(user)) {
            System.out.println("Username successfully captured");

        } else {
            System.out.println("""
                               Username is not correctly formatted; 
                               Please ensure that your username contains an underscore and is no more than five characters in length.""");
        }
         */
       /* if (l.checkPasswordComplexity(pass)) {
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character");
        }*/

        if (l.checkCellPhoneNumber()) {
            System.out.println("Cellphone number successfully captured");

        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code");
        }

    }
}
