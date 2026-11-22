/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication28;


public class Employee {
    
    private String name;
    private int ID;
    private double salary;
    
    public Employee(String name , int ID , double salary){
        
        this.name = name ;
        this.ID = ID;
        this.salary = salary;
              
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public double getSalary() {
        return salary;
    }
    
    public double CalculateBonus(){
        return salary * 0.10;
    }
    
    public double CalculateBonus(double percentage){
        return salary * percentage / 100;
        
    }
    public void displayInfo(){
        System.out.println(name + " " + ID + " " + salary );
    }
    
    public String toString(){
        return name + " " + ID + " " + salary ;
        
    }
            
    
    
    
}
