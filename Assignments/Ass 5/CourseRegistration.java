import java.util.ArrayList;
import java.util.Scanner;
 
public class CourseRegistration {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
 
        do {
            System.out.println("\n----- STUDENT COURSE REGISTRATION -----");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. View Registered Courses");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
 
            switch (choice) {
                case 1:
                    System.out.print("Enter course name to register: ");
                    String course = sc.nextLine();
                    courses.add(course);
                    System.out.println("Course registered successfully.");
                    break;
 
                case 2:
                    System.out.print("Enter course name to remove: ");
                    String removeCourse = sc.nextLine();
                    if (courses.remove(removeCourse)) {
                        System.out.println("Course removed successfully.");
                    } else {
                        System.out.println("Course not found.");
                    }
                    break;
 
                case 3:
                    displayCourses(courses);
                    break;
 
                case 4:
                    System.out.println("Exiting Course Registration System.");
                    break;
 
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
 
        sc.close();
    }
 
    // Uses StringBuffer to generate and display the registered course list
    static void displayCourses(ArrayList<String> courses) {
        if (courses.isEmpty()) {
            System.out.println("No courses registered yet.");
            return;
        }
        StringBuffer sb = new StringBuffer();
        sb.append("----- Registered Courses -----\n");
        for (int i = 0; i < courses.size(); i++) {
            sb.append(i + 1).append(". ").append(courses.get(i)).append("\n");
        }
        System.out.println(sb);
    }
}
