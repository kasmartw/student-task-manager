import java.util.ArrayList;
import java.util.Scanner;

// This class represents one task in the student task manager.
class Task {
    // This variable stores the task description.
    private String description;

    // This variable stores whether the task is completed or not.
    private boolean completed;

    // Constructor used when a new task is created.
    public Task(String description) {
        this.description = description;
        this.completed = false;
    }

    // This method returns the task description.
    public String getDescription() {
        return description;
    }

    // This method returns true if the task is completed.
    public boolean isCompleted() {
        return completed;
    }

    // This method changes the task status to completed.
    public void markCompleted() {
        completed = true;
    }

    // This method returns the status as simple text.
    public String getStatusText() {
        if (completed) {
            return "Completed";
        } else {
            return "Pending";
        }
    }
}

// Main class where the program starts.
public class Main {
    // Scanner reads user input from the keyboard.
    private static Scanner input = new Scanner(System.in);

    // ArrayList stores all the tasks entered by the user.
    private static ArrayList<Task> tasks = new ArrayList<Task>();

    public static void main(String[] args) {
        boolean keepRunning = true;

        System.out.println("Student Task Manager");
        System.out.println("This program helps a student organize school tasks.\n");

        // This loop keeps the program running until the user chooses exit.
        while (keepRunning) {
            showMenu();

            int choice = readNumber("Choose an option: ");

            if (choice == 1) {
                addTask();
            } else if (choice == 2) {
                viewTasks();
            } else if (choice == 3) {
                markTaskCompleted();
            } else if (choice == 4) {
                removeTask();
            } else if (choice == 5) {
                keepRunning = false;
                System.out.println("Goodbye. Your task manager is now closed.");
            } else {
                System.out.println("Invalid option. Please choose a number from 1 to 5.\n");
            }
        }
    }

    // This method shows the main menu.
    public static void showMenu() {
        System.out.println("Menu");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as completed");
        System.out.println("4. Remove a task");
        System.out.println("5. Exit");
    }

    // This method adds a task to the list.
    public static void addTask() {
        System.out.print("Enter the task description: ");
        String description = input.nextLine();

        if (description.trim().isEmpty()) {
            System.out.println("Task was not added because the description was empty.\n");
        } else {
            Task newTask = new Task(description);
            tasks.add(newTask);
            System.out.println("Task added successfully.\n");
        }
    }

    // This method displays all tasks.
    public static void viewTasks() {
        if (tasks.size() == 0) {
            System.out.println("There are no tasks in the list yet.\n");
        } else {
            System.out.println("Current Tasks");

            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                System.out.println((i + 1) + ". " + task.getDescription() + " - " + task.getStatusText());
            }

            System.out.println();
        }
    }

    // This method marks a task as completed.
    public static void markTaskCompleted() {
        if (tasks.size() == 0) {
            System.out.println("There are no tasks to mark as completed.\n");
            return;
        }

        viewTasks();

        int taskNumber = readNumber("Enter the number of the task to mark as completed: ");

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number. No task was changed.\n");
        } else {
            tasks.get(taskNumber - 1).markCompleted();
            System.out.println("Task marked as completed.\n");
        }
    }

    // This method removes a task from the list.
    public static void removeTask() {
        if (tasks.size() == 0) {
            System.out.println("There are no tasks to remove.\n");
            return;
        }

        viewTasks();

        int taskNumber = readNumber("Enter the number of the task to remove: ");

        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number. No task was removed.\n");
        } else {
            tasks.remove(taskNumber - 1);
            System.out.println("Task removed successfully.\n");
        }
    }

    // This method safely reads a number from the user.
    public static int readNumber(String message) {
        System.out.print(message);
        String userInput = input.nextLine();

        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
}