//Question: Take two arrays of size 5 from the user and check whether both arrays are equal.


import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int arr1[] = new int[5];
            int arr2[] = new int[5];
            
            System.out.println("Enter first array:");
            
            for(int i = 0; i < 5; i++) {
                arr1[i] = sc.nextInt();
            }
            
            System.out.println("Enter second array:");
            
            for(int i = 0; i < 5; i++) {
                arr2[i] = sc.nextInt();
            }
            
            if(Arrays.equals(arr1, arr2)) {
                System.out.println("Arrays are Equal");
            } else {
                System.out.println("Arrays are Not Equal");
            }
        }
    }
}