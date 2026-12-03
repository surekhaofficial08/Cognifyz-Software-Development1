
import java.util.ArrayList;
import java.util.Scanner;

class Task {

    int id;
    String title;
    String description;

    Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    void displayTask() {
        System.out.println("Task ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("-------------------------");
    }
}

public class TaskManager {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static int nextId = 1;

    // CREATE
    static void addTask() {

        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        System.out.print("Enter task description: ");
        String description = sc.nextLine();

        Task task = new Task(nextId++, title, description);

        tasks.add(task);

        System.out.println("Task added successfully!");
    }

    // READ
    static void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n----- YOUR TASKS -----");

        for (Task task : tasks) {
            task.displayTask();
        }
    }

    // UPDATE
    static void updateTask() {

        System.out.print("Enter Task ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Task task : tasks) {

            if (task.id == id) {

                System.out.print("Enter new title: ");
                task.title = sc.nextLine();

                System.out.print("Enter new description: ");
                task.description = sc.nextLine();

                System.out.println("Task updated successfully!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    // DELETE
    static void deleteTask() {

        System.out.print("Enter Task ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < tasks.size(); i++) {

            if (tasks.get(i).id == id) {

                tasks.remove(i);

                System.out.println("Task deleted successfully!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       TASK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addTask();
                        break;

                    case 2:
                        viewTasks();
                        break;

                    case 3:
                        updateTask();
                        break;

                    case 4:
                        deleteTask();
                        break;

                    case 5:
                        System.out.println("Thank you for using Task Manager!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 5);

        sc.close();
    }
}
