import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;

public class TaskFileManager {
    public static final String TASK_FILE = "tasks.txt";
    private final Path originalFile;
    private final Path tempFile;

    public TaskFileManager() {
        this(Path.of(TASK_FILE));
    }

    // Constructor also makes file handling testable with temporary directories.
    public TaskFileManager(Path taskFile) {
        this.originalFile = taskFile;
        this.tempFile = taskFile.resolveSibling("tasks.tmp");
    }

    public void createTaskFile() {
        try {
            if (Files.notExists(originalFile)) {
                Files.createFile(originalFile);
                System.out.println("Task file created.");
            }
        } catch (IOException e) {
            System.out.println("Could not create task file: " + e.getMessage());
        }
    }

    public boolean saveTasks(TaskManager taskManager) {
        boolean saved = false;
        try {
            try (var writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)) {
                for (Task task : taskManager.getTasks())
                    writer.write(task.toFileRecord() + System.lineSeparator());
            }

            try {
                Files.move(tempFile, originalFile,
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tempFile, originalFile, StandardCopyOption.REPLACE_EXISTING);
            }
            saved = true;
            return true;
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not save tasks: " + e.getMessage());
            return false;
        } finally {
            if (!saved) {
                try { Files.deleteIfExists(tempFile); }
                catch (IOException e) {
                    System.out.println("Could not clean temporary file: " + e.getMessage());
                }
            }
        }
    }

    public boolean loadTasks(TaskManager taskManager) {
        int loaded = 0;
        int invalid = 0;
        int lineNumber = 0;
        try (BufferedReader reader = Files.newBufferedReader(originalFile, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                try {
                    Task task = parseRecord(line);
                    if (taskManager.addTask(task)) loaded++;
                    else {
                        invalid++;
                        System.out.println("Skipping duplicate task record on line " + lineNumber + ".");
                    }
                } catch (RuntimeException e) {
                    invalid++;
                    System.out.println("Skipping invalid task record on line " + lineNumber + ": " + e.getMessage());
                }
            }

            if (loaded > 0) System.out.println(loaded + " task(s) loaded successfully.");
            else if (invalid > 0)
                System.out.println("No valid saved tasks were found. " + invalid + " record(s) were rejected.");
            else System.out.println("No saved tasks found.");
            return true;
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
            return false;
        }
    }

    private Task parseRecord(String line) {
        String[] fields = line.split("\\|", -1);

        // Legacy format: title|deadline|completed
        if (fields.length == 3) {
            String title = fields[0].trim();
            LocalDate deadline = LocalDate.parse(fields[1].trim());
            boolean completed = parseBoolean(fields[2].trim());
            AssignmentTask legacy = new AssignmentTask(title, deadline.toString(), "General", "Not specified");
            legacy.setCompleted(completed);
            return legacy;
        }

        // Current format: TYPE|title|deadline|completed|subject|task-specific-type
        if (fields.length != 6) throw new IllegalArgumentException("Expected 3 or 6 fields.");

        String type = fields[0].trim();
        String title = fields[1].trim();
        LocalDate deadline = LocalDate.parse(fields[2].trim());
        boolean completed = parseBoolean(fields[3].trim());
        String subject = fields[4].trim();
        String taskType = fields[5].trim();

        Task task;
        if (type.equals("ASSIGNMENT"))
            task = new AssignmentTask(title, deadline.toString(), subject, taskType);
        else if (type.equals("EXAM"))
            task = new ExamTask(title, deadline.toString(), subject, taskType);
        else throw new IllegalArgumentException("Unknown task type '" + type + "'.");

        task.setCompleted(completed);
        return task;
    }

    private boolean parseBoolean(String value) {
        if (!value.equals("true") && !value.equals("false"))
            throw new IllegalArgumentException("Completion value must be true or false.");
        return Boolean.parseBoolean(value);
    }
}
