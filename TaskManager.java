import java.util.ArrayList;
public class TaskManager {
    private ArrayList<Task> tasks;
    public TaskManager() {
        tasks = new ArrayList<>();
    }
    public void addTask(Task task){
        tasks.add(task);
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
    public void markTaskAsCompleted(int taskNumber){
        if(taskNumber > tasks.size() || taskNumber < 1){
            System.out.println("Invalid task number!");
            return;
        }
        Task task = tasks.get(taskNumber-1);
        if (task.isCompleted()) {
            System.out.println("Task is already completed!");
            return;
        }
        task.setCompleted(true);
        System.out.println("Task marked as completed!");
    }
    public void editTaskTitle(int taskNumber, String newTitle){
        if(taskNumber > tasks.size() || taskNumber < 1){
            System.out.println("Invalid task number!");
            return;
        }
        Task task = tasks.get(taskNumber-1);
        task.setTitle(newTitle);
        System.out.println("Task title updated successfully!");
    }
    public void editTaskDeadline(int taskNumber, String newDeadline) {

        if (taskNumber > tasks.size() || taskNumber < 1) {
            System.out.println("Invalid task number!");
            return;
        }

        Task task = tasks.get(taskNumber - 1);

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
}
