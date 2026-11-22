/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication28;

/**
 *
 * @author STUDENT
 */
public class Manager extends Employee {
    
    private String department;
    private double allowance;
    
    public Manager(String name , int ID , double salary , String department , double allowance){
        super(name , ID , salary);
        this.department = department;
        this.allowance = allowance;
       
            
        
        
    }
   public double CalculateBonus(){
       return getSalary() * 0.90;
       
   }
   public void displayInfo(){
       super.displayInfo(); System.out.print(" " +department + " " + allowance );
       
       
   } 
    public String toString(){
        return super.toString() + " " + department + " " + allowance;
        
    }
}
