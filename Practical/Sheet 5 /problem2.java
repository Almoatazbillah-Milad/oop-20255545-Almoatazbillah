import java.util.Scanner;

public class JavaApplication230 {

  
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] students = new String[3][2];
        
        for (int i = 0 ; i < 3 ; i++){
          
            students[i][0] = input.next(); 
            students[i][1] = input.next(); 
         
        }
        for (int i = 0; i < 3; i++) {
            String StudentNames = students[i][0].concat(": ").concat(students[i][1]);
            System.out.println(StudentNames);
        }
        
        int gradeACount = 0;
        for (int i = 0; i < 3; i++) {
            if (students[i][1].equalsIgnoreCase("A")) {
                gradeACount++;
            }
        }
        System.out.println("Students with grade A " + gradeACount);
        
        System.out.print("Enter first letter: ");
        String prefix = input.next();
        
        int prefixCount = 0;
        for (int i = 0; i < 3; i++) {
            if (students[i][0].startsWith(prefix)) {
                prefixCount++;
            }
        }
        System.out.println("Names starting with " + prefix + ": " + prefixCount);

        
        
    }
