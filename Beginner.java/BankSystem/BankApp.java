import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        BankAccount account = new BankAccount(name, 0);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        double deposit = sc.nextDouble();
                        account.deposit(deposit);
                        System.out.println("Deposit successful!");
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double withdraw = sc.nextDouble();
                        account.withdraw(withdraw);
                        System.out.println("Withdrawal successful!");
                        break;

                    case 3:
                        System.out.println("Balance: " + account.getBalance());
                        break;

                    case 4:
                        System.out.println("Transactions:");
                        for (String t : account.getTransactionHistory()) {
                            System.out.println(t);
                        }
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 5);

        sc.close();
    }
}