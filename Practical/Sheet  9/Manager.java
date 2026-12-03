/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication248;

/**
 *
 * @author Student
 */
public class Manager extends Employee {
    
    private String department;
    private double  bonus;

    public Manager(String name , double baseSalary , String department , double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    public double calculatePay(){
        return baseSalary;
        
    }

    public String getDepartment() {
        return department;
    }
    
    public String getDetails(){
        super.getDetails();
        return super.getDetails() + department + bonus;
    }
    
}
