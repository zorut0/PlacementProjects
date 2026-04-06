/*
Custom Task Scheduler
Instead of using a standard ArrayList, build a scheduler that manages tasks using your Singly Linked List implementation. This will help you understand how to manage memory and pointers manually.

Key Features: * Add tasks to the end of the list.

Remove a task from a specific position (e.g., "Delete task #3").

"Complete" a task (moving it to a 'Completed' list).

The Challenge: Implement a method to reverse the task list or sort tasks by priority using only your linked list logic.
*/

import java.util.Scanner;

class User {
    String name;
    String id;
    int age;
    String email;
    String phone;

    public User(String name, String id, int age, String email, String phone) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.email = email;
        this.phone = phone;
    }

    public void displayProfile() {
        System.out.println("User details:");
        System.out.println("  Name : " + name);
        System.out.println("  ID   : " + id);
        System.out.println("  Age  : " + age);
        System.out.println("  Email: " + email);
        System.out.println("  Phone: " + phone);
    }
}

class Task {
    String name;
    int priority;

    public Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }
}

class TaskNode {
    Task task;
    TaskNode next;

    public TaskNode(Task task) {
        this.task = task;
        this.next = null;
    }
}

public class TaskScheduler {
    private TaskNode head;
    private TaskNode completedHead;

    public TaskScheduler() {
        this.head = null;
        this.completedHead = null;
    }

