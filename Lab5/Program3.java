// 3. Write a Java program to demonstrate single inheritance using a parent class and a child class.
// Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child class inheriting from Animal
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

class Program3 {
    public static void main(String args[]) {
        Dog d = new Dog();   // creating object of child class

        d.eat();             // calling inherited method from parent class
        d.bark();            // calling method of child class
    }
}
/* output
This animal eats food.
The dog barks.
*/