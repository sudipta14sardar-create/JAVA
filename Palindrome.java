import java.util.*;
public class Palindrome{
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.print("Enter A Number:");
        int n=in.nextInt();
        int d,s=0;
        int t=n;
        while(n>0){
            d=n%10;
            s=s*10+d;
            n=n/10;
        }if(t==s){
            System.out.print("YES!");
        }else{
            System.out.print("NO!");
        }
    }
}