public class JavaApplication2 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", 1000);
        account.deposit(500);
        account.withdraw(300);

        System.out.println("Acc Number: " + account.getAccountNumber());
        System.out.println("Final balance: " + account.getBalance());
    }
}
