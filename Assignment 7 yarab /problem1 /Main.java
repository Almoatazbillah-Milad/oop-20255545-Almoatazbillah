import java.util.Scanner;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("length" + rect.getLength());
        System.out.println("Width : " + rect.getWidth());
        System.out.println("Area : " + rect.calculateArea());
        System.out.println("Is Square  : " + rect.isSquare());
    }
