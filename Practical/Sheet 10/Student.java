/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sheet10;


public class Student {
    private int studentId;
    private String studentName;
    private static int studentCount = 0;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount++;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo() {
        System.out.println("ID: " + studentId + " | " + " Name: " + studentName);
    }
    
        
}
