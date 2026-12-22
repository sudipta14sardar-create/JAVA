//Question: Create an array of size 5. Take a number from the user and fill the entire array with that number using Arrays.fill().



import java.util.*;

class ArrayFill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Arrays.fill(arr, num);

        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}