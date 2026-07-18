class Employee {
    String name;
    double salary;
 
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
 
    void display() {
        System.out.println("Employee Name : " + name);
        System.out.println("Salary        : Rs. " + salary);
    }
}
 
class Manager extends Employee {
    double bonus;
 
    Manager(String name, double salary, double bonus) {
        super(name, salary); // calling parent class constructor
        this.bonus = bonus;
    }
 
    void display() {
        super.display(); // calling parent class method
        System.out.println("Bonus         : Rs. " + bonus);
        System.out.println("Total Pay     : Rs. " + (super.salary + bonus));
    }
}
 
public class EmployeeManagerDemo {
    public static void main(String[] args) {
        Manager manager = new Manager("Priya Sharma", 60000.0, 15000.0);
        manager.display();
    }
}
