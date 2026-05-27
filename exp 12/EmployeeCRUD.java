import java.util.ArrayList;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeCRUD {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

    
        employees.add(new Employee(1, "Rahul", 50000));
        employees.add(new Employee(2, "Priya", 60000));

        
        System.out.println("Employee List:");
        for(Employee e : employees) {
            e.display();
        }

    
        employees.get(0).salary = 55000;
        System.out.println("\nAfter Update:");
        employees.get(0).display();

        
        employees.remove(1);
        System.out.println("\nAfter Delete:");
        for(Employee e : employees) {
            e.display();
        }
    }
}