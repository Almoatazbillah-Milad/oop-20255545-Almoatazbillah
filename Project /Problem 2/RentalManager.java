/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class RentalManager {
     
    private static Vehicle[] vehicles = new Vehicle[100];
    private static Customer[] customers = new Customer[100];

    
    private static int vehicleCount = 0;
    private static int customerCount = 0;

    
    private static int totalRentals = 0;

    public static void addVehicle(Vehicle v) {

        if (vehicleCount >= vehicles.length) {
            System.out.println("Vehicle limit reached!   ");
            return;
        }

        
        if (searchVehicleByID(v.vehicleID) != null) {
            System.out.println("Vehicle ID already exists!");
            return;
        }

        vehicles[vehicleCount] = v;
        vehicleCount++;

        System.out.println("Vehicle added successfully!");
    }

    public static void addCustomer(Customer c) {

        if (customerCount >= customers.length) {
            System.out.println("Customer limit reached.");
            return;
        }

      
        if (searchCustomerByID(c.getCustomerID()) != null) {
            System.out.println("Customer ID already exists!");
            return;
        }

        customers[customerCount] = c;
        customerCount++;

        System.out.println("customer added successfully!");
    }

    public static Vehicle searchVehicleByID(String id) {

        
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].vehicleID.equals(id)) {
                return vehicles[i];
            }
        }

        return null;
    }

    public static Customer searchCustomerByID(String id) {

        
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerID().equals(id)) {
                return customers[i];
            }
        }

        return null;
    }

    public static void listVehicles() {

        if (vehicleCount == 0) {
            System.out.println("No vehicles available!");
            return;
        }

        
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
            System.out.println("--------------------");
        }
    }

    public static void listCustomers() {

        if (customerCount == 0) {
            System.out.println("no customers available!");
            return;
        }

        
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
            System.out.println("--------------------");
        }
    }

    public static void rentVehicle(String vehicleID, String customerID, int days) {

        
        Vehicle vehicle = searchVehicleByID(vehicleID);
        Customer customer = searchCustomerByID(customerID);

        if (vehicle == null) {
            System.out.println("Vehicle not found");
            return;
        }

        if (customer == null) {
            System.out.println("customer doesnt exitst or not found");
            return;
        }

        if (days <= 0) {
            System.out.println("number of days must be greater than zero");
            return;
        }

        if (vehicle.isRented()) {
            System.out.println("vehicle is already rented ");
            return;
        }

        
        vehicle.rent(days, customer);

        
        totalRentals++;
    }

    public static void returnVehicle(String vehicleID) {

        Vehicle vehicle = searchVehicleByID(vehicleID);

        if (vehicle == null) {
            System.out.println("vehicle not found ");
            return;
        }

        vehicle.returnVehicle();
    }
}
