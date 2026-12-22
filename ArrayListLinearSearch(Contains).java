//Question: Take 5 numbers from the user and search for a particular number using contains().

import java.util.*;

class ContainsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }

        System.out.print("Enter number to search: ");
        int search = sc.nextInt();

        if(list.contains(search)) {
            System.out.println("Element Found");
        } else {
            System.out.println("Element Not Found");
        }
    }
}