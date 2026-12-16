import java.util.Scanner;

public class JavaApplication2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print(" Enter number of students :  ");
        int n = input.nextInt();
        input.nextLine();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student" + i );
            System.out.print(" Enter student name : ");
            String name = input.nextLine();

            System.out.print("Enter student ID : ");
            int id = input.nextInt();

            System.out.print("Enter grade : ");
            double grade = input.nextDouble();
            input.nextLine();

            students[i] = new Student(name, id, grade);
        }

        if (n > 0) {
            System.out.print("enter student index to upd grade " + (n - 1));
            int idx = input.nextInt();

            System.out.print("Enter new grade : ");
            double newGrade = input.nextDouble();

            if (idx >= 0 && idx < n) {
                students[idx].updateGrade(newGrade);
            } else {
                System.out.println("Invalid index");
            }
        }

        System.out.println("all students below ");
        for (Student s : students) { //advanced loop thing idk
            System.out.println(
                " ID : " + s.getStudentID() +
                "  Name : " + s.getStudentName() +
                "  Grade : " + s.getGrade() +
                "  Passed : " + s.isPassed()
            );
        }
    }
}
