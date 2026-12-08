// 4. Write a Java program to demonstrate method overriding using a parent class and a child class.
// Parent class
class Vehicle {
    void run() {
        System.out.println("Vehicle is moving.");
    }
}

// Child class overriding the run() method
class Car extends Vehicle {
    @Override
    void run() {
        System.out.println("Car is moving safely on the road.");
    }
}

class Program4 {
    public static void main(String args[]) {
        Vehicle v = new Vehicle();   // parent class object
        Car c = new Car();           // child class object

        v.run();                     // calls parent class method
        c.run();                     // calls overridden child class method
    }
}
/* output
Vehicle is moving.
Car is moving safely on the road.
*/