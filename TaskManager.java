import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskManager {
    private final ArrayList<Task> tasks = new ArrayList<>();

    public boolean addTask(Task task) {
        if (task == null || isDuplicateTask(task, -1)) return false;
        tasks.add(task);
        return true;
    }

    // All TaskManager selection methods use zero-based indexes.
    public int getTaskCount() { return tasks.size(); }

    public Task getTaskAt(int index) {
        checkIndex(index);
        return tasks.get(index);
    }

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public boolean updateCompletionStatus(int index, boolean completed) {
        if (!isValidIndex(index)) return false;
        tasks.get(index).setCompleted(completed);
        return true;
    }

    public boolean deleteTask(int index) {
        if (!isValidIndex(index)) return false;
        tasks.remove(index);
        return true;
    }

    public boolean isDuplicateTask(Task candidate, int excludedIndex) {
        for (int i = 0; i < tasks.size(); i++) {
            if (i == excludedIndex) continue;
            Task existing = tasks.get(i);

            boolean sameTitle = existing.getTitle().equalsIgnoreCase(candidate.getTitle());
            boolean sameDeadline = existing.getDeadline().equals(candidate.getDeadline());
            boolean sameSubject = subjectOf(existing).equalsIgnoreCase(subjectOf(candidate));
            boolean sameKind = existing.getClass().equals(candidate.getClass());

            if (sameTitle && sameDeadline && sameSubject && sameKind) return true;
        }
        return false;
    }

    private String subjectOf(Task task) {
        if (task instanceof AssignmentTask a) return a.getSubject();
        if (task instanceof ExamTask e) return e.getSubject();
        return "";
    }

    public boolean editTaskDetails(int index, String newTitle, LocalDate newDeadline) {
        if (!isValidIndex(index)) return false;
        Task task = tasks.get(index);
        String title = newTitle == null ? task.getTitle() : newTitle;
        LocalDate deadline = newDeadline == null ? task.getDeadline() : newDeadline;

        Task candidate = copyWithDetails(task, title, deadline);
        if (isDuplicateTask(candidate, index)) return false;

        task.setTitle(title);
        task.setDeadline(deadline);
        return true;
    }

    public boolean editSpecificDetails(int index, String subject, String taskType) {
        if (!isValidIndex(index)) return false;
        Task task = tasks.get(index);
        String newSubject = subject == null ? subjectOf(task) : subject.trim();
        String newType = taskType == null ? typeOf(task) : taskType.trim();

        if (newSubject.isEmpty() || newSubject.contains("|") ||
                newType.isEmpty() || newType.contains("|")) return false;

        Task candidate;
        if (task instanceof AssignmentTask)
            candidate = new AssignmentTask(task.getTitle(), task.getDeadline().toString(), newSubject, newType);
        else
            candidate = new ExamTask(task.getTitle(), task.getDeadline().toString(), newSubject, newType);

        if (isDuplicateTask(candidate, index)) return false;

        if (task instanceof AssignmentTask a) {
            a.setSubject(newSubject);
            a.setSubmissionType(newType);
        } else if (task instanceof ExamTask e) {
            e.setSubject(newSubject);
            e.setExamType(newType);
        }
        return true;
    }

    private Task copyWithDetails(Task task, String title, LocalDate deadline) {
        if (task instanceof AssignmentTask a)
            return new AssignmentTask(title, deadline.toString(), a.getSubject(), a.getSubmissionType());
        ExamTask e = (ExamTask) task;
        return new ExamTask(title, deadline.toString(), e.getSubject(), e.getExamType());
    }

    private String typeOf(Task task) {
        if (task instanceof AssignmentTask a) return a.getSubmissionType();
        return ((ExamTask) task).getExamType();
    }

    public List<Task> searchTasks(String keyword) {
        if (keyword == null || keyword.isBlank()) return List.of();
        String term = keyword.trim().toLowerCase();
        List<Task> matches = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(term) || task.matchesSubject(term))
                matches.add(task);
        }
        return matches;
    }

    public List<Task> searchTasks(LocalDate deadline) {
        List<Task> matches = new ArrayList<>();
        for (Task task : tasks)
            if (task.getDeadline().equals(deadline)) matches.add(task);
        return matches;
    }

    public List<Task> sortTasksByDeadline() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::getDeadline).thenComparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    public List<Task> filterTasksByStatus(boolean completed) {
        List<Task> filtered = new ArrayList<>();
        for (Task task : tasks)
            if (task.isCompleted() == completed) filtered.add(task);
        return filtered;
    }

    public int getCompletedCount() {
        int count = 0;
        for (Task task : tasks) if (task.isCompleted()) count++;
        return count;
    }

    private boolean isValidIndex(int index) { return index >= 0 && index < tasks.size(); }
    private void checkIndex(int index) {
        if (!isValidIndex(index)) throw new IndexOutOfBoundsException("Invalid task index: " + index);
    }
}
