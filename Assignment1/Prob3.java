import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        System.out.println("eNTER YOUR 3 NUMBERS");

        int a = input.nextInt();
        int b = input.nextInt();
        
        int c = input.nextInt();

        double average = (a + b + c) / 3;
        System.out.println(Math.round(average));
        System.out.printf("%.2f%n", average);
    }
}
