

import java.util.Scanner;


 
    public static void main(String[] args) {
       Scanner input = new  Scanner(System.in);
        
        int[] array1 = new int[7];
        int total = 0; int greater = 0; int avg = 0;
        for( int i = 0  ; i < 7 ; i ++){
            
               array1[i] = input.nextInt();
               total += array1[i];
               if (array1[i] > 20) {
                   greater++;
               }
               
            
        }
             System.out.println("Total =  " + total);
             System.out.println("Average =  " + avg);
             System.out.println("Days greater than 20  = " + greater);
        
        
        
    }

