import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {
    public static class InputEndedException extends RuntimeException {
        public InputEndedException() { super("Input stream ended."); }
    }

    public static String readInput(Scanner input) {
        if (!input.hasNextLine()) throw new InputEndedException();
        return input.nextLine();
    }

    // Entering "cancel" returns null. EOF is reported to Main, not System.exit().
    public static String getValidTitle(Scanner input, String message) {
        while (true) {
            System.out.print(message + " (or type cancel): ");
            String value = readInput(input).trim();
            if (value.equalsIgnoreCase("cancel")) return null;
            if (value.isEmpty()) System.out.println("Title cannot be empty.");
            else if (value.contains("|")) System.out.println("Title cannot contain |.");
            else return value;
        }
    }

    public static String getValidText(Scanner input, String message, String fieldName) {
        while (true) {
            System.out.print(message + " (or type cancel): ");
            String value = readInput(input).trim();
            if (value.equalsIgnoreCase("cancel")) return null;
            if (value.isEmpty()) System.out.println(fieldName + " cannot be empty.");
            else if (value.contains("|")) System.out.println(fieldName + " cannot contain |.");
            else return value;
        }
    }

    public static int getValidChoice(Scanner input, int min, int max) {
        while (true) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            String value = readInput(input).trim();
            try {
                int choice = Integer.parseInt(value);
                if (choice >= min && choice <= max) return choice;
            } catch (NumberFormatException ignored) { }
            System.out.println("Invalid choice. Please enter a number from " + min + " to " + max + ".");
        }
    }

    public static LocalDate getValidDate(Scanner input, boolean allowPastDate) {
        while (true) {
            System.out.print("Enter deadline (YYYY-MM-DD), or cancel: ");
            String value = readInput(input).trim();
            if (value.equalsIgnoreCase("cancel")) return null;
            try {
                LocalDate date = LocalDate.parse(value);
                if (!allowPastDate && date.isBefore(LocalDate.now())) {
                    System.out.println("Deadline cannot be in the past.");
                    continue;
                }
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD.");
            }
        }
    }

    // Prompts for a human task number, then returns the zero-based index used everywhere in TaskManager.
    public static int getValidTaskIndex(Scanner input, int taskCount) {
        while (true) {
            System.out.print("Enter task number (or 0 to cancel): ");
            String value = readInput(input).trim();
            try {
                int number = Integer.parseInt(value);
                if (number == 0) return -1;
                if (number >= 1 && number <= taskCount) return number - 1;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a task number between 1 and " + taskCount + ", or 0 to cancel.");
        }
    }
}
