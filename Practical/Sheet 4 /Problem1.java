
import java.util.Scanner;  
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Enter your age: ");
       int age = input.nextInt();
       String prompt = "prompt";
       getInt(age , prompt);
         
    }
    
    
    public static int getInt(int num1 , String prompt) {
        
        System.out.println("Recorded Age:" + num1);
        
        
        return num1;
    }
    
   
}
