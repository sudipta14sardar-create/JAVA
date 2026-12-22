//Question: Write a Java program to take 5 numbers from the user, store them in an ArrayList, and display all elements.

import java.util.*;

class ArrayListInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter 5 numbers:");

        for(int i = 0; i < 5; i++) {
            int num = sc.nextInt();
            list.add(num);
        }

        System.out.println("ArrayList: " + list);
    }
}