package javaapplication204;

import java.util.Scanner;

public class JavaApplication204 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int n = input.nextInt();
         int i;
         int count;
         for(i = 0 ; i <= n ; i ++){
             System.out.println("");
             count = 0;
             for ( int j = 0 ; j < i ; j++){
                 count = count + 1;
                 System.out.print(count);
             }
         }
    }
    
}
//problem 7 sheet 3
