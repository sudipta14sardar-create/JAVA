//Question: Take 8 numbers from the user, sort the array, and search for a particular element using Arrays.binarySearch().


import java.util.*;

class ArraybinarySearch {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int arr[] = new int[8];
            
            for(int i = 0; i < 8; i++) {
                arr[i] = sc.nextInt();
            }
            
            Arrays.sort(arr);
            
            System.out.println("Sorted Array: " +
                    Arrays.toString(arr));
            
            System.out.print("Enter element to search: ");
            int key = sc.nextInt();
            
            int result = Arrays.binarySearch(arr, key);
            
            if(result >= 0) {
                System.out.println("Element found at index: " + result);
            } else {
                System.out.println("Element not found");
            }
        }
    }
}