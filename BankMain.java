import java.util.*;
import java.io.*;

public class BankMain {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();
    static ArrayList<Transaction> transactions = new ArrayList<>();
    static int accCounter = 1001;
    static int transCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Simple Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: transfer(); break;
                case 5: viewTransactions(); break;
                case 6: 
                    System.out.println("Thank you for using our Bank!");
                    System.exit(0);
                default: System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Set PIN: ");
        int pin = sc.nextInt();
        System.out.print("Initial Deposit: ");
        double bal = sc.nextDouble();

        Account acc = new Account(accCounter++, name, pin, bal);
        accounts.add(acc);
        addTransaction(acc.accNo, "CREATE", bal);
        System.out.println("Account Created Successfully!");
        System.out.println("Your Account Number: " + acc.accNo);
    }

    static void deposit() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account a = findAccount(accNo);
        if (a != null && verifyPin(a)) {
            System.out.print("Enter Amount to Deposit: ");
            double amt = sc.nextDouble();
            a.deposit(amt);
            addTransaction(accNo, "DEPOSIT", amt);
            System.out.println("Deposited Successfully! New Balance: " + a.balance);
        } else {
            System.out.println("Account Not Found or Wrong PIN");
        }
    }

    static void withdraw() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account a = findAccount(accNo);
        if (a != null && verifyPin(a)) {
            System.out.print("Enter Amount to Withdraw: ");
            double amt = sc.nextDouble();
            if (a.withdraw(amt)) {
                addTransaction(accNo, "WITHDRAW", amt);
                System.out.println("Withdrawn Successfully! New Balance: " + a.balance);
            } else {
                System.out.println("Insufficient Balance!");
            }
        } else {
            System.out.println("Account Not Found or Wrong PIN");
        }
    }

    static void transfer() {
        System.out.print("Enter From Account Number: ");
        int from = sc.nextInt();
        System.out.print("Enter To Account Number: ");
        int to = sc.nextInt();
        Account a1 = findAccount(from);
        Account a2 = findAccount(to);
        
        if (a1 != null && a2 != null && verifyPin(a1)) {
            System.out.print("Enter Amount to Transfer: ");
            double amt = sc.nextDouble();
            if (a1.withdraw(amt)) {
                a2.deposit(amt);
                addTransaction(from, "TRANSFER_OUT", amt);
                addTransaction(to, "TRANSFER_IN", amt);
                System.out.println("Transferred Successfully!");
            } else {
                System.out.println("Insufficient Balance!");
            }
        } else {
            System.out.println("Account Not Found or Wrong PIN");
        }
    }

    static void viewTransactions() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        System.out.println("\n--- Transaction History ---");
        boolean found = false;
        for (Transaction t : transactions) {
            if (t.accNo == accNo) {
                System.out.println("ID: " + t.transId + " | " + t.type + " | Amount: " + t.amount + " | Date: " + t.dateTime);
                found = true;
            }
        }
        if(!found) System.out.println("No transactions found for this account.");
    }

    static Account findAccount(int accNo) {
        for (Account a : accounts) {
            if (a.accNo == accNo) return a;
        }
        return null;
    }

    static boolean verifyPin(Account a) {
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        return a.pin == pin;
    }

    static void addTransaction(int accNo, String type, double amount) {
        transactions.add(new Transaction(transCounter++, accNo, type, amount, new Date()));
    }
}
