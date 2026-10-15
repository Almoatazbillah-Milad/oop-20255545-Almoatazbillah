package javaapplication203;

import java.util.Scanner;

public class JavaApplication203 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int Number = input.nextInt();
         int Digit;
         int Reverse = 0;
         while(Number > 0){
             
             Digit = Number % 10;
             Reverse = Reverse * 10 + Digit;
             Number = Number/10;
       
         }
         
        System.out.println(Reverse);
    
    }
    
}
// problem 8 sheet 3