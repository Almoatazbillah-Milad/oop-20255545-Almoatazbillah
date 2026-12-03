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
public class JavaApplication248 {
    public static void processEmployee(Employee emp){
        
        if(emp instanceof Manager){
            Employee m1 = (Manager) emp;
            m1.getDetails();
            
        }
        
        if(emp instanceof Developer){
            Employee d1 = (Developer) emp;
           
            
        
    }
        
         System.out.println(emp.getDetails());
        System.out.println(emp.calculatePay());
        
    }
   
    public static void main(String[] args) {
       Employee e1 = new Developer("yo" , 2000 , "Java");
       Employee e2 = new Developer("yo" , 2000 , "Java");
       Employee e3 = new Developer("yo" , 2001 , "Java");
       
        processEmployee(e3);
       
       System.out.println(e1.equals(e2));
       System.out.println(e2.equals(e3));
       
    }
    
 
   
   
    
   
   
    
}