    // Add a task to the end of the list
    public void addTask(String name, int priority) {
        Task newTask = new Task(name, priority);
        TaskNode newNode = new TaskNode(newTask);
        if (head == null) {
            head = newNode;
            return;
        }
        TaskNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Remove a task from a specific position
    public void removeTask(int position) {
        if (head == null)
            return;

        if (position == 0) {
            head = head.next;
            return;
        }

        TaskNode current = head;
        for (int i = 0; current != null && i < position - 1; i++) {
            current = current.next;
        }

        if (current == null || current.next == null)
            return;

        current.next = current.next.next;
    }

    // Complete a task and move it to the Completed list
    public void completeTask(int position) {
        if (head == null)
            return;

        if (position == 0) {
            TaskNode completedTaskNode = head;
            head = head.next;
            completedTaskNode.next = completedHead;
            completedHead = completedTaskNode;
            return;
        }

        TaskNode current = head;
        for (int i = 0; current != null && i < position - 1; i++) {
            current = current.next;
        }

        if (current == null || current.next == null)
            return;

        TaskNode completedTaskNode = current.next;
        current.next = completedTaskNode.next;

        completedTaskNode.next = completedHead;
        completedHead = completedTaskNode;
    }

    // Reverse the task list
    public void reverseTasks() {
        TaskNode prev = null;
        TaskNode current = head;
        TaskNode next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // Sort tasks by priority using bubble sort logic
    public void sortTasksByPriority() {
        if (head == null)
            return;
        boolean swapped;
        do {
            swapped = false;
            TaskNode current = head;
            while (current.next != null) {
                if (current.task.priority > current.next.task.priority) {
                    // Swap tasks
                    Task temp = current.task;
                    current.task = current.next.task;
                    current.next.task = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void displayPendingTasks() {
        System.out.println("Pending tasks:");
        if (head == null) {
            System.out.println("  (none)");
            return;
        }

        TaskNode current = head;
        int index = 0;
        while (current != null) {
            System.out.println("  [" + index + "] " + current.task.name + " (priority: " + current.task.priority + ")");
            current = current.next;
            index++;
        }
    }

    public void displayCompletedTasks() {
        System.out.println("Completed tasks:");
        if (completedHead == null) {
            System.out.println("  (none)");
            return;
        }

        TaskNode current = completedHead;
        int index = 0;
        while (current != null) {
            System.out.println("  [" + index + "] " + current.task.name + " (priority: " + current.task.priority + ")");
            current = current.next;
            index++;
        }
    }

    public void displaySortingOrder() {
        if (head == null) {
            System.out.println("Sorting order: no pending tasks.");
            return;
        }

        System.out.println("Sorting order: highest priority first (smaller number comes first)");
        TaskNode current = head;
        int rank = 1;
        StringBuilder priorityChain = new StringBuilder();

        while (current != null) {
            System.out.println("  " + rank + ". " + current.task.name + " (priority: " + current.task.priority + ")");
            priorityChain.append(current.task.priority);
            if (current.next != null) {
                priorityChain.append(" -> ");
            }
            current = current.next;
            rank++;
        }

        System.out.println("Priority order: " + priorityChain);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a number greater than 0.");
        }
    }

    private static String readNonEmpty(Scanner scanner, String prompt, String fallback) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? fallback : value;
    }

    private static String readValidatedEmail(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email cannot be empty.");
                continue;
            }

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Please enter a valid email address (example: user@example.com).");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskScheduler scheduler = new TaskScheduler();

        System.out.println("=== Task Scheduler ===");
        String userName = readNonEmpty(scanner, "Enter user name: ", "User");
        String userId = readNonEmpty(scanner, "Enter user ID: ", "N/A");
        int userAge = readPositiveInt(scanner, "Enter user age: ");
        String userEmail = readValidatedEmail(scanner, "Enter user email: ");
        String userPhone = readNonEmpty(scanner, "Enter user phone: ", "N/A");

        User currentUser = new User(userName, userId, userAge, userEmail, userPhone);
        System.out.println("Welcome, " + currentUser.name + "!");
        currentUser.displayProfile();

        int initialTaskCount = readInt(scanner, "How many tasks do you want to add now? ");
        for (int i = 0; i < initialTaskCount; i++) {
            System.out.print("Enter task name #" + (i + 1) + ": ");
            String taskName = scanner.nextLine().trim();
            if (taskName.isEmpty()) {
                taskName = "Untitled Task";
            }
            int priority = readInt(scanner, "Enter priority (lower number = higher priority): ");
            scheduler.addTask(taskName, priority);
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Choose an option:");
            System.out.println("1. Add task");
            System.out.println("2. Remove task by index");
            System.out.println("3. Complete task by index");
            System.out.println("4. Sort tasks by priority");
            System.out.println("5. Reverse task list");
            System.out.println("6. Display all tasks");
            System.out.println("7. Display user details");
            System.out.println("0. Exit");

            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter task name: ");
                    String taskName = scanner.nextLine().trim();
                    if (taskName.isEmpty()) {
                        taskName = "Untitled Task";
                    }
                    int priority = readInt(scanner, "Enter priority (lower number = higher priority): ");
                    scheduler.addTask(taskName, priority);
                    System.out.println("Task added.");
                    scheduler.displayPendingTasks();
                    break;
                case 2:
                    scheduler.displayPendingTasks();
                    int removeIndex = readInt(scanner, "Enter task index to remove: ");
                    scheduler.removeTask(removeIndex);
                    System.out.println("Remove operation completed.");
                    scheduler.displayPendingTasks();
                    break;
                case 3:
                    scheduler.displayPendingTasks();
                    int completeIndex = readInt(scanner, "Enter task index to complete: ");
                    scheduler.completeTask(completeIndex);
                    System.out.println("Complete operation completed.");
                    scheduler.displayPendingTasks();
                    scheduler.displayCompletedTasks();
                    break;
                case 4:
                    scheduler.sortTasksByPriority();
                    System.out.println("Tasks sorted by priority.");
                    scheduler.displayPendingTasks();
                    scheduler.displaySortingOrder();
                    break;
                case 5:
                    scheduler.reverseTasks();
                    System.out.println("Task list reversed.");
                    scheduler.displayPendingTasks();
                    break;
                case 6:
                    scheduler.displayPendingTasks();
                    scheduler.displayCompletedTasks();
                    break;
                case 7:
                    currentUser.displayProfile();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        System.out.println("Goodbye, " + currentUser.name + "!");
        scanner.close();
    }
}
