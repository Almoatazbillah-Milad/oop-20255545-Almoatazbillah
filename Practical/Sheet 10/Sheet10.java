/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sheet10;


public class Sheet10 {

    public static void main(String[] args) {
        Student s1 = new Student(101, "Youssef");
        Student s2 = new Student(102, "Nour");
        Student s3 = new Student(103, "Michael jackson");
        Student s4 = new Student(1865, "Abraham lincoln");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total students : " + Student.getStudentCount());
    }
}
