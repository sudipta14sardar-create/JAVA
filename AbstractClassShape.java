abstract class Shapei {
    abstract void area();
}

class Circlei extends Shapei {
    double radius = 5;

    void area() {
        System.out.println("Area of Circle = " +
            (3.14 * radius * radius));
    }
}

class Rectanglei extends Shapei {
    int length = 10, breadth = 5;

    void area() {
        System.out.println("Area of Rectangle = " +
            (length * breadth));
    }
}

class AbstractClassShape {
    public static void main(String args[]) {
        Circlei c = new Circlei();
        Rectanglei r = new Rectanglei();

        c.area();
        r.area();
    }
}