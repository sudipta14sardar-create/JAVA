import java.util.*;
class AutomorphicNumber{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter No:");
        int n=in.nextInt();
        int m=n*n;
        if(n%10==m%10){
            System.out.println("YES!");
        }else{
            System.out.println("NO!");
        }
    }
}