import java.util.*;
class ParaNonReturnautomorphic{
    void  nonauto(int a){
        int m=a*a;
        if(a%10==m%10){
            System.out.print("YES!");
        }else{
            System.out.print("NO!");
        }
    } public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        ParaNonReturnautomorphic obj= new ParaNonReturnautomorphic();
        System.out.print("Enter a Number:");
        int n=in.nextInt();
        obj.nonauto(n);
    }    
}