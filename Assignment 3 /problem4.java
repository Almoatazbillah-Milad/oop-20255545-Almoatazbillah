import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int sum = 0;
        int count = 0;

        number = input.nextInt();

        while (number != 0) {
            if (number > largest) {
                largest = number;
            }

            if (number < smallest) {
                smallest = number;
            }

            sum += number;
            count++;

            number = input.nextInt();
        }

       
            System.out.println("larest = " + largest);
            System.out.println("smallest = " + smallest);
            System.out.println("avrge = " + sum / count);
         
           
        
    }
}
