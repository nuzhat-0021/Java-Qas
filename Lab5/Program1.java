// 1. Create a Java class named Student with fields for name, roll number, and marks. Create objects and display their details.
class Student {
    String name;      // field for student name
    int rollNumber;   // field for roll number
    double marks;     // field for marks

    // method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

class Program1 {
    public static void main(String args[]) {
        // creating first Student object and assigning values
        Student s1 = new Student();
        s1.name = "Aarav";
        s1.rollNumber = 101;
        s1.marks = 88.5;

        // creating second Student object and assigning values
        Student s2 = new Student();
        s2.name = "Diya";
        s2.rollNumber = 102;
        s2.marks = 92.0;

        // displaying details of both students
        System.out.println("Student Details:");
        System.out.println("----------------------"); 
        s1.displayDetails();
        s2.displayDetails();
    }
}
/* output
Student Details:
----------------------
Name: Aarav
Roll Number: 101
Marks: 88.5
----------------------
Name: Diya
Roll Number: 102
Marks: 92.0
----------------------
*/