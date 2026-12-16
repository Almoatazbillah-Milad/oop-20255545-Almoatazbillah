import java.util.Scanner;

public class JavaApplication2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter no. of columns in your array ");
        int n = input.nextInt();

        double[] values = new double[n];
        System.out.print("enter the array elements ");
        for (int i = 0; i < n; i++) {
            values[i] = input.nextDouble();
        }

        Location loc = new Location();
        loc.locateLargest(values);

        System.out.println("location of largest = " + loc.getMaxValue() + " at " + loc.getColumn() );
    }
}
