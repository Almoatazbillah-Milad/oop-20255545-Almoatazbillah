


import java.util.Scanner;




 
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.println("Enter your 4 points in order ");
      double x1 = input.nextInt();
      double y1 = input.nextInt();
      double x2 = input.nextInt();
      double y2 = input.nextInt();
      
      double distance = calculateDistance(x1 , y1 , x2 , y2);
      System.out.println(distance);
        
    }
    
    
    
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt((Math.pow(x2 - x1, 2)) + Math.pow(y2 - y1, 2));
    }

