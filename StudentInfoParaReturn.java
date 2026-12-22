import java.util.*;

class Studentnyx {
    // 1. Instance variables to hold the student's data
    String name;
    int studentClass;
    int rollNo;

    // 2. Constructor name now matches the class name
    Studentnyx(String a, int b, int c) {
        name = a;
        studentClass = b;
        rollNo = c;
    }

    // 3. Method to display the stored details
    void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Class: " + studentClass);
        System.out.println("Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 4. Read inputs FIRST
        System.out.print("Enter Name: ");
        String x = in.nextLine();

        System.out.print("Enter Class: ");
        int y = in.nextInt();

        System.out.print("Enter Roll.no: ");
        int z = in.nextInt();

        // 5. Pass x (name), y (class), and z (rollNo) in the right order
        Studentnyx nyx = new Studentnyx(x, y, z);

        // Display the result
        nyx.display();
        in.close();
    }
}
