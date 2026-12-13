/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Bus extends Vehicle{
    private int capacity;

    public Bus(String vehicleID, String modelName, double baseRentalPricePerDay, int capacity) {
        super(vehicleID, modelName, baseRentalPricePerDay);

        this.capacity = capacity;
    }

    @Override
    public double calculatePrice(int days) {

     
        return baseRentalPricePerDay * days * 1.2;
    }

    @Override
    public String toString() {
        return super.toString() +  " | Capacity: " + capacity;
    }
    
}
