import java.util.*;
interface kbank{
    void depositmoney();
    void withdrawmoney();
    void checkbalance();
}interface kLoanOperations{
    void applyloan();
    void  calculateinterest();
}interface RewardPoints{
    void points();
}
class kCustomer implements kbank, kLoanOperations{

    protected String name;
    protected int accountNumber;
    protected double balance;
    protected double loanPrincipal;
    protected double loanRate;
    protected double loanTime;
    protected int points;

    kCustomer(String name, int accountNumber, double balance,double loanPrincipal, double loanRate, double loanTime){
            this.name=name; 
            this.accountNumber=accountNumber;
            this.balance=balance;
            this.loanPrincipal = loanPrincipal;
            this.loanRate = loanRate;
            this.loanTime = loanTime;
    }public void displayDetails(){
        System.out.println("===BANK MENU===");
        System.out.println("1.Deposit Money");
        System.out.println("2.Withraw Money");
        System.out.println("3.Check Balance");
        System.out.println("4.Apply for Loan");
        System.out.println("5.Calculate Interest");
        System.out.println("6.Exit");
    }public void depositmoney(){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Amount:");
        double amount=in.nextDouble();
        if(amount>0){
            balance += amount;
            System.out.println("Balance:"+balance);
        }else{
            System.out.println("Error!");
        }
    }public void withdrawmoney(){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Amount to Withdraw:");
        double wAmount=in.nextDouble();
        if(wAmount<=0){
            System.out.println("ERROR!!!");
        }else if(wAmount>balance){
            System.out.println("Insufficient Balance!");
        }else{
            balance -= wAmount;
            System.out.println("Remaining Balance:"+balance);
        }
    }public void checkbalance(){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter PIN:");
        int pn=in.nextInt();
        if(pn==8080){
            System.out.println("BALANCE:"+balance);
        }else{
            System.out.println("WRONG PIN!");
        }
    }public void applyloan(){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter Name:");
        name=in.nextLine();
        System.out.print("Enter Principle:");
        loanPrincipal=in.nextDouble();
        System.out.print("Enter Rate:");
        loanRate=in.nextDouble();
        System.out.print("Enter Time:");
        loanTime=in.nextDouble();
        System.out.println("Loan Applied!");
    }public void calculateinterest(){
        if(loanPrincipal<=0){
            System.out.print("ERROR!!!");
            return;
        }
        double interest=(loanPrincipal * loanRate * loanTime) / 100;
        System.out.println("Calculated Interest:"+interest);
    }
}class PremiumCustomer extends kCustomer implements RewardPoints{
    private int points;
    PremiumCustomer(String name, int accountNumber, double balance, int points) {
        super(name, accountNumber, balance, 0, 0, 0);
        this.points = points;
    }
    public void depositmoney() {
        double before = balance;
        super.depositmoney();
        if (balance > before) {
            points += 10;
            System.out.println("Earned 10 reward points! Total: " + points);
        }
    }
    public void points() {
        System.out.println("Total Reward Points: " + points);
    }
}public class InterfaceBankSpecial{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = in.nextLine();
        System.out.print("Enter Account Number: ");
        int accNo = in.nextInt();
        System.out.print("Enter Initial Balance: ");
        double balance = in.nextDouble();
        System.out.print("Account Type (1 = Regular, 2 = Premium): ");
        int type = in.nextInt();

        kCustomer customer = (type == 2)
                ? new PremiumCustomer(name, accNo, balance, 100)
                : new kCustomer(name, accNo, balance, 0, 0, 0);
        int choice;
        do {
            customer.displayDetails();
            System.out.print("Choose an option: ");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> customer.depositmoney();
                case 2 -> customer.withdrawmoney();
                case 3 -> customer.checkbalance();
                case 4 -> customer.applyloan();
                case 5 -> customer.calculateinterest();
                case 6 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 6);

        if (customer instanceof PremiumCustomer pc) {
            pc.points();
        }
    }
}   