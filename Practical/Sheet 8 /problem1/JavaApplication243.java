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
public class JavaApplication243 {


    public static void main(String[] args) {
       Car car = new Car("Jac" , "x70" , 2026 , 4);
       Motorcycle moto = new Motorcycle("aa" , "22" , 2020 , 3);
      moto.displayDetails();
      car.displayDetails();
        System.out.println(moto.calculateRentalPrice(3));
        System.out.println(car.calculateRentalPrice(3));
        
        System.out.println(moto.calculateRentalPrice(3, 40));
        System.out.println(car.calculateRentalPrice(3, 40));
        
    }
    
}
