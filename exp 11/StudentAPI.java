import java.util.*;

class Student {
    int id;
    String name;
    String course;

    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
}

public class StudentAPI{
    public static void main(String[] args) {
        System.out.println("Welcome to Student Management REST API");

        Student s1 = new Student(101, "Rahul", "Web Development");
        Student s2 = new Student(102, "Priya", "Java");

        System.out.println("\nGET Request - Student Details");
        s1.display();

        System.out.println("\nPOST Request - Adding Student");
        s2.display();
    }
}