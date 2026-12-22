import java.util.*;
class PerfecNumber{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=in.nextInt();
        int s=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                s=s+i;
            }
        }if(s==n&&n>0){
            System.out.print("YES!");
        }else{
            System.out.print("NO!");
        }
    }
}