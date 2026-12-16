import java.util.Scanner;

public class JavaApplication1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter acc number ");
        String accNum = input.nextLine();

        System.out.print("acc holder name : ");
        String holder = input.nextLine();

        System.out.print("intitial balance ");
        double initialBalance = input.nextDouble();

        BankAccount account = new BankAccount(accNum, holder, initialBalance);

        System.out.print("deposit how much ");
        double depositAmount = input.nextDouble();
        account.deposit(depositAmount);

        System.out.print("amount to withdraw ");
        double withdrawAmount = input.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println("details below ");
        System.out.println("acc number " + account.getAccountNumber());
        System.out.println("Account Holder name " + account.getAccountHolder());
        System.out.println(" Balance : " + account.getBalance());
    }
}
