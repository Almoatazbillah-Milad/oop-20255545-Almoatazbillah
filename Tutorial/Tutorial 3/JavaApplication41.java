/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication41;

import java.util.Scanner;
public class JavaApplication41 {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your values");
        double diameter = input.nextDouble();
        double height = input.nextDouble();
        System.out.println(cylinderVolume(diameter,height));
        
        
        
        
        
    }
    



public static double cylinderVolume (double dValue , double hValue){

double pi = Math.PI;
double volume = 0;
double radius = dValue/2;
volume = radius * radius * hValue * pi;
return volume;


}

}