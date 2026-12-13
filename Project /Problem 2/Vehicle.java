
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public abstract class Vehicle implements Rentable {
    
   
    protected String vehicleID;
    protected String modelName;
    protected double baseRentalPricePerDay;
    protected boolean rentalStatus;
    protected Customer customerCurrentlyRenting;

    public Vehicle(String vehicleID, String modelName, double baseRentalPricePerDay) {
        this.vehicleID = vehicleID;
        this.modelName = modelName;
        this.baseRentalPricePerDay = baseRentalPricePerDay;

      
        rentalStatus = false;
        customerCurrentlyRenting = null;
    }

    public boolean isRented() {
        return rentalStatus;
    }

    public void setRented(boolean rented) {
        rentalStatus = rented;
    }

    public Customer getRentedBy() {
        return customerCurrentlyRenting;
    }

   
    public abstract double calculatePrice(int days);

    @Override
    public void rent(int days, Customer c) {

        if (rentalStatus) {
            System.out.println("Vehicle is already rented ");
            return;
        }

        
        rentalStatus = true;
        customerCurrentlyRenting = c;

        System.out.println("Vehicle rented successfully ");
        System.out.println("Rental price: " + calculatePrice(days));
    }

    @Override
    public void returnVehicle() {

        if (!rentalStatus) {
            System.out.println("Vehicle is not currently rented ");
            return;
        }

       
        rentalStatus = false;
        customerCurrentlyRenting = null;

        System.out.println("Vehicle returned successfully to" + customerCurrentlyRenting);
    }

    @Override
    public String toString() {
        return "Vehicle ID : " + vehicleID + " | Model: " + modelName + " | Price per day: " + baseRentalPricePerDay + " | Rental Status: " + (rentalStatus ? " Rented" : " Available");
    }
    
}
