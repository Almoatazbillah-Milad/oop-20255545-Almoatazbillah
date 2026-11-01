import java.util.Scanner;
    public static String maskEmail(String email) {
        email = email.trim();
        int atIndex = email.indexOf('@');
        if (atIndex == -1) {
            return "invalid email";
        }

        String user = email.substring(0, atIndex);
        String domain = email.substring(atIndex + 1).toLowerCase();

        if (user.length() <= 2) {
            return user + "@" + domain;
        }

        String maskedUser = user.substring(0, 2);
        for (int i = 2; i < user.length(); i++) {
            maskedUser += "*";
        }

        return maskedUser + "@" + domain;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter emaill: ");
        String em = input.nextLine();
        System.out.println("output: " + maskEmail(em));
        input.close();
    }
}
