class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Parameterized Constructor
    BankAccount(int number, String name, double balance) {
        accountNumber = number;
        accountHolderName = name;
        this.balance = balance;
    }

    // Deposit Money
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw Money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
        }
    }

    // Check Balance
    void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    // Display Account Details
    void displayDetails() {
        System.out.println("------------------------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        checkBalance();
        System.out.println("------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, "Rahul", 10000);
        BankAccount a2 = new BankAccount(1002, "Aman", 15000);

        System.out.println("==============================");
        System.out.println("          NOVA BANK");
        System.out.println("  Account Management System");
        System.out.println("==============================");

        System.out.println("\nACCOUNT 1 TRANSACTIONS");
        a1.deposit(5000);
        a1.withdraw(2000);
        a1.displayDetails();

        System.out.println("\nACCOUNT 2 TRANSACTIONS");
        a2.deposit(3000);
        a2.withdraw(1000);
        a2.withdraw(20000);
        a2.displayDetails();

        System.out.println("\nThank you for banking with us!");
    }
}
