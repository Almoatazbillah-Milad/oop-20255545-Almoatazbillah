/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication248;


public class Developer extends Employee {
    
        private String programmingLanguage;

    public Developer(String name , double baseSalary , String programmingLanguage) {
        super(name , baseSalary);
        this.programmingLanguage = programmingLanguage;
    }
        
        public double calculatePay(){
            return baseSalary;
            
        }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }
        
        public boolean equals(Object o){
            if( o instanceof Developer){
                Developer D1 = (Developer) o;
                return this.name.equals(D1.name) && this.baseSalary == D1.baseSalary && this.programmingLanguage.equals(D1.programmingLanguage);
            }
            return false;
        }
        
        public String getDetails(){
            return super.getDetails()  + programmingLanguage;
        }
    
}
