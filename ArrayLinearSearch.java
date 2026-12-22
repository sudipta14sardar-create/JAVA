import java.util.*;
class ArrayLinearSearch{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the Size of Array:");
        int n=in.nextInt();
        int a[]=new int[n];
        System.out.print("Enter the Elements of Array:");
        for (int i = 0; i < n; i++) {
            a[i]=in.nextInt();
        }System.out.print("Enter Search Key:");
        int k=in.nextInt();
        for (int i = 0; i < n; i++){
            if(a[i]==k){
                System.out.println("PRESENT!");
                break;
            }else{
                System.out.println("NOT PRESENT!");
                break;
            }
        }
    }
}