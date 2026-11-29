



package javaapplication76;


public class JavaApplication76 {


    public static void main(String[] args) {

        Employee m1 = new Manager("Ahmed " , 200 , "HR");
        
        m1.displayInfo();
        
        if(m1 instanceof Manager){
            Manager m2  = (Manager) m1;
            System.out.println(m2.getDepartment());
        }
        
        
    }
    
}
