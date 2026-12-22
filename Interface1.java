import java.util.*;

interface BankAccount {
    void deposit();
    void withdraw();
}

class Account implements BankAccount {

    double balance = 5000;

    Scanner sc = new Scanner(System.in);

    public void deposit() {

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        balance = balance + amount;

        System.out.println("Amount deposited successfully");
        System.out.println("Current Balance: " + balance);
    }

    public void withdraw() {

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if(amount <= balance) {
            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Current Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
}

class interface1 {
    public static void main(String[] args) {

        Account obj = new Account();

        obj.deposit();
        obj.withdraw();
    }
}