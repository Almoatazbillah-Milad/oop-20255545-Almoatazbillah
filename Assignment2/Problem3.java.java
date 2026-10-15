
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number ");
        double num1 = input.nextDouble();

        System.out.print("Enter operator ");
        char oper = input.next().charAt(0);  // no input.nextChar()? 

        System.out.print("Enter second number ");
        double num2 = input.nextDouble();

        switch (oper) {
            case '+':
                System.out.println("Result= " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result= " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result= " + (num1 * num2));
                break;

            case '/':
                System.out.println("Result " + (num1 / num2));
                break;

        }
    }
}
