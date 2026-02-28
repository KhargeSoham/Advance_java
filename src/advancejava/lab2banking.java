package advancejava;

import java.util.Scanner;

class InsufficientFundsException1 extends Exception {
    public InsufficientFundsException1(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: " + amount);
            System.out.println("New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException1 {
        if (amount > balance) {
            throw new InsufficientFundsException1(
                "Insufficient funds! You tried to withdraw " + amount +
                " but your balance is only " + balance
            );
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
            System.out.println("Remaining Balance: " + balance);
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Lab2Banking {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount myAccount = new BankAccount(1000.0);

        System.out.println("--- Welcome to Simple Bank ---");
        System.out.println("Current Balance: " + myAccount.getBalance());

        try {
            System.out.print("\nEnter amount to deposit: ");
            double depAmount = sc.nextDouble();
            myAccount.deposit(depAmount);

            System.out.print("\nEnter amount to withdraw: ");
            double withAmount = sc.nextDouble();
            myAccount.withdraw(withAmount);

        } catch (InsufficientFundsException1 e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: Invalid input entered.");
        } finally {
            System.out.println("\nFinal Account Balance: " + myAccount.getBalance());
            System.out.println("Thank you for using our banking application!");
            sc.close();
        }
    }
}
