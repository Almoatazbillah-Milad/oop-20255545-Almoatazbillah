

package com.mycompany.problem1;

import java.util.Scanner;
public class Problem1 {
    
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);

     
        StudentManager manager = new StudentManager();

        int choice;

       
        do {
            System.out.println("===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Enter Grades");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Display All Students");
            System.out.println("5. Search Student by ID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            
            switch(choice) {

                case 1:
                    manager.addStudent(input);
                    break;

                case 2:
                    manager.enterGrades(input);
                    break;

                case 3:
                    manager.calculateAllAverages();
                    break;

                case 4:
                    manager.displayAllStudents();
                    break;

                case 5:
                    manager.searchStudent(input);
                    break;

                case 0:
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice try again"); //if didnt pick a option number case
            }

        } while (choice != 0); //if we enter 0 it leaves

        
    }
        
}

