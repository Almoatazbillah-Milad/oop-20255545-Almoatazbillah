
package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;
public class Problem2 {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int choice;

        
        do {
            System.out.println("===== Vehicle Rental System =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Bike");
            System.out.println("3. Add Bus");
            System.out.println("4. Add Customer");
            System.out.println("5. List Vehicles");
            System.out.println("6. List Customers");
            System.out.println("7. Rent Vehicle");
            System.out.println("8. Return Vehicle");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1: {
                    System.out.print("Enter vehicle ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter model name: ");
                    String model = input.nextLine();

                    System.out.print("Enter price per day: ");
                    double price = input.nextDouble();

                    System.out.print("Enter number of seats: ");
                    int seats = input.nextInt();
                    input.nextLine();

                   
                    Car car = new Car(id, model, price, seats);
                    RentalManager.addVehicle(car);
                    break;
                }

                case 2: {
                    System.out.print("Enter vehicle ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter model name: ");
                    String model = input.nextLine();

                    System.out.print("Enter price per day: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    Bike bike = new Bike(id, model, price);
                    RentalManager.addVehicle(bike);
                    break;
                }

                case 3: {
                    System.out.print("Enter vehicle ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter model name: ");
                    String model = input.nextLine();

                    System.out.print("Enter price per day: ");
                    double price = input.nextDouble();

                    System.out.print("Enter bus capacity: ");
                    int capacity = input.nextInt();
                    input.nextLine();

                    Bus bus = new Bus(id, model, price, capacity);
                    RentalManager.addVehicle(bus);
                    break;
                }

                case 4: {
                    System.out.print("Enter customer ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter customer name: ");
                    String name = input.nextLine();

                    System.out.print("Enter phone number: ");
                    String phone = input.nextLine();

                    Customer customer = new Customer(id, name, phone);
                    RentalManager.addCustomer(customer);
                    break;
                }

                case 5:
                    RentalManager.listVehicles();
                    break;

                case 6:
                    RentalManager.listCustomers();
                    break;

                case 7: {
                    System.out.print("Enter vehicle ID: ");
                    String vehicleID = input.nextLine();

                    System.out.print("Enter customer ID: ");
                    String customerID = input.nextLine();

                    System.out.print("Enter number of days: ");
                    int days = input.nextInt();
                    input.nextLine();

                    RentalManager.rentVehicle(vehicleID, customerID, days);
                    break;
                }

                case 8: {
                    System.out.print("Enter vehicle ID: ");
                    String vehicleID = input.nextLine();

                    RentalManager.returnVehicle(vehicleID);
                    break;
                }

                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    break;

                default:
                    System.out.println("wrong or invalid");
            }

        } while (choice != 0); //zay q1


    }
        
    
}
