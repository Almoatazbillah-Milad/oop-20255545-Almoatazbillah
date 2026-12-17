/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public abstract class Shape {
    
    private String Color;

    public Shape(String Color) {
        this.Color = Color;
    }

    public String getColor() {
        return Color;
    }
    
    public abstract double calculateArea();
    public void displayInfo(){
        System.out.println(Color + " | " + calculateArea());
    }
}
