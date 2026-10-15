package javaapplication202;

import java.util.Scanner;

public class JavaApplication202 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int num1 = input.nextInt();
             
         if (num1 % 3 == 0)
             System.out.println("divisible by 3");
         else if (num1 % 5 == 0)
             System.out.println("");
         else if (num1 % 5 == 0 || num1 % 3 == 0)
             System.out.println("divisible by both");
         else 
             System.out.println("not divisble by both");
    
    
    
    
    
    
    }
    
}
//problem 7 sheet 2
