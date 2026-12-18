import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            TaskManager manager = new TaskManager();
            TaskFileManager fileManager = new TaskFileManager();
            fileManager.createTaskFile();

            if (!fileManager.loadTasks(manager)) {
                System.out.println("Cannot safely start because tasks could not be loaded.");
                return;
            }

            System.out.println("Student Task Manager System");
            boolean running = true;
            try {
                while (running) {
                    displayMainMenu();
                    int choice = InputValidator.getValidChoice(input, 1, 10);
                    switch (choice) {
                        case 1 -> addTask(input, manager, fileManager);
                        case 2 -> displayTasks(manager.getTasks());
                        case 3 -> changeStatus(input, manager, fileManager);
                        case 4 -> editTask(input, manager, fileManager);
                        case 5 -> deleteTask(input, manager, fileManager);
                        case 6 -> displaySummary(manager);
                        case 7 -> searchTasks(input, manager);
                        case 8 -> displayTasks(manager.sortTasksByDeadline());
                        case 9 -> filterTasks(input, manager);
                        case 10 -> { System.out.println("Exiting..."); running = false; }
                    }
                }
            } catch (InputValidator.InputEndedException e) {
                System.out.println("\nInput ended. Closing the application safely.");
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n===== STUDENT TASK MANAGER =====");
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

    private static void addTask(Scanner input, TaskManager manager, TaskFileManager files) {
        System.out.println("1. Assignment\n2. Exam");
        int type = InputValidator.getValidChoice(input, 1, 2);
        String title = InputValidator.getValidTitle(input, "Enter task title");
        if (title == null) return;
        LocalDate deadline = InputValidator.getValidDate(input, false);
        if (deadline == null) return;
        String subject = InputValidator.getValidText(input, "Enter subject", "Subject");
        if (subject == null) return;
        String detail = InputValidator.getValidText(input,
                type == 1 ? "Enter submission type" : "Enter exam type",
                type == 1 ? "Submission type" : "Exam type");
        if (detail == null) return;

        Task task = type == 1
                ? new AssignmentTask(title, deadline.toString(), subject, detail)
                : new ExamTask(title, deadline.toString(), subject, detail);

        if (!manager.addTask(task)) System.out.println("A matching task already exists.");
        else if (files.saveTasks(manager)) System.out.println("Task added and saved.");
        else System.out.println("Task added in memory, but saving failed.");
    }

    private static void changeStatus(Scanner input, TaskManager manager, TaskFileManager files) {
        int index = chooseTask(input, manager);
        if (index < 0) return;
        System.out.println("1. Mark completed\n2. Mark pending");
        int choice = InputValidator.getValidChoice(input, 1, 2);
        if (manager.updateCompletionStatus(index, choice == 1)) {
            System.out.println("Task status updated.");
            save(files, manager);
        }
    }

    private static void editTask(Scanner input, TaskManager manager, TaskFileManager files) {
        boolean editing = true;
        while (editing) {
            System.out.println("\n===== EDIT TASK =====");
            System.out.println("1. Edit title");
            System.out.println("2. Edit deadline");
            System.out.println("3. Edit title and deadline");
            System.out.println("4. Edit subject and assignment/exam type");
            System.out.println("5. Back to main menu");
            int choice = InputValidator.getValidChoice(input, 1, 5);
            if (choice == 5) return;

            int index = chooseTask(input, manager);
            if (index < 0) return;
            Task task = manager.getTaskAt(index);

            String title = null;
            LocalDate date = null;
            if (choice == 1 || choice == 3) {
                title = InputValidator.getValidTitle(input, "Enter new title");
                if (title == null) continue;
            }
            if (choice == 2 || choice == 3) {
                date = InputValidator.getValidDate(input, false);
                if (date == null) continue;
            }

            boolean updated;
            if (choice >= 1 && choice <= 3) {
                updated = manager.editTaskDetails(index, title, date);
            } else {
                String subject = InputValidator.getValidText(input, "Enter new subject", "Subject");
                if (subject == null) continue;
                String detail = InputValidator.getValidText(input,
                        task instanceof AssignmentTask ? "Enter new submission type" : "Enter new exam type",
                        "Task type");
                if (detail == null) continue;
                updated = manager.editSpecificDetails(index, subject, detail);
            }

            if (updated) {
                System.out.println("Task updated successfully.");
                save(files, manager);
            } else {
                System.out.println("Update rejected: a duplicate or invalid value was detected.");
            }
        }
    }

    private static void deleteTask(Scanner input, TaskManager manager, TaskFileManager files) {
        int index = chooseTask(input, manager);
        if (index < 0) return;
        manager.getTaskAt(index).displayTask();
        System.out.println("Delete this task?\n1. Yes\n2. No");
        if (InputValidator.getValidChoice(input, 1, 2) == 1) {
            manager.deleteTask(index);
            System.out.println("Task deleted.");
            save(files, manager);
        } else System.out.println("Deletion cancelled.");
    }

    private static void displaySummary(TaskManager manager) {
        int total = manager.getTaskCount();
        if (total == 0) { System.out.println("No tasks found."); return; }
        int completed = manager.getCompletedCount();
        System.out.println("\n===== TASK SUMMARY =====");
        System.out.println("Total tasks: " + total);
        System.out.println("Completed: " + completed);
        System.out.println("Pending: " + (total - completed));
        System.out.printf("Completion: %.2f%%%n", completed * 100.0 / total);
    }

    private static void searchTasks(Scanner input, TaskManager manager) {
        System.out.println("1. Search by title or subject\n2. Search by deadline");
        int choice = InputValidator.getValidChoice(input, 1, 2);
        List<Task> matches;
        if (choice == 1) {
            String keyword = InputValidator.getValidText(input, "Enter title/subject keyword", "Keyword");
            if (keyword == null) return;
            matches = manager.searchTasks(keyword);
        } else {
            LocalDate date = InputValidator.getValidDate(input, true);
            if (date == null) return;
            matches = manager.searchTasks(date);
        }
        if (matches.isEmpty()) System.out.println("No matching tasks found.");
        else displayTasks(matches);
    }

    private static void filterTasks(Scanner input, TaskManager manager) {
        System.out.println("1. Pending tasks\n2. Completed tasks");
        int choice = InputValidator.getValidChoice(input, 1, 2);
        List<Task> matches = manager.filterTasksByStatus(choice == 2);
        if (matches.isEmpty()) System.out.println("No matching tasks found.");
        else displayTasks(matches);
    }

    private static int chooseTask(Scanner input, TaskManager manager) {
        if (manager.getTaskCount() == 0) {
            System.out.println("No tasks available.");
            return -1;
        }
        displayTasks(manager.getTasks());
        return InputValidator.getValidTaskIndex(input, manager.getTaskCount());
    }

    private static void displayTasks(List<Task> tasks) {
        if (tasks.isEmpty()) { System.out.println("No tasks found."); return; }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println("Task " + (i + 1) + ":");
            tasks.get(i).displayTask();
        }
    }

    private static void save(TaskFileManager files, TaskManager manager) {
        if (!files.saveTasks(manager)) System.out.println("Warning: changes could not be saved.");
    }
}
