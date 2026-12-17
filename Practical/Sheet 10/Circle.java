/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Circle extends Shape{
    private double radius;
    public Circle(String Color , double radius) {
        super(Color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
       return Math.PI * radius * radius;
   
    }
    
}
