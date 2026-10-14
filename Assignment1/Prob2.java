import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter your tax or price idk ");

        final double TAX_RATE = 0.14;

        double price = input.nextDouble();
        System.out.println("Please Enter your quanity");
        int quantity = input.nextInt();

        double subtotal = price * quantity;
        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        System.out.printf("Subtotal = %.2f" , subtotal);
        System.out.printf("Tax = %.2f" , tax);
               
        System.out.printf("Total = %.2f" , total);
        

    }
}
