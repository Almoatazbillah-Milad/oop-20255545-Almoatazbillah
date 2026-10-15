import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.print("enter The 3 sides ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Not a valid triangle.");
        } else if (a >= b + c || b >= a + c || c >= a + b) {
            System.out.println("Not a valid triangle.");
        } else {
            if (a == b) {
                if (b == c) {
                    System.out.println("Equilateral");
                } else {
                    // a still equal b
                    System.out.println("Isosceles");
                }
            } else {
                if (a == c || b == c) {
                    
                    
                    System.out.println("Isosceles");
                } else {
                    System.out.println("Scalene");
                }
            }
        }
    }
}
