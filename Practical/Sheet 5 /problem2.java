import java.util.Scanner;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String[][] students = new String[3][2];

        System.out.println("Enter name and grade for 3 students:");
        for (int i = 0; i < 3; i++) {
            students[i][0] = input.next(); 
            students[i][1] = input.next(); 
        }

        for (int i = 0; i < 3; i++) {
            String formattedString = students[i][0].concat(": ").concat(students[i][1]);
            System.out.println(formattedString);
        }

        int gradeACount = 0;
        for (int i = 0; i < 3; i++) {
            if (students[i][1].equalsIgnoreCase("A")) {
                gradeACount++;
            }
        }
        System.out.println("Students with grade A: " + gradeACount);

        System.out.print("Enter first letter: ");
        String prefix = scanner.next();
        
        int prefixCount = 0;
        for (int i = 0; i < 3; i++) {
            if (students[i][0].startsWith(prefix)) {
                prefixCount++;
            }
        }
        System.out.println("Names starting with " + prefix + ": " + prefixCount);

     
    }
