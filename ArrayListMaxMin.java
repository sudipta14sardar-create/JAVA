//Question: Take 10 numbers and find the maximum and minimum values using ArrayList.


import java.util.*;

class MaxminArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < 10; i++) {
            list.add(sc.nextInt());
        }

        System.out.println("Maximum: " + Collections.max(list));
        System.out.println("Minimum: " + Collections.min(list));
        sc.close();
    }
}