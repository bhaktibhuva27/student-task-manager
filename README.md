# Student Task & Deadline Manager

A console-based Java application that helps students manage their academic tasks, deadlines, and completion status.

## Features

- Add new Assignment and Exam tasks with titles and deadlines.
- View all saved tasks with task-specific details.
- Mark tasks as completed or incomplete.
- Edit task titles and deadlines.
- Delete tasks.
- Search tasks by title or deadline.
- Sort tasks by deadline.
- Filter tasks by completion status.
- Validate user input.
- Prevent duplicate tasks.
- Reject empty titles and invalid or past deadlines.
- Automatically save tasks to a file.
- Load previously saved tasks when the application starts.
- Validate task data when loading from a file.
- Display task completion summary with completion percentage.
- Show task details before confirming deletion.

## Technologies Used

- Java
- IntelliJ IDEA
- File Handling
- ArrayList
- Java Date and Time API

## Project Structure

- `Main.java` – Main menu and application control.
- `Task.java` – Abstract parent class containing common task properties and methods.
- `AssignmentTask.java` – Assignment-specific task implementation.
- `ExamTask.java` – Exam-specific task implementation.
- `TaskManager.java` – Task management operations.
- `InputValidator.java` – Input validation.
- `TaskFileManager.java` – Saving and loading tasks.

## Data Storage

The application uses a text file (`tasks.txt`) to store task information.

Tasks are automatically loaded when the application starts and saved when changes are made.

The application supports both legacy task records and the updated format for Assignment and Exam tasks.

## Concepts Practiced

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Abstraction
- Inheritance
- Runtime Polymorphism
- Method Overriding
- ArrayList
- Exception Handling
- Input Validation
- File Handling
- Java Date and Time API
- Helper Methods
- Method Overloading
- Git and GitHub

## Version History

### Version 1.0

- Basic task creation and viewing.

### Version 1.1

- Added task editing and deletion.
- Added completion status management.

### Version 1.2

- Improved input validation.
- Added deadline validation.

### Version 1.3

- Added file-based storage.
- Added automatic task loading and saving.
- Added duplicate task prevention.
- Improved file handling and validation.
- Improved menu navigation.

### Version 1.3.1

- Refactored code using reusable helper methods.
- Improved code organization.
- Reduced repeated code.
- Improved task selection and menu handling.
- Added task completion summary with percentage.
- Improved deletion confirmation by displaying task details before deletion.

### Version 1.4

- Added task searching by title and deadline.
- Added task sorting by deadline.
- Added task filtering by completion status.
- Improved input handling and menu navigation.
- Improved task management consistency.

### Version 2.0

- Introduced an abstract Task parent class.
- Added AssignmentTask and ExamTask subclasses.
- Implemented inheritance to reuse common task properties and methods.
- Implemented runtime polymorphism using method overriding.
- Added task-specific details for assignments and exams.
- Updated task creation, display, and file storage to support different task types.
- Maintained backward compatibility with previously saved task records.

## Future Improvements

- Add task priorities and categories.
- Introduce database storage.
- Improve application structure using advanced OOP concepts.
- Develop a graphical user interface.
- Expand application testing and error handling.

---

**Current Version:** 2.0  
**Project Status:** Ongoing
