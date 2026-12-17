/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem2;

/**
 *
 * @author Lenovo
 */
public class Problem2 {

    public static void main(String[] args) {
       
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle("Blue" , 4 );
        shapes[1] = new Rectangle("Red" , 5 , 5);
        
        shapes[1].displayInfo();
        shapes[0].displayInfo();
    }
}
