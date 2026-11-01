import java.util.Scanner;
 public static double coneVolume(double dValue, double hValue) {
        double r = dValue / 2.0;
        return (1.0 / 3.0) * Math.PI * r * r * hValue;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter diamater: ");
        double diam = input.nextDouble();
        System.out.print("enter height: ");
        double height = input.nextDouble();
        double vol = coneVolume(diam, height);
        System.out.printf("volume: %.2f\n", vol);
        
    }
}
