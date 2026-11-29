/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication76;


public class Manager extends Employee {
    private String department;
    
    public Manager(String name , double salary , String department){
        super(name , salary);
        this.department = department;
        
    }

    public String getDepartment() {
        return department;
    }
    
    public void displayInfo(){
        super.displayInfo(); System.out.println("Department : " + department);
        
    }
    
}
