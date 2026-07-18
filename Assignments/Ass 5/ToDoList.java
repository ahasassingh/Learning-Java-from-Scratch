import java.util.ArrayList;
import java.util.Scanner;
 
public class ToDoList {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
 
        do {
            System.out.println("\n----- TO-DO LIST MENU -----");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
 
            switch (choice) {
                case 1:
                    System.out.print("Enter task to add: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println("Task added successfully.");
                    break;
 
                case 2:
                    System.out.print("Enter task to remove: ");
                    String removeTask = sc.nextLine();
                    if (tasks.remove(removeTask)) {
                        System.out.println("Task removed successfully.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;
 
                case 3:
                    displayTasks(tasks);
                    break;
 
                case 4:
                    System.out.println("Exiting To-Do List application.");
                    break;
 
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
 
        sc.close();
    }
 
    // Uses StringBuffer to build and display the task list
    static void displayTasks(ArrayList<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks in the list.");
            return;
        }
        StringBuffer sb = new StringBuffer();
        sb.append("----- Your Tasks -----\n");
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(i + 1).append(". ").append(tasks.get(i)).append("\n");
        }
        System.out.println(sb);
    }
}

