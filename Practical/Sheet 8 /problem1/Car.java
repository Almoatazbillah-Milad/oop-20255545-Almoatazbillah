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
public class Car extends Vehicle {
    private int numberOfdoors;
    
    public Car(String brand, String model, int year , int numberOfdoors) {
        super(brand, model, year);
        this.numberOfdoors = numberOfdoors;
    }
    @Override
    public double calculateRentalPrice(int days){
        return 700 * days;    
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("numberOfDoors : "+numberOfdoors);              
    }
    @Override
    public String toString() {
        return "number Of Doors = " + numberOfdoors ;
    }
    
}
