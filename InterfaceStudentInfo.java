import java.util.Scanner;

interface StudentInfo {
    void name();
    void klass();
    void rollno();
}

class Student implements StudentInfo {
    Scanner in = new Scanner(System.in);

    public void name() {
        System.out.print("Enter Name: ");
        String name = in.nextLine();
        System.out.println("Name: " + name);
    }

    public void klass() {
        System.out.print("Enter Class: ");
        int klass = in.nextInt();
        System.out.println("Class: " + klass);
    }

    public void rollno() {
        System.out.print("Enter Roll No: ");
        int rollno = in.nextInt();
        System.out.println("Roll No: " + rollno);
    }
}

public class InterfaceStudentInfo {
    public static void main(String[] args) {
        StudentInfo s = new Student();
        s.name();
        s.klass();
        s.rollno();
    }
}