/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication28;



import java.util.Scanner;
public class JavaApplication28 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Employee e1 = new Employee("Ana" ,2867 , 9000 );
        System.out.println(e1.CalculateBonus());
        System.out.println(e1.CalculateBonus(30));
        System.out.println(e1.getID() + " " + e1.getSalary() +  " "  + e1.getName());
        e1.setID(2800);
        e1.setName("NotAna");
        e1.setSalary(5000);
        System.out.println(e1.getID() + " " + e1.getSalary() +  " "  + e1.getName());
        e1.displayInfo();
        System.out.println(e1);
        
        Manager m1 = new Manager("Ana" , 1200 , 19000 , "HR" , 5000);
        System.out.println(m1.CalculateBonus());
        System.out.println(m1);
        m1.displayInfo();
            
            
        
        
    }
    
}
