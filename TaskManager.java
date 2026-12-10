import java.util.ArrayList;
public class TaskManager {
    private ArrayList<Task> tasks;
    public TaskManager() {
        tasks = new ArrayList<>();
    }
    public boolean addTask(Task task) {

        for (Task existingTask : tasks) {

            boolean sameTitle = existingTask.getTitle()
                    .trim()
                    .equalsIgnoreCase(task.getTitle().trim());

            boolean sameDeadline = existingTask.getDeadline()
                    .equals(task.getDeadline());

            if (sameTitle && sameDeadline) {
                return false;
            }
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
    public void updateCompletionStatus(int taskNumber, boolean completed) {
        if (taskNumber > tasks.size() || taskNumber < 1) {
            System.out.println("Invalid task number!");
            return;
        }

        Task task = tasks.get(taskNumber - 1);
        task.setCompleted(completed);

        System.out.println("Task status updated successfully!");
    }
    public void editTaskTitle(int taskNumber, String newTitle) {

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        Task task = tasks.get(taskNumber - 1);

        if (isDuplicateTask(
                newTitle, task.getDeadline(), taskNumber)) {

            System.out.println("Duplicate task! Cannot update.");
            return;
        }

        task.setTitle(newTitle);
        System.out.println("Task title updated successfully!");
    }
    public void editTaskDeadline(int taskNumber, String newDeadline) {

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        Task task = tasks.get(taskNumber - 1);

        if (isDuplicateTask(
                task.getTitle(), newDeadline, taskNumber)) {

            System.out.println("Duplicate task! Cannot update.");
            return;
        }

        task.setDeadline(newDeadline);
        System.out.println("Task deadline updated successfully!");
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
    private boolean isDuplicateTask(
            String title, String deadline, int excludedTaskNumber) {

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
    public void editTaskDetails(
            int taskNumber, String newTitle, String newDeadline) {

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        if (isDuplicateTask(
                newTitle, newDeadline, taskNumber)) {

            System.out.println("Duplicate task! Cannot update.");
            return;
        }

        Task task = tasks.get(taskNumber - 1);

        task.setTitle(newTitle);
        task.setDeadline(newDeadline);

        System.out.println("Task updated successfully!");
    }
}
