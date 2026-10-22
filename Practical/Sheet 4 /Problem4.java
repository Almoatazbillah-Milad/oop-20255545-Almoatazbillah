

import java.util.Scanner;



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String password = input.nextLine();
        if (isValidPassword(password)){
                System.out.println("Valid");
                
        }
        else System.out.println("INvalid");
    }
    
    
    public static boolean isValidPassword(String input){
        
        if(input.length() < 8){
            return false;
        }
        else{
            int CountD = 0;
            int countU = 0;
            for(int i = 0 ; i <input.length() ; i++ ){
                char c = input.charAt(i);
                if(!Character.isLetterOrDigit(c)){
                    return false;
                }
                if (Character.isDigit(c)){
                CountD++;
                }
            
                if (Character.isUpperCase(c)) {
                countU++;
                }
            }
        
                
        return (CountD >= 2) && (countU >= 1);
        
            }
        
}
