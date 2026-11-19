import java.util.Scanner;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] nums = new int[6];

        System.out.print("enter 6 numbrs ");
        for (int i = 0; i < 6; i++) {
            nums[i] = input.nextInt();
        }

        System.out.print("reverse ");
        for (int i = nums.length - 1; i >= 0; i--) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        int evenSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                evenSum += nums[i];
            }
        }
        System.out.println("sum of even numbers " + evenSum);

        int greaterCount = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[0]) {
                greaterCount++;
            }
        }
        System.out.println("greater than the first number " + greaterCount);

    }

