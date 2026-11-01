import java.util.Scanner;
public static double getDouble(Scanner s, String prompt) {
        System.out.print(prompt);
        return s.nextDouble();
    }

    public static double celsiusToFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double temp = getDouble(input, "enteer temperature in celsius  ");
        double fahr = celsiusToFahrenheit(temp);
        System.out.printf("fahrenheit ", fahr);
        
    }
}
