/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication243;

/**
 *
 * @author Student
 */
public class Motorcycle extends Vehicle {
    
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year , int engineCapacity) {
        super(brand, model, year);
        this.engineCapacity=engineCapacity;
    }
    @Override
    public double calculateRentalPrice(int days){
        return days * 300;
    }
    
    @Override
    public void displayDetails() {
        super.displayDetails(); 
        System.out.println("engineCapacity"+engineCapacity);
    }

    @Override
    public String toString() {
        return super.toString() + "engine Capacity = " + engineCapacity ;
    }
        
}
