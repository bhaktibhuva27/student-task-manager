import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Comparator;

public class TaskManager {
    private ArrayList<Task> tasks;
    public TaskManager() {
        tasks = new ArrayList<>();
    }
    public boolean addTask(Task task) {

        if (isDuplicateTask(task.getTitle(), task.getDeadline(), 0)) {
            return false;
        }

        tasks.add(task);
        return true;
    }
    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {

            System.out.println("Task Number: " + (i + 1));

            tasks.get(i).displayTask();

            System.out.println("-------------------");
        }
    }
    public int getTaskCount(){
        return tasks.size();
    }
    public boolean updateCompletionStatus(int taskNumber, boolean completed) {

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            return false;
        }

        Task task = tasks.get(taskNumber - 1);
        task.setCompleted(completed);

        return true;
    }
    public void deleteTask(int taskNumber){
        if(taskNumber > tasks.size() || taskNumber < 1){
            System.out.println("Invalid task number!");
            return;
        }
        tasks.remove(taskNumber-1);
        System.out.println("Task deleted successfully!");
    }
    public Task getTaskAt(int index){
        return tasks.get(index);
    }
    private boolean isDuplicateTask(String title, String deadline, int excludedTaskNumber) {

        for (int i = 0; i < tasks.size(); i++) {

            if (i == excludedTaskNumber - 1) {
                continue;
            }

            Task existingTask = tasks.get(i);

            boolean sameTitle = existingTask.getTitle()
                    .trim()
                    .equalsIgnoreCase(title.trim());

            boolean sameDeadline = existingTask.getDeadline()
                    .equals(deadline);

            if (sameTitle && sameDeadline) {
                return true;
            }
        }

        return false;
    }
    public boolean editTaskDetails(int taskNumber, String newTitle, String newDeadline) {

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            return false;
        }

        Task task = tasks.get(taskNumber - 1);

        // Use existing values when a field is not being edited.
        String title = (newTitle == null)
                ? task.getTitle() : newTitle;

        String deadline = (newDeadline == null)
                ? task.getDeadline() : newDeadline;

        if (isDuplicateTask(title, deadline, taskNumber)) {
            return false;
        }

        task.setTitle(title);
        task.setDeadline(deadline);

        return true;
    }
    public void displayTaskSummary() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        int totalTasks = tasks.size();
        int completedTasks = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                completedTasks++;
            }
        }
        int pendingTasks = totalTasks - completedTasks;
        double completionPercentage =(completedTasks * 100.0) / totalTasks;
        System.out.println("\n========== TASK SUMMARY ==========");
        System.out.println("Total Tasks: " + totalTasks);
        System.out.println("Completed Tasks: " + completedTasks);
        System.out.println("Pending Tasks: " + pendingTasks);
        System.out.printf("Completion Percentage: %.2f%%%n",completionPercentage);
        System.out.println("==================================");
    }
    public boolean searchTasks(String keyword) {
        keyword = keyword.trim().toLowerCase();
        if (keyword.isEmpty()) {
            return false;
        }
        boolean found = false;
        for(Task task : tasks){
            if(task.getTitle().toLowerCase().contains(keyword)){
                System.out.println("Task Number: " + (tasks.indexOf(task)+ 1));
                task.displayTask();
                found = true;
            }
        }
        return found;
    }
    public boolean searchTasks(LocalDate deadline){
        boolean found = false;
        for(Task task : tasks){
            if (LocalDate.parse(task.getDeadline()).equals(deadline)){
                System.out.println("Task Number: " + (tasks.indexOf(task)+ 1));
                task.displayTask();
                found = true;
            }
        }
        return found;
    }
    public void sortTasksByDeadline() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        ArrayList<Task> sortedTasks = new ArrayList<>(tasks);

        sortedTasks.sort(
                Comparator.comparing(task ->
                        LocalDate.parse(task.getDeadline())
                )
        );

        System.out.println("\n===== TASKS SORTED BY DEADLINE =====");

        for (Task task : sortedTasks) {
            System.out.println("Task Number: " + (tasks.indexOf(task)+1));
            task.displayTask();
        }
    }
    public void filterTasksByStatus(int statusChoice) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }

        boolean found = false;

        System.out.println("\n===== FILTERED TASKS =====");

        for (Task task : tasks) {

            if ((statusChoice == 1 && !task.isCompleted()) ||(statusChoice == 2 && task.isCompleted())) {
                System.out.println("Task Number: " + (tasks.indexOf(task) + 1));
                task.displayTask();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching tasks found!");
        }
    }
}
