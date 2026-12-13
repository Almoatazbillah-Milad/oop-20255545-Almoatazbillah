/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Bike extends Vehicle {
    public Bike(String vehicleID, String modelName, double baseRentalPricePerDay) {
        super(vehicleID, modelName, baseRentalPricePerDay);
    }

    @Override
    public double calculatePrice(int days) {

        
        return baseRentalPricePerDay * days * 0.8;
    }
    
}
