/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.characterascii;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class CharacterASCII {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        //Accept a string from the user 
        System.out.print("Enter a string: ");
        String userString = input.nextLine();
        
        System.out.println("\nCharaters and their ASCII values: ");
        System.out.println("-------------------------------------");
        
        for (int i = 0; i < userString.length(); i++){
            char currentChar = userString.charAt(i);
            int asciiValue = (int) currentChar; 
            
            //Print characters and its ASCII value 
            System.out.println("'" + currentChar + "'=" + asciiValue);
        }
        input.close();
    }
}
