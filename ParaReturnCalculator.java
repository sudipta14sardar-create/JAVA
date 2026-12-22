import java.util.*;
class ParaReturnCalculator{
    int paracalculator(int a, int b){
        Scanner in= new Scanner(System.in);
        System.out.println("==CALCULATOR MENU==");
        System.out.println("1.ADD");
        System.out.println("2.SUBSTRACT");
        System.out.println("3.MULTIPLY");
        System.out.println("4.DIVIDE");
        System.out.print("Enter Choice:");
        int c=in.nextInt();
        switch(c){
            case 1: return a+b;
            case 2: return a-b;
            case 3:return a*b;
            case 4:
                if (b == 0) {
                    System.out.println("NOT DIVISIBLE!");
                    return 0; 
                } else {
                    System.out.println("Remainder: " + (a % b));
                    return (a / b);
                }
            default:
                System.out.println("Invalid Choice!");
                return 0;   
        }
    } public static void main(String[] args) {
     Scanner in=new Scanner(System.in);
     ParaReturnCalculator obj= new ParaReturnCalculator();
     System.out.print("Enter a number:");
     int n=in.nextInt();
     System.out.print("Enter a number:");
     int m=in.nextInt();
     int r=obj.paracalculator(n,m);
     System.out.print("Result:"+r);
    }
}