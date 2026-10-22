


import java.util.Scanner;




 
    public static void main(String[] args) {
     System.out.println("Enter your numbers");
     
     System.out.println("Circle " + computeArea(5));
     System.out.println("Rectangle " + computeArea(4 , 6));
     System.out.println("Triangle " + computeArea(4 , 6 , true));
        
        
    }
    
    public static double  computeArea(double radius){
        
        double area = Math.PI*radius*radius;
        return area;
    }
    
    public static double  computeArea(double length , double width){
        
        double area = length * width;
        
        return area;
    }
    
    public static double  computeArea(double base , double height, boolean IsTriangle){
        
        double area = 0.5 * base * height;
        
        return area;
    }

