package advancejava;
class InsufficientFundsException extends Exception {
    private double balance;
    private double deficit;

    public InsufficientFundsException(double balance, double deficit) {
        super("Insufficient balance!");
        this.balance = balance;
        this.deficit = deficit;
    }

    public double getBalance() {
        return balance;
    }

    public double getDeficit() {
        return deficit;
    }
}

class bankaccount1 {
    private double balance;

    public bankaccount1(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            double deficit = amount - balance;
            throw new InsufficientFundsException(balance, deficit);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance: ₹" + balance);
        }
    }
}
public class BankingSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(22500);

        try {
            account.withdraw(10);
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Current Balance: ₹" + e.getBalance());
            System.out.println("Deficit Amount: ₹" + e.getDeficit());
        }
    }
}