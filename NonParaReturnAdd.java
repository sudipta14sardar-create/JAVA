import java.util.Scanner;

class NonParaReturnAdd {
    // Non-parameterized (empty parentheses) and returnable (returns int)
    int add() {
        Scanner in = new Scanner(System.in);      
        System.out.print("Enter First Number: ");
        int a = in.nextInt();     
        System.out.print("Enter Second Number: ");
        int b = in.nextInt();
        return a + b;
    }
    public static void main(String[] args) {
        NonParaReturnAdd obj = new NonParaReturnAdd();
        
        // Called with no arguments, stores the returned value
        int r = obj.add(); 
        System.out.println("SUM: " + r);
    }
}
