
package LAB_2;

// Student Class
class Student {
    int id;
    String name;

    // Constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Display Method
    void display() {
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println();
    }
}

// Driver Class
public class main {
    public static void main(String[] args) {

        // Creating objects
        Student s1 = new Student(101, "Sree");
        Student s2 = new Student(102, "Hanss");
        Student s3 = new Student(103, "rishi");

        // Displaying object details
        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();

        // Displaying object references
        System.out.println("Object References:");
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("s3 = " + s3);
    }
}
