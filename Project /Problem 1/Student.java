
package com.mycompany.problem1;

/**
 *
 * @author Lenovo
 */
public class Student {
       
    private int id;
    private String name;
    private int[] grades;
    private double average;

    
    private boolean gradesEntered;

    public Student(int id, String name, int subjects) {
        this.id = id;
        this.name = name;

       
        grades = new int[subjects];

        gradesEntered = false;
    }

    //getters
    public int getId() {
        return id;
    }

    
    public int getNumberOfSubjects() {
        return grades.length;
    }
    //setter
    public void setGrades(int[] grades) {
        
        this.grades = grades;
        gradesEntered = true;
    }

    public void calculateAverage() {
        if (!gradesEntered) {
            System.out.println("grades have not been entered yet");
            return;
        }

        int sum = 0;
       
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }

        //getting el avergae
        average = (double) sum / grades.length;
    }

    public char getLetterGrade() {
        if (!gradesEntered) {
            return '-';
        }

        //grading (no given e curve)
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public void displayInformation() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);

        // displays grades if entered
        if (gradesEntered) {
            System.out.println("average: " + average);
            System.out.println("Grade " + getLetterGrade());
        } else {
            System.out.println("Grades not entered");
        }

        System.out.println("-------------------------"); //el line el ta7t
    }
}
