import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        boolean running = true;
        System.out.println("Student Task Manager System");
        while (running) {
            System.out.println("\n===== Student Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Edit Task");
            System.out.println("5. Delete Task");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter task title: ");
                    input.nextLine();
                    String  title = input.nextLine();
                    while (title.trim().isEmpty()){
                        System.out.println("Task title cannot be empty!");
                        System.out.println("Please enter the task title: ");
                        title = input.nextLine();
                    }
                    String deadline = "";

                    while (true) {

                        System.out.println("Enter deadline (YYYY-MM-DD):");
                        deadline = input.nextLine();

                        try {
                                LocalDate enteredDate = LocalDate.parse(deadline);

                                if (enteredDate.isBefore(LocalDate.now())) {
                                    System.out.println("Deadline cannot be in the past!");
                                    continue;
                                }

                                break;
                        }
                        catch (DateTimeParseException e) {
                            System.out.println("Invalid date! Please enter again.");
                        }
                    }
                    Task task = new Task(title, deadline);
                    taskManager.addTask(task);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    taskManager.viewTasks();
                    break;

                case 3:
                    if(taskManager.getTaskCount() == 0){
                        System.out.println("No tasks available!");
                        break;
                    }
                    taskManager.viewTasks();
                    System.out.println("Enter task number to mark as completed:");
                    int taskNumber = input.nextInt();
                    taskManager.markTaskAsCompleted(taskNumber);
                    break;
                case 4:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    taskManager.viewTasks();

                    System.out.println("Enter task number to edit: ");
                    int taskNumber2 = input.nextInt();
                    input.nextLine();

                    System.out.println("Enter new task title: ");
                    String newTitle = input.nextLine();
                    while (newTitle.trim().isEmpty()) {
                        System.out.println("Title cannot be empty!");
                        System.out.println("Enter new task title:");
                        newTitle = input.nextLine();
                    }

                    taskManager.editTaskTitle(taskNumber2, newTitle);
                    break;
                case 5:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    taskManager.viewTasks();

                    System.out.println("Enter task number to delete:");
                    int deleteNumber = input.nextInt();

                    taskManager.deleteTask(deleteNumber);
                    break;
                case 6:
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