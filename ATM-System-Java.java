package atm;

import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double balance = 0.0;
        String option = "";

        System.out.println("=== ATM MACHINE ===");
        System.out.println("Select the desired option: ");
        System.out.println("Type 'DEPOSIT', 'WITHDRAW', or 'EXIT'");

        while (!option.equalsIgnoreCase("exit")) {

            System.out.println("What would you like to do today?");
            option = input.nextLine().toLowerCase();

            if (option.equals("deposit")) {

                System.out.println("Enter the amount to deposit: ");
                double amount = input.nextDouble();
                input.nextLine(); // clear buffer

                if (amount > 0) {
                    balance += amount; // balance = balance + amount
                    System.out.println("Deposit successful. Current balance: " + balance);
                } else {
                    System.out.println("Invalid amount! It must be greater than 0.");
                }

            } else if (option.equals("withdraw")) {

                System.out.println("Enter the amount to withdraw: ");
                double amount = input.nextDouble();
                input.nextLine(); // clear buffer

                if (amount <= 0) {
                    System.out.println("Invalid amount! Please try again.");
                } else if (amount > balance) {
                    System.out.println("Insufficient funds!");
                } else {
                    balance -= amount; // balance = balance - amount
                    System.out.println("Withdrawal successful. Current balance: " + balance);
                }

            } else if (option.equals("exit")) {

                System.out.println("Session ended. Your final balance is: $" + balance);

            } else {

                System.out.println("Invalid option. Please type 'DEPOSIT', 'WITHDRAW', or 'EXIT'");
            }
        }
    }
}
