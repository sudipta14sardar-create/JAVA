 import java.util.*;
 class NonParaNonReturnCalculator{
    void calc(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int a = in.nextInt();
        System.out.print("Enter Second Number: ");
        int b = in.nextInt();
        System.out.println("==CALCULATOR MENU==");
        System.out.println("1.ADD");
        System.out.println("2.SUBSTRACT");
        System.out.println("3.MULTIPLY");
        System.out.println("4.DIVIDE");
        System.out.print("Enter Choice:");
        int c=in.nextInt();
        switch(c){
            case 1:
                System.out.println("SUM:"+(a+b));
                break;
            case 2:
                System.out.println("DIFFERENCE:"+(a-b));
                break;
            case 3:
                System.out.println("PRODUCT:"+(a*b));
                break;
           case 4:
                if (b == 0) {
                    System.out.println("NOT DIVISIBLE!");
                } else {
                    System.out.println("QUOTIENT:"+(a/b));
                    System.out.println("Remainder: " + (a % b));
                }
                break;
            default:
                System.out.println("Invalid Choice!");
        }
    } public static void main(String[] args) {
        NonParaNonReturnCalculator obj= new NonParaNonReturnCalculator();
        obj.calc();
    }
 }