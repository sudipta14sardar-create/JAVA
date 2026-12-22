import java.util.*;
interface Shape {
    void area();
}
class Rectangle implements Shape{
    Scanner in=new Scanner(System.in);
    public void area(){
        System.out.print("Enter Length:");
        int l=in.nextInt();
        System.out.print("Enter Breadth:");
        int b=in.nextInt();
        int a=l*b;
        System.out.println("Area:"+a);
    }
}class Square implements Shape{
    Scanner in=new Scanner(System.in);
    public void area(){
        System.out.print("Enter Side:");
        int s=in.nextInt();
        int a=s*s;
        System.out.println("Area:"+a);
    }
}class Triangle implements Shape{
    Scanner in=new Scanner(System.in);
    public void area(){
        System.out.print("Enter Breadth:");
        int b=in.nextInt();
        System.out.print("Enter Height:");
        int h=in.nextInt();
        double a=0.5*b*h;
        System.out.println("Area:"+a);
    }
}class Interfaceshape{
    public static void main(String[] args) {
        Rectangle x= new Rectangle();
        Square y=new Square();
        Triangle z=new Triangle();
        x.area();
        y.area();
        z.area();
    }
}