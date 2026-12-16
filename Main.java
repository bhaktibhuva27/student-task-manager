import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        TaskFileManager fileManager = new TaskFileManager();
        fileManager.createTaskFile();
        if (!fileManager.loadTasks(taskManager)) {
            System.out.println("Cannot safely start the application because tasks could not be loaded.");
            input.close();
            return;
        }

        boolean running = true;

        System.out.println("Student Task Manager System");

        while (running) {

            displayMainMenu();

            System.out.print("Enter your choice: ");
            int choice = InputValidator.getValidChoice(input,1,10);

            switch (choice) {

                case 1:
                    addTask(input, taskManager, fileManager);
                    break;
                case 2:
                    taskManager.viewTasks();
                    break;
                case 3:
                    manageCompletionStatus(input, taskManager, fileManager);
                    break;
                case 4:
                    manageEditTask(input, taskManager, fileManager);
                    break;
                case 5:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    int deleteNumber = selectTask(input, taskManager);

                    Task selectedTask = taskManager.getTaskAt(deleteNumber - 1);

                    System.out.println("\nSelected task:");
                    selectedTask.displayTask();

                    System.out.println("Are you sure you want to delete this task?");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter your choice: ");

                    int confirmation = InputValidator.getValidChoice(input, 1, 2);

                    if (confirmation == 1) {
                        taskManager.deleteTask(deleteNumber);
                        saveTasks(fileManager, taskManager);
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                    break;
                case 6:
                    taskManager.displayTaskSummary();
                    break;
                case 7:
                    if (taskManager.getTaskCount() == 0) {
                        System.out.println("No tasks available!");
                        break;
                    }

                    System.out.println("1. Search by Title");
                    System.out.println("2. Search by Deadline");
                    System.out.print("Enter your choice: ");

                    int searchChoice = InputValidator.getValidChoice(input, 1, 2);

                    boolean found;

                    if (searchChoice == 1) {
                        System.out.print("Enter search keyword: ");
                        String keyword = InputValidator.readInput(input);

                        found = taskManager.searchTasks(keyword);

                    } else {
                        String date = InputValidator.getValidDate(input, true);
                        found = taskManager.searchTasks(LocalDate.parse(date));
                    }

                    if (!found) {
                        System.out.println("No matching tasks found!");
                    }
                    break;
                case 8:
                    taskManager.sortTasksByDeadline();
                    break;
                case 9:
                    System.out.println("\n===== FILTER TASKS =====");
                    System.out.println("1. Pending Tasks");
                    System.out.println("2. Completed Tasks");
                    System.out.println("3. Back to Main Menu");

                    int filterChoice = InputValidator.getValidChoice(input, 1, 3);
                    if(filterChoice == 3) break;
                    taskManager.filterTasksByStatus(filterChoice);
                    break;
                case 10:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        input.close();
    }
    public static void displayMainMenu() {

        System.out.println("\n===== Student Task Manager =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Change Completion Status");
        System.out.println("4. Edit Task");
        System.out.println("5. Delete Task");
        System.out.println("6. View Tasks Summary");
        System.out.println("7. Search Tasks");
        System.out.println("8. Sort Tasks by Deadline");
        System.out.println("9. Filter Tasks by Status");
        System.out.println("10. Exit");
    }
    public static void addTask(Scanner input, TaskManager taskManager,TaskFileManager fileManager) {

        System.out.println("\n===== SELECT TASK TYPE =====");
        System.out.println("1. Assignment");
        System.out.println("2. Exam");

        System.out.print("Enter your choice: ");
        int taskType = InputValidator.getValidChoice(input, 1, 2);

        String title = InputValidator.getValidTitle(input, "Enter task title: ");
        String deadline = InputValidator.getValidDate(input);
        if (taskManager.isDuplicateTask(title, deadline, 0)) {
            System.out.println("Duplicate task! A task with the same title and deadline already exists.");
            return;
        }

        Task task;

        if (taskType == 1) {
            String subject = InputValidator.getValidText(input, "Enter subject: ","Subject");
            String submissionType = InputValidator.getValidText(input, "Enter submission type: ","Submission type");

            task = new AssignmentTask(title, deadline, subject, submissionType);

        } else {
            String subject = InputValidator.getValidText(input, "Enter subject: ","Subject");
            String examType = InputValidator.getValidText(input, "Enter exam type: ","Exam type");
            task = new ExamTask(title, deadline, subject, examType);
        }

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
    }
    public static void saveTasks(TaskFileManager fileManager, TaskManager taskManager) {

        if (!fileManager.saveTasks(taskManager)) {
            System.out.println("Warning: Changes could not be saved!");
        }
    }
    public static void manageCompletionStatus(Scanner input, TaskManager taskManager, TaskFileManager fileManager) {

        if (taskManager.getTaskCount() == 0) {
            System.out.println("No tasks available!");
            return;
        }

        boolean editingStatus = true;

        while (editingStatus) {

            System.out.println("\n===== Change Completion Status =====");
            System.out.println("1. Mark as Completed");
            System.out.println("2. Mark as Incomplete");
            System.out.println("3. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int statusChoice = InputValidator.getValidChoice(input,1,3);

            switch (statusChoice) {

                case 1:
                case 2:

                    int taskNumber = selectTask(input, taskManager);

                    boolean completed = (statusChoice == 1);

                    boolean updated = taskManager.updateCompletionStatus(
                            taskNumber, completed);

                    if (updated) {

                        if (completed) {
                            System.out.println("Task marked as completed!");
                        } else {
                            System.out.println("Task marked as incomplete!");
                        }

                        saveTasks(fileManager, taskManager);

                    } else {
                        System.out.println("Could not update task. Invalid task number!");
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
    }
    public static void manageEditTask(Scanner input, TaskManager taskManager, TaskFileManager fileManager) {

        if (taskManager.getTaskCount() == 0) {
            System.out.println("No tasks available!");
            return;
        }

        boolean editing = true;

        while (editing) {

            System.out.println("\n===== Edit Task =====");
            System.out.println("1. Edit Title");
            System.out.println("2. Edit Deadline");
            System.out.println("3. Edit Both");
            System.out.println("4. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int editChoice = InputValidator.getValidChoice(input,1,4);

            switch (editChoice) {

                case 1:
                    // Edit title

                    int titleTaskNumber = selectTask(input, taskManager);

                    String newTitle = InputValidator.getValidTitle(input, "Enter task title: ");

                    boolean titleUpdated = taskManager.editTaskDetails(
                            titleTaskNumber, newTitle,null);

                    if (titleUpdated) {
                        System.out.println("Task title updated successfully!");
                        saveTasks(fileManager, taskManager);
                    } else {
                        System.out.println("Duplicate task! Cannot update title.");
                    }
                    break;

                case 2:
                    // Edit deadline
                    int deadlineTaskNumber = selectTask(input, taskManager);

                    String newDeadline = InputValidator.getValidDate(input);

                    boolean deadlineUpdated = taskManager.editTaskDetails(
                            deadlineTaskNumber,null, newDeadline);

                    if (deadlineUpdated) {
                        System.out.println("Task deadline updated successfully!");
                        saveTasks(fileManager, taskManager);
                    } else {
                        System.out.println("Duplicate task! Cannot update deadline.");
                    }
                    break;

                case 3:
                    // Edit both title and deadline
                    int bothTaskNumber = selectTask(input, taskManager);

                    String updatedTitle = InputValidator.getValidTitle(input, "Enter task title: ");
                    String updatedDeadline = InputValidator.getValidDate(input);

                    boolean detailsUpdated = taskManager.editTaskDetails(
                            bothTaskNumber, updatedTitle, updatedDeadline);

                    if (detailsUpdated) {
                        System.out.println("Task updated successfully!");
                        saveTasks(fileManager, taskManager);
                    } else {
                        System.out.println("Duplicate task! Cannot update task.");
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
    }
    public static int selectTask(Scanner input, TaskManager taskManager) {

        taskManager.viewTasks();

        return InputValidator.getValidTaskNumber(input, taskManager.getTaskCount());
    }
}