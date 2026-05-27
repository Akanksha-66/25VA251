abstract class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: ₹" + amount);
    }

    public abstract double calculateInterest();

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: ₹" + balance);
    }
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    public double calculateInterest() {
        return getBalance() * 0.05;
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    public double calculateInterest() {
        return getBalance() * 0.02;
    }
}

public class exp10 {
    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, "Rahul", 10000);
        CurrentAccount c1 = new CurrentAccount(102, "Priya", 20000);

        System.out.println("=== Savings Account ===");
        s1.deposit(5000);
        s1.displayDetails();
        System.out.println("Interest: ₹" + s1.calculateInterest());

        System.out.println("\n=== Current Account ===");
        c1.deposit(3000);
        c1.displayDetails();
        System.out.println("Interest: ₹" + c1.calculateInterest());
    }
}