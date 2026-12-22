import java.util.*;
class ParaNonReturnAdd {
    void Add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ParaNonReturnAdd obj = new ParaNonReturnAdd();

        System.out.print("Enter First Number: ");
        int a = in.nextInt();     

        System.out.print("Enter Second Number: ");
        int b = in.nextInt();

        obj.Add(a, b);

        in.close();
    }
} 
