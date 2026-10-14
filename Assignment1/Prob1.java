import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
		System.out.print("Enter your radius pls ");
		 double r = input.nextDouble();
		double area = Math.PI * Math.pow(r, 2);
        double circ = 2 * Math.PI * r;

         System.out.printf("Area = %.2f", area);
        System.out.println();
        System.out.printf("Circumference = %.2f", circ);

	}
}
