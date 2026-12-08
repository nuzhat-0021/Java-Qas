// 5. Write a Java program to demonstrate constructor overloading in a class named Employee.
class Employee {
    int id;
    String name;
    double salary;

    // Default constructor (0 parameters)
    Employee() {
        id = 0;
        name = "Not Assigned";
        salary = 0.0;
    }

    // Parameterized constructor with 2 parameters
    Employee(int empId, String empName) {
        id = empId;
        name = empName;
        salary = 30000.0;
    }

    // Parameterized constructor with 3 parameters
    Employee(int empId, String empName, double empSalary) {
        id = empId;
        name = empName;
        salary = empSalary;
    }

    // method to display employee details
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

class Program5 {
    public static void main(String args[]) {
        // creating objects using different overloaded constructors
        Employee e1 = new Employee();
        Employee e2 = new Employee(101, "Sneha");
        Employee e3 = new Employee(102, "Vikram", 55000.0);

        // displaying details of all employees
        System.out.println("Employee Details:");
        e1.display();
        e2.display();
        e3.display();
    }
}
/* output
Employee Details:
ID: 0, Name: Not Assigned, Salary: 0.0
ID: 101, Name: Sneha, Salary: 30000.0
ID: 102, Name: Vikram, Salary: 55000.0
*/