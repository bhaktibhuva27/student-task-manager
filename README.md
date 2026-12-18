# Student Task Manager

A simple Java console app for tracking assignments and exams. Add tasks with a deadline and subject, mark them as done, search and sort your list, and keep everything saved in a text file between runs.

## Features

* Add assignments (with a submission type) and exams (with an exam type)
* View all tasks, sort them by deadline, or filter them by pending or completed
* Search by title or subject keyword, or find the tasks due on a specific date
* Change completion status, edit details, or delete a task
* Status markers on each task:
   * OVERDUE: still pending and past its deadline
   * DUE SOON: still pending and due within the next 3 days
* Summary showing total, completed, and pending tasks, plus the completion percentage
* Automatic saving to `tasks.txt` after every change
* Input checks: no blank fields, no `|` character, and type `cancel` to go back
* Duplicate tasks (same title, deadline, subject and type) are rejected
* Plain Java with no external libraries and no build tool

## Project structure

```
.
├── Main.java             # menu and user interaction
├── Task.java             # abstract base class: title, deadline, completion status
├── AssignmentTask.java   # assignment with a subject and submission type
├── ExamTask.java         # exam with a subject and exam type
├── TaskManager.java      # stores tasks; add, edit, delete, search, sort, filter
├── TaskFileManager.java  # saves and loads tasks.txt
├── InputValidator.java   # reads and validates user input
└── tasks.txt             # created automatically on first run
```

## Getting started

1. Install Java 16 or newer. Check your version with `java -version`.
2. Keep all the `.java` files in the same folder.
3. Open a terminal in that folder and compile the project:

```
javac *.java
```

4. Start the app:

```
java Main
```

The app creates `tasks.txt` in the folder you run it from on the first launch. No database or installation is needed.

## How it works

* `Main` runs the menu loop and calls `TaskManager` for every change. The menu has ten options, and option 10 exits.
* `Task` is an abstract base class with the title, deadline, and completion status. Its `displayTask` method adds the OVERDUE and DUE SOON markers.
* `AssignmentTask` and `ExamTask` extend `Task` and add a subject plus a submission type or exam type.
* `TaskManager` holds the list. A new task is a duplicate when its title, deadline, subject, and kind match an existing task. Title and subject comparisons ignore case.
* `InputValidator` reads every answer and repeats the prompt until the input is valid. Typing `cancel` backs out of a text prompt, and typing `0` cancels a task-number prompt.
* `TaskFileManager` writes each task as one line in `tasks.txt`, with fields separated by `|`. It writes to `tasks.tmp` first and then replaces `tasks.txt`, so a failed save does not damage the existing file.

Saved lines look like this:

```
ASSIGNMENT|Math lab report|2026-12-20|false|Mathematics|Upload PDF
EXAM|Physics midterm|2026-12-22|false|Physics|Written
```

* On startup, invalid or duplicate lines are skipped and a message is printed. Older three-field lines (`title|deadline|completed`) are still loaded as assignments with the subject "General".

## Customizing

* Due-soon window: change `plusDays(3)` in `displayTask` in `Task.java`.
* Data file name: change `TASK_FILE` in `TaskFileManager.java`.
* Menu text and options: edit `displayMainMenu` and the `switch` in `Main.java`.
* Input rules and messages: edit `InputValidator.java`.
* New task type: create a class that extends `Task` and implements `displayDetails`, `toFileRecord`, and `matchesSubject`. Then add it to `parseRecord` in `TaskFileManager.java` and to `addTask` in `Main.java`.
