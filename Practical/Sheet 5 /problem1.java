
import java.util.Scanner;

public class JavaApplication229 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = GenerateSecret();
        int[] guesses = new int[5]; 
        int won = 0;
        for(int i = 0 ; i < 5 ; i++){
            System.out.print("guess ");
            int guess = input.nextInt();
            guesses[i] = guess;
            String res = checkGuess(guess , secret);
            System.out.println(res);
            if (res=="Correct")
                
                break;
            
            
        }
            
            
            
       
        
        // System.out.println("Correct in " + (i + 1) + " attempts");
        
    }
    
    
    public static int GenerateSecret(){
        return (int) (Math.random() * 50) + 1;
    
    
    
}
    public static String checkGuess(int guess , int secret){
        if(guess == secret)
                return "Correct";
        else if(guess > secret)
               return  "Lower";
        else return "Higher";
       
    }

}
