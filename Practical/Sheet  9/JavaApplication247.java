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
public class JavaApplication247 {

    
    public static void main(String[] args) {
        
       Vehicle v1 = new Car("BMW" , 4);
       Vehicle v2 = new Car("BWM" , 3);
       Vehicle b1 = new Bicycle("B1" , true);
       
        System.out.println(v1.equals(v2));
        System.out.println(v1.equals(b1));
        
        
    }
    
}
