import java.util.*;
interface StudentInformation{
    void Input();
    void Display();
}class Students implements StudentInformation{
    Scanner in = new Scanner(System.in);
    String n;
    int c;
    int r;
    public void Input(){
        System.out.print("Enter Name:");
        n=in.nextLine();
        System.out.print("Enter Class:");
        c=in.nextInt();
        System.out.print("Enter Roll.no:");
        r=in.nextInt();
    }public void Display(){
        System.out.println("\n--- Student Details ---");
        System.out.println("Name    : " + n);
        System.out.println("Class   : " + c);
        System.out.println("Roll No : " + r);
    }
}class InterfaceStudentInformationAlltogether{
    public static void main(String[] args) {
        Students a= new Students();
        a.Input();
        a.Display();
    }    
}