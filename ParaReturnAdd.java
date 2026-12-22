import java.util.*;
class ParaReturnAdd{
    int add(int a, int b){
        return a+b;
    }public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        ParaReturnAdd obj= new ParaReturnAdd();
        System.out.print("Enter First Number:");
        int a=in.nextInt();
        System.out.print("Enter First Number:");
        int b=in.nextInt();
        int r=obj.add(a, b);
        System.out.print("SUM:"+r);
    }
}