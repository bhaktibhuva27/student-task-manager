import java.util.Scanner;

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
            int choice = InputValidator.getValidChoice(input);

            switch (choice) {
                case 1:

                    String title = InputValidator.getValidTitle(input);
                    String deadline = InputValidator.getValidDate(input);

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
                    int taskNumber = InputValidator.getValidTaskNumber(
                            input, taskManager.getTaskCount()
                    );
                    taskManager.markTaskAsCompleted(taskNumber);
                    break;
                case 4:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    taskManager.viewTasks();

                    int taskNumber2 = InputValidator.getValidTaskNumber(
                            input, taskManager.getTaskCount()
                    );

                    System.out.println("\n===== Edit Task =====");
                    System.out.println("1. Edit Title");
                    System.out.println("2. Edit Deadline");
                    System.out.println("3. Edit Both");
                    System.out.println("4. Back to Main Menu");

                    System.out.print("Enter your choice: ");
                    int editChoice = InputValidator.getValidChoice(input);
                    switch (editChoice) {
                        case 1:
                            String newTitle = InputValidator.getValidTitle(input);
                            taskManager.editTaskTitle(taskNumber2, newTitle);
                            break;
                        case 2:
                            String newDeadline = InputValidator.getValidDate(input);
                            taskManager.editTaskDeadline(taskNumber2, newDeadline);
                            break;
                        case 3:
                            String updatedTitle = InputValidator.getValidTitle(input);
                            String updatedDeadline = InputValidator.getValidDate(input);

                            taskManager.editTaskTitle(taskNumber2, updatedTitle);
                            taskManager.editTaskDeadline(taskNumber2, updatedDeadline);

                            System.out.println("Task updated successfully!");
                            break;
                        case 4:
                            break;
                        default:
                            System.out.println("Invalid edit choice!");
                            break;
                    }
                    break;
                case 5:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    taskManager.viewTasks();

                    int deleteNumber = InputValidator.getValidTaskNumber(
                            input, taskManager.getTaskCount()
                    );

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