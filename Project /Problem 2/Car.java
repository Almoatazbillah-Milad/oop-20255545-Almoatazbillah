/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Car extends Vehicle{
    private int numberOfSeats;

    public Car(String vehicleID, String modelName, double baseRentalPricePerDay, int numberOfSeats) {

       
        super(vehicleID, modelName, baseRentalPricePerDay);

        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public double calculatePrice(int days) {

     
        return baseRentalPricePerDay * days;
    }

    @Override
    public String toString() {
        return super.toString() + " | number of seats: " + numberOfSeats;
    }
}
