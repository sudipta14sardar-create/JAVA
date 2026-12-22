import java.util.*;
class ParaNonReturnCalculator{
    void nonreturn(int a,int b){
        Scanner in = new Scanner(System.in);
        System.out.println("==CALCULATOR MENU==");
        System.out.println("1.ADD");
        System.out.println("2.SUBSTRACT");
        System.out.println("3.MULTIPLY");
        System.out.println("4.DIVIDE");
        System.out.print("Enter Choice:");
        int c=in.nextInt();
        switch(c){
            case 1:System.out.println("Sum: " + (a + b));
                break;
            case 2:System.out.println("Difference: " + (a - b));
                break;
            case 3:System.out.println("Product: " + (a * b));
                break;
            case 4:
                if (b == 0) {
                    System.out.println("NOT DIVISIBLE!"); 
                    break;
                } else {
                    System.out.println("Remainder: " + (a % b));
                    System.out.println("Quotient:" + (a / b));
                    break;
                }
            default:
                System.out.println("Invalid Choice!"); 
                break;  
        }
    }public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ParaNonReturnCalculator obj= new ParaNonReturnCalculator();
        System.out.print("Enter A Number:");
        int n=in.nextInt();
        System.out.print("Enter A Number:");
        int m=in.nextInt();  
        obj.nonreturn(m, n);
    }
}