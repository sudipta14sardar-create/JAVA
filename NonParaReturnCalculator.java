import java.util.*;
class NonParaReturnCalculator{
    int NonParaCalc(){
        Scanner in= new Scanner(System.in);
        System.out.print("Enter First Number:");
        int x=in.nextInt();
        System.out.print("Enter Second Number:");
        int y=in.nextInt();
        System.out.println("==CALCULATOR MENU==");
        System.out.println("1.ADD");
        System.out.println("2.SUBSTRACT");
        System.out.println("3.MULTIPLY");
        System.out.println("4.DIVIDE");
        System.out.print("Enter Choice:");
        int c=in.nextInt();
        switch(c){
            case 1:
                return x+y;
            case 2:
                return x-y;
            case 3:
                return x*y;
           case 4:
                if (y == 0) {
                    System.out.println("NOT DIVISIBLE!");
                    return 0; 
                } else {
                    System.out.println("Remainder: " + (x % y));
                    return (x / y);
                }
            default:
                System.out.println("Invalid Choice!");
                return 0;           
        }  
    } public static void main(String[] args){
        NonParaReturnCalculator obj= new NonParaReturnCalculator();
        int r=obj.NonParaCalc();
        System.out.println("RESULT:"+r);
    }
}