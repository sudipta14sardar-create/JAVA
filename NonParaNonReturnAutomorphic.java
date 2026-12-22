import java.util.*;
class NonParaNonReturnAutomorphic{
    void nonpara(){
        Scanner in= new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n=in.nextInt();
        int m=n*n;
        if(n%10==m%10){
            System.out.print("YES!");
        }else{
            System.out.println("NO!");
        }
    } public static void main(String[] args) {
        NonParaNonReturnAutomorphic obj= new NonParaNonReturnAutomorphic();
        obj.nonpara();
    }
}