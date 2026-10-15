
package javaapplication205;

import java.util.Scanner;


public class JavaApplication205 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         char Char = input.next().charAt(0);
         
         if( Char >= 'a' && Char <= 'Z') {
         
             System.out.println("Letter");
         }
         else if (Char >= '0' && Char <= '9') 
             System.out.println("Digit");
         else 
             System.out.println("Other");
      
    }
    
}
//problem 10 sheet 2
