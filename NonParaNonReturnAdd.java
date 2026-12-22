import java.util.*;

class NonParaNonReturnAdd {
    // Non-parameterized (empty parentheses) and Non-Returnable (void)
    void add() {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int a = in.nextInt();

        System.out.print("Enter Second Number: ");
        int b = in.nextInt();

        System.out.println("Sum: " + (a + b));
        in.close();
    }
    public static void main(String[] args) {
        NonParaNonReturnAdd obj = new NonParaNonReturnAdd();
        // No arguments passed in, and no variable catching a return value
        obj.add();
    }
}
