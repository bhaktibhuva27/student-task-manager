import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputValidator {

    public static String readInput(Scanner input) {
        if(!input.hasNextLine()) {
            System.out.println("\nInput ended. Exiting...");
            System.exit(0);
        }
        return input.nextLine();
    }
    public static String getValidTitle(Scanner input,String message) {
        System.out.print(message);
        String title = readInput(input);

        while (title.trim().isEmpty() || title.contains("|")) {
            if (title.trim().isEmpty()) {
                System.out.println("Title cannot be empty!");
            } else {
                System.out.println("Title cannot contain the | character!");
            }

            System.out.print("Enter task title again: ");
            title = readInput(input);
        }

        return title.trim();
    }
    public static int getValidChoice(Scanner input) {
        while (true) {
            String choice = readInput(input);

            try {
                return Integer.parseInt(choice.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                System.out.print("Enter your choice again: ");
            }
        }
    }
    public static int getValidChoice(Scanner input, int min, int max) {
        while (true) {
            int choice = getValidChoice(input);

            if (choice >= min && choice <= max) {
                return choice;
            }

            System.out.println("Invalid choice! Please enter a number between "
                    + min + " and " + max + ".");
            System.out.print("Enter your choice again: ");
        }
    }
    public static String getValidDate(Scanner input) {
        return getValidDate(input, false);
    }
    public static String getValidDate(Scanner input,boolean allowPastDate) {
        while (true) {
            System.out.print("Enter deadline (YYYY-MM-DD): ");
            String date = readInput(input);

            try {
                date = date.trim();
                LocalDate enteredDate = LocalDate.parse(date);

                if (!allowPastDate && enteredDate.isBefore(LocalDate.now())) {
                    System.out.println("Deadline cannot be in the past!");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please enter again.");
            }
        }
    }
    public static String getValidText(Scanner input, String message, String fieldName) {

        System.out.print(message);
        String text = readInput(input).trim();

        while (text.isEmpty() || text.contains("|")) {

            if (text.isEmpty()) {
                System.out.println(fieldName + " cannot be empty!");
            } else {
                System.out.println(fieldName + " cannot contain the | character!");
            }

            System.out.print("Please enter again: ");
            text = readInput(input).trim();
        }

        return text;
    }
    public static int getValidTaskNumber(Scanner input, int taskCount) {
        while (true) {

            System.out.print("Enter task number: ");
            String number = readInput(input);

            int taskNumber;

            try {
                taskNumber = Integer.parseInt(number.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid task number.");
                continue;
            }

            if (taskNumber >= 1 && taskNumber <= taskCount) {
                return taskNumber;
            }

            System.out.println("Invalid task number! Please try again.");
        }
    }
}

