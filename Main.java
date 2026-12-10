import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        TaskFileManager fileManager = new TaskFileManager();
        fileManager.createTaskFile();
        fileManager.loadTasks(taskManager);

        boolean running = true;

        System.out.println("Student Task Manager System");
        while (running) {
            System.out.println("\n===== Student Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Change Completion Status");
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

                    boolean added = taskManager.addTask(task);

                    if (added) {
                        if (fileManager.saveTasks(taskManager)) {
                            System.out.println("Task added and saved successfully!");
                        } else {
                            System.out.println("Task added, but could not be saved!");
                        }
                    } else {
                        System.out.println("Duplicate task! A task with the same title and deadline already exists.");
                    }

                    break;
                case 2:
                    taskManager.viewTasks();
                    break;

                case 3:

                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    boolean editingStatus = true;

                    while (editingStatus) {

                        System.out.println("\n===== Change Completion Status =====");
                        System.out.println("1. Mark as Completed");
                        System.out.println("2. Mark as Incomplete");
                        System.out.println("3. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int statusChoice = InputValidator.getValidChoice(input);

                        switch (statusChoice) {

                            case 1:
                                taskManager.viewTasks();

                                int completedTaskNumber =
                                        InputValidator.getValidTaskNumber(
                                                input, taskManager.getTaskCount());

                                taskManager.updateCompletionStatus(
                                        completedTaskNumber, true);

                                if (!fileManager.saveTasks(taskManager)) {
                                    System.out.println("Warning: Changes could not be saved!");
                                }
                                break;

                            case 2:
                                taskManager.viewTasks();

                                int incompleteTaskNumber =
                                        InputValidator.getValidTaskNumber(
                                                input, taskManager.getTaskCount());

                                taskManager.updateCompletionStatus(
                                        incompleteTaskNumber, false);

                                if (!fileManager.saveTasks(taskManager)) {
                                    System.out.println("Warning: Changes could not be saved!");
                                }
                                break;

                            case 3:
                                System.out.println("Returning to main menu...");
                                editingStatus = false;
                                break;

                            default:
                                System.out.println("Invalid choice!");
                                break;
                        }
                    }

                    break;
                case 4:

                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    boolean editing = true;

                    while (editing) {

                        System.out.println("\n===== Edit Task =====");
                        System.out.println("1. Edit Title");
                        System.out.println("2. Edit Deadline");
                        System.out.println("3. Edit Both");
                        System.out.println("4. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int editChoice = InputValidator.getValidChoice(input);

                        switch (editChoice) {

                            case 1:
                                taskManager.viewTasks();

                                int titleTaskNumber =
                                        InputValidator.getValidTaskNumber(
                                                input, taskManager.getTaskCount());

                                String newTitle = InputValidator.getValidTitle(input);

                                taskManager.editTaskTitle(titleTaskNumber, newTitle);

                                if (!fileManager.saveTasks(taskManager)) {
                                    System.out.println("Warning: Changes could not be saved!");
                                }
                                break;

                            case 2:
                                taskManager.viewTasks();

                                int deadlineTaskNumber =
                                        InputValidator.getValidTaskNumber(
                                                input, taskManager.getTaskCount());

                                String newDeadline = InputValidator.getValidDate(input);

                                taskManager.editTaskDeadline(
                                        deadlineTaskNumber, newDeadline);

                                if (!fileManager.saveTasks(taskManager)) {
                                    System.out.println("Warning: Changes could not be saved!");
                                }
                                break;

                            case 3:
                                taskManager.viewTasks();

                                int bothTaskNumber =
                                        InputValidator.getValidTaskNumber(
                                                input, taskManager.getTaskCount());

                                String updatedTitle = InputValidator.getValidTitle(input);
                                String updatedDeadline = InputValidator.getValidDate(input);

                                taskManager.editTaskDetails(
                                        bothTaskNumber, updatedTitle, updatedDeadline);

                                if (!fileManager.saveTasks(taskManager)) {
                                    System.out.println("Warning: Changes could not be saved!");
                                }
                                break;

                            case 4:
                                System.out.println("Returning to main menu...");
                                editing = false;
                                break;

                            default:
                                System.out.println("Invalid edit choice!");
                                break;
                        }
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
                    if (!fileManager.saveTasks(taskManager)) {
                        System.out.println("Warning: Changes could not be saved!");
                    }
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