import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 100;
        int choice = 0;
        boolean isRunning = true;

        System.out.println("***************************************");
        System.out.println("Welcome to the Bankest Bank of all Time");
        System.out.println("***************************************");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Show your balance");
        System.out.println("4. Exit");
        System.out.println("***************************************");

        while (isRunning) {
            // Moved inside the loop so it re-prints every cycle
            System.out.print("What would you like to do? \n");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid choice. Enter again:");
                sc.next();
            }

            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    balance += doDeposit(sc, balance);
                }
                case 2 -> {
                    balance -= doWithdraw(sc, balance);
                }
                case 3 -> showBalance(balance);
                case 4 -> {
                    System.out.println("Thank you for banking with us!");
                    isRunning = false;
                }
                default -> System.out.println("Invalid choice. Enter again: ");
            }
        }

        sc.close();
    }

    static double doDeposit(Scanner sc, double balance) {
        System.out.println("Enter the amount you would like to deposit: ");
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid amount. Please enter a valid number:");
            sc.next();
        }

        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount. Cannot be negative.");
            return 0;
        }
        else {
            System.out.println("Successful deposit!");
            return amount;
        }
    }

    static double doWithdraw(Scanner sc, double balance) {
        System.out.println("Enter the amount you would like to withdraw: ");

        while (!sc.hasNextDouble()) {
            System.out.println("Invalid amount. Please enter a valid number:");
            sc.next();
        }

        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount. Cannot be negative.");
            return 0;
        }
        else if (amount > balance) {
            System.out.printf("Insufficient funds! You have $%.2f.\n", balance);
            return 0;
        }
        else {
            System.out.println("Successful withdrawal!");
            return amount;
        }
    }

    static void showBalance(double balance) {
        System.out.println("*******************");
        System.out.printf("$%.2f\n", balance);
        System.out.println("*******************");
    }
}