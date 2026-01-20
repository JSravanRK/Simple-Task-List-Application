import java.io.*;
import java.util.*;

public class TaskListApp {

    private static final String FILE_NAME = "tasks.txt";
    private static final Scanner sc = new Scanner(System.in);

    // We store tasks in ArrayList
    private static final List<Task> tasks = new ArrayList<>();

    // Task model
    static class Task {
        String title;
        boolean done;

        Task(String title, boolean done) {
            this.title = title;
            this.done = done;
        }

        @Override
        public String toString() {
            return (done ? "[✔] " : "[ ] ") + title;
        }
    }

    public static void main(String[] args) {
        loadTasks();  // load from file at start

        while (true) {
            System.out.println("\n==== TASK LIST APP ====");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. List Tasks");
            System.out.println("4. Mark Task Completed");
            System.out.println("5. Mark Task Incomplete");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": addTask(); break;
                case "2": removeTask(); break;
                case "3": listTasks(); break;
                case "4": markDone(true); break;
                case "5": markDone(false); break;
                case "6":
                    saveTasks();
                    System.out.println("Exiting... Tasks saved ✅");
                    return;
                default:
                    System.out.println("Invalid choice ❌ Try again.");
            }
        }
    }

    private static void addTask() {
        System.out.print("Enter task title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty ❌");
            return;
        }

        tasks.add(new Task(title, false));
        saveTasks();
        System.out.println("Task added ✅");
    }

    private static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to remove ❌");
            return;
        }

        listTasks();
        System.out.print("Enter task number to remove: ");

        try {
            int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (idx < 0 || idx >= tasks.size()) {
                System.out.println("Invalid task number ❌");
                return;
            }
            tasks.remove(idx);
            saveTasks();
            System.out.println("Task removed ✅");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number ❌");
        }
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet ✅ Add some tasks!");
            return;
        }

        System.out.println("\n--- Your Tasks ---");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void markDone(boolean doneValue) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available ❌");
            return;
        }

        listTasks();
        System.out.print("Enter task number: ");

        try {
            int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (idx < 0 || idx >= tasks.size()) {
                System.out.println("Invalid task number ❌");
                return;
            }
            tasks.get(idx).done = doneValue;
            saveTasks();
            System.out.println("Task updated ✅");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number ❌");
        }
    }

    // Save tasks to file
    private static void saveTasks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                // Format: done|title
                bw.write(t.done + "|" + t.title);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks from file
    private static void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", 2);
                if (parts.length == 2) {
                    boolean done = Boolean.parseBoolean(parts[0]);
                    String title = parts[1];
                    tasks.add(new Task(title, done));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}
