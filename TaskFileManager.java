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

                String title = task.getTitle();
                String deadline = task.getDeadline();
                boolean completed = task.isCompleted();

                writer.write(title + "|" + deadline + "|" + completed + "\n");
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
                Files.move(
                        tempFile,
                        originalFile,
                        StandardCopyOption.REPLACE_EXISTING
                );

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

                String[] details = line.split("\\|", -1);

                // Check the number of fields
                if (details.length != 3) {
                    System.out.println("Skipping invalid task record!");
                    continue;
                }

                String title = details[0].trim();
                String deadline = details[1].trim();

                // Validate title
                if (title.isEmpty()) {
                    System.out.println("Skipping invalid task record!");
                    continue;
                }

                // Validate deadline
                try {
                    LocalDate.parse(deadline);
                } catch (DateTimeParseException e) {
                    System.out.println("Skipping invalid task record!");
                    continue;
                }

                // Validate completion status
                if (!details[2].equals("true")
                        && !details[2].equals("false")) {

                    System.out.println("Skipping invalid task record!");
                    continue;
                }

                boolean completed =
                        Boolean.parseBoolean(details[2]);

                // Create and restore task
                Task task = new Task(title, deadline);
                task.setCompleted(completed);

                boolean added = taskManager.addTask(task);

                if (added) {
                    loadedCount++;
                } else {
                    System.out.println("Skipping duplicate task record!");
                }
            }

            // Display loading result
            if (loadedCount == 0) {
                System.out.println("No saved tasks found!");
            } else {
                System.out.println(
                        loadedCount + " tasks loaded successfully!");
            }
            return true;

        } catch (IOException e) {
            System.out.println("Error loading tasks: "+ e.getMessage());
            return false;
        }
    }
}
