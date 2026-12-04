import java.util.ArrayList;
public class TaskManager {
    private ArrayList<Task> tasks;
    public TaskManager() {
        tasks = new ArrayList<>();
    }
    public void addTask(Task task){
        tasks.add(task);
    }
    public void viewTasks(){
        if (tasks.isEmpty()){
            System.out.println("There are no tasks in the system!");
            return;
        }
        for(Task task : tasks){
            task.displayTask();
            System.out.println("--------");
        }
    }
}
