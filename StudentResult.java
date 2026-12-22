//Create an abstract class Student containing student name and roll number. Declare an abstract method calculateResult(). Create subclasses ScienceStudent and CommerceStudent to calculate their respective results
import java.util.*;
abstract class StudentInfoi{
    abstract void calculateResult();
} class ScienceStudent extends StudentInfoi{
    void calculateResult(){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter Physics marks:");
    double pm= in.nextDouble();
    System.out.println("Enter Chemistry marks:");
    double cm= in.nextDouble();
    System.out.println("Enter Biology marks:");
    double bm= in.nextDouble();
    System.out.println("Enter Maths marks:");
    double mm= in.nextDouble();
    System.out.println("TOTAL MARKS:"+(pm+cm+bm+mm));
    System.out.println("AVERAGE:"+(pm+cm+bm+mm)/4);
  }  
}
class CommerceStudent extends StudentInfoi{
    void calculateResult(){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter Accounting marks:");
    double am= in.nextDouble();
    System.out.println("Enter Business Studies marks:");
    double bsm= in.nextDouble();
    System.out.println("Enter Economics marks:");
    double em= in.nextDouble();
    System.out.println("TOTAL MARKS:"+(am+bsm+em));
    System.out.println("AVERAGE:"+(am+bsm+em)/3);
    }
}
class StudentResult{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("==STUDENT MENU==");
        System.out.println("1.Science");
        System.out.println("2.Commerece");
        System.out.print("ENTER CHOICE:");
        int c=in.nextInt();
        ScienceStudent x = new ScienceStudent();
        CommerceStudent y = new CommerceStudent();
        switch(c){
            case 1: x.calculateResult();
            break;
            case 2: y.calculateResult();
            break;
            default:
                System.out.println("INVALID CHOICE!!!");
                break;
        }
    }
}