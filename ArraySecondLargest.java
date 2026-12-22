//Question: Take 6 numbers from the user, sort the array, and print the second largest distinct element.


import java.util.*;

class Secondlargest{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int arr[] = new int[6];

            for(int i = 0; i < 6; i++) {
                arr[i] = sc.nextInt();
            }

            Arrays.sort(arr);

            System.out.println("Sorted Array: " +
                               Arrays.toString(arr));

            int largest = arr[5];
            int found = 0;

            for(int i = 4; i >= 0; i--) {
                if(arr[i] != largest) {
                    System.out.println("Second Largest: " + arr[i]);
                    found = 1;
                    break;
                }
            }

            if(found == 0) {
                System.out.println("No second largest distinct element");
            }
        }
    }
}