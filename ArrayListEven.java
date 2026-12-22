import java.util.*;

class ArrayListEven {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter 5 numbers:");

        for(int i = 0; i < 5; i++) {
            int num = sc.nextInt();
            list.add(num);
        }

        System.out.println("Even Numbers:");

        for(int i = 0; i < list.size(); i++) {

            if(list.get(i) % 2 == 0) {
                System.out.println(list.get(i));
            }
        }
    }
}