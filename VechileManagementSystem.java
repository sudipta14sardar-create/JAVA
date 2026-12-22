//Program 4: Vehicle Management System:Create an abstract class Vehicle with abstract methods start() and stop(). Implement them in Car and Bike.

abstract class Vehicle{
    abstract void start();
    abstract void stop();
} class Car extends Vehicle{
    void start(){
        System.out.println("Car makes more sound while starting!");
    }void stop(){
        System.out.println("Car stops better than bike!");
    }
} class Bike extends Vehicle{
    void stop(){
        System.out.println("Bike stops, but falls down !");
    }void start(){
        System.out.println("Bike makes less sound while starting!");
    }
}
class VehicleManagementSystem{
    public static void main(String[] args) {
        Car k = new Car();
        Bike l = new Bike();
        k.start();
        l.stop();
    }
}