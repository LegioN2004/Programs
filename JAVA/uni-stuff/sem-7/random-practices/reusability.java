import java.util.Scanner sc;

class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}

public class reusability {
   public static void main(String[] args) {
        Vehicle first = new Vehicle(); 
        Car second = new Car(); 

        first.start();

        second.start();
        second.drive();
   } 
}
