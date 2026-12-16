public abstract class Task {

    private String title;
    private String deadline;
    private boolean completed;

    public Task(String title, String deadline) {
        this.title = title;
        this.deadline = deadline;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void displayTask() {
        System.out.println("-------------------------");
        System.out.println("Task: " + title);
        System.out.println("Deadline: " + deadline);
        System.out.println("Status: " + (completed ? "Completed": "Pending"));
        displayDetails();
        System.out.println("-------------------------");
    }
    public abstract void displayDetails();
}
