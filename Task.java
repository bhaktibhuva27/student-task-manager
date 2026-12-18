import java.time.LocalDate;

public abstract class Task {
    private String title;
    private LocalDate deadline;
    private boolean completed;

    protected Task(String title, LocalDate deadline) {
        setTitle(title);
        setDeadline(deadline);
        this.completed = false;
    }

    protected Task(String title, String deadline) {
        this(title, LocalDate.parse(deadline));
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank() || title.contains("|"))
            throw new IllegalArgumentException("Invalid task title.");
        this.title = title.trim();
    }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) {
        if (deadline == null) throw new IllegalArgumentException("Deadline is required.");
        this.deadline = deadline;
    }
    public void setDeadline(String deadline) { setDeadline(LocalDate.parse(deadline)); }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public void displayTask() {
        LocalDate today = LocalDate.now();
        String marker = "";
        if (!completed && deadline.isBefore(today)) marker = " [OVERDUE]";
        else if (!completed && !deadline.isAfter(today.plusDays(3))) marker = " [DUE SOON]";

        System.out.println("-------------------------");
        System.out.println("Task: " + title + marker);
        System.out.println("Deadline: " + deadline);
        System.out.println("Status: " + (completed ? "Completed" : "Pending"));
        displayDetails();
        System.out.println("-------------------------");
    }

    public abstract void displayDetails();
    public abstract String toFileRecord();
    public abstract boolean matchesSubject(String keyword);
}
