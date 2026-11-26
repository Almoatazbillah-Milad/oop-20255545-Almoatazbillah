import java.util.Scanner;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter the number of elements ");
        int n = input.nextInt();

        float[] values = new float[n];
        System.out.print("enter the array elements ");
        for (int i = 0; i < n; i++) {
            values[i] = input.nextFloat();
        }

        ArrayStatistics stats = new ArrayStatistics();
        stats.findMaxMin(values);

        System.out.println("Maximum value: " + stats.getMaxValue());
        System.out.println("Minimum value: " + stats.getMinValue());
    }
