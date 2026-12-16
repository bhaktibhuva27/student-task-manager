import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;

public class TaskFileManager {

    public void createTaskFile() {

        File file = new File("tasks.txt");

        try {
            boolean created = file.createNewFile();

            if (created) {
                System.out.println("File created successfully!");
            } else {
                System.out.println("File already exists!");
            }

        } catch (IOException e) {
            System.out.println("Error creating file!");
        }
    }
    public boolean saveTasks(TaskManager taskManager) {

        Path tempFile = Path.of("tasks.tmp");
        Path originalFile = Path.of("tasks.txt");

        try (FileWriter writer = new FileWriter(tempFile.toFile())) {

            for (int i = 0; i < taskManager.getTaskCount(); i++) {

                Task task = taskManager.getTaskAt(i);

                if (task instanceof AssignmentTask) {

                    AssignmentTask assignment = (AssignmentTask) task;

                    writer.write(
                            "ASSIGNMENT|" +
                                    task.getTitle() + "|" +
                                    task.getDeadline() + "|" +
                                    task.isCompleted() + "|" +
                                    assignment.getSubject() + "|" +
                                    assignment.getSubmissionType() + "\n"
                    );

                } else if (task instanceof ExamTask) {

                    ExamTask exam = (ExamTask) task;

                    writer.write(
                            "EXAM|" +
                                    task.getTitle() + "|" +
                                    task.getDeadline() + "|" +
                                    task.isCompleted() + "|" +
                                    exam.getSubject() + "|" +
                                    exam.getExamType() + "\n"
                    );
                }
                else {

                System.out.println("Unsupported task type! Could not save tasks.");
                return false;
                }
            }

        } catch (IOException e) {
            System.out.println("Error writing temporary file: " + e.getMessage());
            return false;
        }

        // Replace the original file only after writing succeeds
        try {
            Files.move(
                    tempFile,
                    originalFile,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );

            return true;

        } catch (AtomicMoveNotSupportedException e) {

            // Atomic move is not supported, so use a normal replacement.
            try {
                Files.move(tempFile,originalFile,StandardCopyOption.REPLACE_EXISTING);

                return true;

            } catch (IOException secondError) {
                System.out.println("Could not save tasks: " + secondError.getMessage());
                return false;
            }

        } catch (IOException e) {
            System.out.println("Error replacing task file: " + e.getMessage());
            return false;
        }
    }
    public boolean loadTasks(TaskManager taskManager) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("tasks.txt"))) {

            String line;
            int loadedCount = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] details = line.split("\\|", -1);

                Task task = null;

                // Load old three-field records
                if (details.length == 3) {

                    String title = details[0].trim();
                    String deadline = details[1].trim();
                    String completedValue = details[2].trim();
                    if (title.isEmpty()) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    try {
                        LocalDate.parse(deadline);
                    } catch (DateTimeParseException e) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    if (!completedValue.equals("true")
                            && !completedValue.equals("false")) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    task = new AssignmentTask(
                            title, deadline, "General", "Not specified"
                    );

                    task.setCompleted(Boolean.parseBoolean(completedValue));

                }

                // Load new six-field records
                else if (details.length == 6) {

                    String type = details[0].trim();
                    String title = details[1].trim();
                    String deadline = details[2].trim();
                    String completedValue = details[3].trim();
                    String subject = details[4].trim();
                    String taskType = details[5].trim();

                    if (title.isEmpty() || subject.isEmpty()
                            || taskType.isEmpty()) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    try {
                        LocalDate.parse(deadline);
                    } catch (DateTimeParseException e) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    if (!completedValue.equals("true")
                            && !completedValue.equals("false")) {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    if (type.equals("ASSIGNMENT")) {

                        task = new AssignmentTask(
                                title, deadline, subject, taskType
                        );

                    } else if (type.equals("EXAM")) {

                        task = new ExamTask(
                                title, deadline, subject, taskType
                        );

                    } else {
                        System.out.println("Skipping invalid task record!");
                        continue;
                    }

                    task.setCompleted(Boolean.parseBoolean(completedValue));

                } else {
                    System.out.println("Skipping invalid task record!");
                    continue;
                }

                boolean added = taskManager.addTask(task);

                if (added) {
                    loadedCount++;
                } else {
                    System.out.println("Skipping duplicate task record!");
                }
            }

            if (loadedCount == 0) {
                System.out.println("No saved tasks found!");
            } else {
                System.out.println(loadedCount + " tasks loaded successfully!");
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
            return false;
        }
    }

}
