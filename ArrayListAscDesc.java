//Question: Take 5 numbers from the user and sort them in ascending and descending order.


import java.util.*;

class ascdescArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }

        Collections.sort(list);

        System.out.println("Ascending: " + list);

        Collections.reverse(list);

        System.out.println("Descending: " + list);
    }
}