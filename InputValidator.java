
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputValidator {

    public static String getValidTitle(Scanner input) {
        System.out.print("Enter task title: ");
        String title = input.nextLine();

        while (title.trim().isEmpty() || title.contains("|")) {
            if (title.trim().isEmpty()) {
                System.out.println("Title cannot be empty!");
            } else {
                System.out.println("Title cannot contain the | character!");
            }

            System.out.print("Enter task title again: ");
            title = input.nextLine();
        }

        return title.trim();
    }

    public static int getValidChoice(Scanner input) {
        while (true) {
            String choice = input.nextLine();

            try {
                return Integer.parseInt(choice);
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
        while (true) {
            System.out.print("Enter deadline (YYYY-MM-DD): ");
            String date = input.nextLine();

            try {
                LocalDate enteredDate = LocalDate.parse(date);

                if (enteredDate.isBefore(LocalDate.now())) {
                    System.out.println("Deadline cannot be in the past!");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please enter again.");
            }
        }
    }
    public static int getValidTaskNumber(Scanner input, int taskCount) {
        while (true) {

            System.out.print("Enter task number: ");
            String number = input.nextLine();

            int taskNumber;

            try {
                taskNumber = Integer.parseInt(number);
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

