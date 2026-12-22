//5. Hybrid Inheritance (Using Classes and Interfaces)
//Hybrid inheritance is a combination of two or more types of inheritance. In Java, hybrid inheritance can be implemented using a combination of classes and interfaces.

class Animal {
    void eat() {
        System.out.println("Animal eats food");
    }
}

class Mammal extends Animal {
    void walk() {
        System.out.println("Mammal walks");
    }
}

interface Pet {
    void play();
}

class Dog extends Mammal implements Pet {
    void bark() {
        System.out.println("Dog barks");
    }

    public void play() {
        System.out.println("Dog plays with owner");
    }
}

class HybridInheritance {
    public static void main(String[] args) {
        Dog d = new Dog();

        d.eat();
        d.walk();
        d.bark();
        d.play();
    }
}