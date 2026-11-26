/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication243;


public class Vehicle {
    private String brand;
    private String model;
    private int year;
    
    public Vehicle(String brand , String model , int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }
    
    public double calculateRentalPrice(int days){
        return 500 * days;
    }
    public double calculateRentalPrice(int days, double discount){
        double total = calculateRentalPrice(days);
        return total - (total*discount / 100);
    }
    public void displayDetails(){
        System.out.println("brand : "+brand + " | " + "model : "+model + " | " + "Year : " + year);

    }
//    String toString()
    
    
    
    
    
}
