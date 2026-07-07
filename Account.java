public class Account {
    int accNo;
    String name;
    int pin;
    double balance;

    public Account(int accNo, String name, int pin, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }

    void deposit(double amt) { 
        balance += amt; 
    }

    boolean withdraw(double amt) {
        if(balance >= amt) { 
            balance -= amt; 
            return true; 
        }
        return false;
    }
}