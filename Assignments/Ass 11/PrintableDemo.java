interface Printable {
    void printDetails(); // abstract method to be implemented by all classes
}
 
class Student implements Printable {
    String name;
    String course;
    int rollNumber;
 
    Student(String name, String course, int rollNumber) {
        this.name = name;
        this.course = course;
        this.rollNumber = rollNumber;
    }
 
    public void printDetails() {
        System.out.println("----- Student Details -----");
        System.out.println("Name         : " + name);
        System.out.println("Course       : " + course);
        System.out.println("Roll Number  : " + rollNumber);
    }
}
 
class Employee implements Printable {
    String name;
    String department;
    double salary;
 
    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
 
    public void printDetails() {
        System.out.println("----- Employee Details -----");
        System.out.println("Name         : " + name);
        System.out.println("Department   : " + department);
        System.out.println("Salary       : Rs. " + salary);
    }
}
 
public class PrintableDemo {
    public static void main(String[] args) {
        Printable student = new Student("Ahasas Singh", "Computer Engineering", 26);
        Printable employee = new Employee("Vikram Nair", "Human Resources", 55000.0);
 
        student.printDetails();
        System.out.println();
        employee.printDetails();
    }
}
