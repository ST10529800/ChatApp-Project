/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp2;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class ChatApp2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        
               //main methods
     System.out.println("**************REGISTRATION PROCESSS************");   
                //username
System.out.print("Please Enter your username:");
String username = input.nextLine();
;
        
        if (checkUsername(username)) {
System.out.println("Username successfully captured");
} else {
System.out.println("Username is not correctly formatted.");
}
                //cellphone number(+27)
System.out.print("please Enter  cellphone numbers:");
String number = input.nextLine();

        
if (checkCellphoneNumber(number)) {
 System.out.println("Cellphone number successfully captured");
} else {
System.out.println("Cellphone number is not correctly formatted.");
        }

                         // Password
System.out.print("Enter password: ");
String password = input.nextLine();


if (checkPassword(password)) {
System.out.println("Password successfully captured");
} else {
System.out.println("Password is not correctly formatted.");
}
}

    
    //constructors
public static boolean checkUsername(String username) {
return username.contains("_") && username.length() <= 5;
}

public static boolean checkPassword(String password) {

 
if (password.length() < 8) return false;

boolean hasCapital = password.matches(".*[A-Z].*");
boolean hasNumber = password.matches(".*[0-9].*");
boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");

return hasCapital && hasNumber && hasSpecial;
}

public static boolean checkCellphoneNumber(String number){
if (number.matches("^\\+27\\d{9}$")){
return true;
    } else {
        return false;
    }
}
}
    
    

