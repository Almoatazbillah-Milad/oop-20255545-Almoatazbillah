/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Rectangle extends Shape {
    private double height;
    private double width;
    public Rectangle(String Color , double length , double width) {
        super(Color);
        this.height = length;
        this.width = width;
    }



    @Override
    public double calculateArea() {
        
        return height * width;
    }
    
}
