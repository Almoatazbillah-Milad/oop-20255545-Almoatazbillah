
package com.mycompany.problem1;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;
public class StudentManager {
       
    private Student[] students = new Student[100];

    
    private int studentCount = 0;

    public void addStudent(Scanner input) {

       
        if (studentCount >= students.length) {
            System.out.println("Student limit reached ");
            return;
        }

        System.out.print("Enter student ID : ");
        int id = input.nextInt();

        
        if (findStudent(id) != null) {
            System.out.println("Student ID already exists ");
            return;
        }

        System.out.print("Enter student name: ");
        String name = input.next();
           //no limit for subjects?
        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();

        
        students[studentCount] = new Student(id, name, subjects);

        
        studentCount++;

        System.out.println("Student added successfully ");
    }
//student id searcher to use fel other methods and idk
    private Student findStudent(int id) {

        
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }

        //if no student with that id is foudn
        return null;
    }

    public void enterGrades(Scanner input) {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();

       
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        
        int[] grades = new int[student.getNumberOfSubjects()];

        //no limit set for the grade boundaries ig
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Eenter grade for subject " + (i + 1) + " : ");
            grades[i] = input.nextInt();
        }

        
        student.setGrades(grades);

        System.out.println("grades set");
    }
    //avg le kol el students
    public void calculateAllAverages() {

        
        for (int i = 0; i < studentCount; i++) {
            students[i].calculateAverage();
        }

        System.out.println("Averages calculated.");
    }
    // if we didnt add any
    public void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students available ");
            return;
        }

        
        for (int i = 0; i < studentCount; i++) {
            students[i].displayInformation();
        }
    }

    public void searchStudent(Scanner input) {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();

       
        Student student = findStudent(id);

        if (student != null) {
            student.displayInformation();
        } else {
            System.out.println("Student not found ");
        }
    }
}
