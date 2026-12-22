import java.util.*;
class NonParaReturnAutomorphic{
    int morphic(){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter A number:");
        int a=in.nextInt();
        int m=a*a;
         if(a%10==m%10){
            return 1;
         }else{
            return 0;
         }
    }public static void main(String[] args) {
        NonParaReturnAutomorphic obj = new NonParaReturnAutomorphic();
        int r = obj.morphic(); 
        if(r==1){
            System.out.println("YES!");
        }else{
            System.out.println("NO!");
        }
    }
}