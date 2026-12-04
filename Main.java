import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        boolean running = true;
        System.out.println("Student Manager System");
        while (running) {
            System.out.println("\n===== Student Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter task title: ");
                    input.nextLine();
                    String  title = input.nextLine();
                    System.out.println("Enter deadline: ");
                    String  deadline = input.nextLine();
                    Task task = new Task(title, deadline);
                    taskManager.addTask(task);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    taskManager.viewTasks();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        input.close();
    }
}