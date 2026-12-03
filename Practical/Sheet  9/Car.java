/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication247;

/**
 *
 * @author Student
 */
public class Car extends Vehicle {
    
    private int numDoors;

    public Car(String brand , int numDoors) {
        super(brand);
        this.numDoors = numDoors;
        
    }
    public boolean equals(Object o){
        if (o instanceof Car){
            Car c = (Car) o;
            return this.brand.equals(c.brand) && this.numDoors == c.numDoors;
                
        }
        return false;
    }
    
//   public String getSpecs(){
//       return numDoors;
//   }

    public int getNumDoors() {
        return numDoors;
    }
    
}
