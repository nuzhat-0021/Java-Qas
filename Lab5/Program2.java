// 2. Write a Java program to demonstrate encapsulation by using private fields and public getter and setter methods.
class Person {
    private String name;   // private field for name
    private int age;       // private field for age

    // public setter method for name
    public void setName(String personName) {
        name = personName;
    }

    // public getter method for name
    public String getName() {
        return name;
    }

    // public setter method for age
    public void setAge(int personAge) {
        if (personAge > 0) {
            age = personAge;
        }
    }

    // public getter method for age
    public int getAge() {
        return age;
    }
}

class Program2 {
    public static void main(String args[]) {
        Person p = new Person();   // creating object of Person class

        // setting values using public setter methods
        p.setName("Rohan");
        p.setAge(20);

        // accessing and displaying values using public getter methods
        System.out.println("Person Name: " + p.getName());
        System.out.println("Person Age: " + p.getAge());
    }
}
/* output
Person Name: Rohan
Person Age: 20
*/