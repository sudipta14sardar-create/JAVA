import java.util.*;
class ParaReturnAutomorphic{
    int auto(int n){
         int m=n*n;
         if(n%10==m%10){
            return 1;
         }else{
            return 0;
         }
    }public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        ParaReturnAutomorphic obj= new ParaReturnAutomorphic();
        System.out.print("Enter A Number:");
        int a=in.nextInt();
        int r=obj.auto(a);
        if(r==1){
            System.out.println("YES!");
        }else{
            System.out.println("NO!");
        }

    }
}