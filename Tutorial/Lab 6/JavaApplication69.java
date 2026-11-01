

package javaapplication69;
import java.util.Scanner;
public class JavaApplication69 {

   

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        CashRegister i1 = new CashRegister();
        System.out.println("Item 1: ");
        double item1 = input.nextDouble();
        i1.addItem(item1);
        System.out.println("Item 2: ");
        double item2 = input.nextDouble();
         
        i1.addItem(item2);
        
        
        
        
        
      
        System.out.println("Count is: " + i1.getItemCount() );
        System.out.println("Total is: " + i1.getTotalPrice() );
        
        
    }
    
}
