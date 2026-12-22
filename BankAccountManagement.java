//Program 3: Bank Account ManagementCreate an abstract class BankAccount with abstract methods deposit() and withdraw(). Implement these methods in SavingsAccount.


abstract class BankAccounti {
    double balance = 5000;

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Balance = " + balance);
    }
}

class SavingsAccount extends BankAccounti {

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class BankAccountManagement {
    public static void main(String args[]) {
        SavingsAccount s = new SavingsAccount();

        s.deposit(2000);
        s.withdraw(1500);
        s.displayBalance();
    }
}