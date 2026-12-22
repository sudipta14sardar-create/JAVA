//Question: Take 8 numbers from the user and create another ArrayList containing only unique elements.


import java.util.*;

class UniqueElementArray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> unique = new ArrayList<>();

        System.out.println("Enter 8 numbers:");

        for(int i = 0; i < 8; i++) {
            list.add(sc.nextInt());
        }

        for(int num : list) {
            if(!unique.contains(num)) {
                unique.add(num);
            }
        }

        System.out.println("Original List: " + list);
        System.out.println("Unique List: " + unique);
    }
}