// TaskManagerPage.java
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class TaskManagerPage implements Searchable {

    private ArrayList<Deadline> tasks = new ArrayList<>();
    private HashMap<String, ArrayList<Deadline>> tasksBySubject = new HashMap<>();
    private final String FILE_NAME = "tasks.txt";

    public TaskManagerPage() {
        loadFromFile();
    }

    public void addTask(Deadline d) {
        tasks.add(d);
        tasksBySubject.putIfAbsent(d.getSubject(), new ArrayList<>());
        tasksBySubject.get(d.getSubject()).add(d);
        saveToFile();
    }

    public ArrayList<Deadline> getTasks() {
        return tasks;
    }

    // Load tasks when program starts
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length != 4) continue;
                try {
                    Deadline d = new Deadline(
                        p[0],
                        p[1],
                        LocalDate.parse(p[2]),
                        LocalDate.parse(p[3])
                    );
                    tasks.add(d);
                    tasksBySubject.putIfAbsent(d.getSubject(), new ArrayList<>());
                    tasksBySubject.get(d.getSubject()).add(d);
                } catch (Exception e) {
                    // skip malformed lines
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    // Save tasks to file
    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Deadline d : tasks) {
                bw.write(d.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void modifyTask(Scanner sc) {

        if (tasks.isEmpty()) {
            System.out.println("\nNo tasks available to modify!");
            return;
        }

        System.out.println("\n===== MODIFY TASK =====");

        for (int i = 0; i < tasks.size(); i++) {
            Deadline d = tasks.get(i);
            System.out.println((i + 1) + ") " + d.getSubject() + " - " + d.getTaskDescription());
        }

        System.out.print("\nEnter task number to modify: ");

        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid number!");
            return;
        }

        if (choice < 1 || choice > tasks.size()) {
            System.out.println("Invalid task number!");
            return;
        }

        Deadline d = tasks.get(choice - 1);

        System.out.println("\n1) Change Subject");
        System.out.println("2) Change Description");
        System.out.println("3) Change Deadline");
        System.out.println("4) Delete Task");
        System.out.println("5) Convert Description to UPPERCASE (string op)");
        System.out.println("6) Cancel");

        System.out.print("Enter choice: ");
        int opt;

        try {
            opt = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid choice!");
            return;
        }

        try {
            switch (opt) {
                case 1:
                    System.out.print("New subject: ");
                    String newSubject = sc.nextLine();
                    if (!newSubject.isBlank()) {
                        // update grouping map
                        if (tasksBySubject.containsKey(d.getSubject())) {
                            tasksBySubject.get(d.getSubject()).remove(d);
                        }
                        d.setSubject(newSubject);
                        tasksBySubject.putIfAbsent(newSubject, new ArrayList<>());
                        tasksBySubject.get(newSubject).add(d);
                        System.out.println("Subject updated!");
                    } else {
                        System.out.println("Subject cannot be empty.");
                    }
                    break;

                case 2:
                    System.out.print("New description: ");
                    String newDesc = sc.nextLine();
                    d.setTaskDescription(newDesc);
                    System.out.println("Description updated!");
                    break;

                case 3:
                    System.out.print("New deadline (YYYY-MM-DD): ");
                    String dateStr = sc.nextLine();
                    try {
                        d.setDeadlineDate(LocalDate.parse(dateStr));
                        System.out.println("Deadline updated!");
                    } catch (Exception ex) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case 4:
                    // delete
                    tasks.remove(d);
                    if (tasksBySubject.containsKey(d.getSubject())) {
                        tasksBySubject.get(d.getSubject()).remove(d);
                    }
                    System.out.println("Task deleted.");
                    break;

                case 5:
                    // string operation demo: convert description to uppercase
                    String upper = d.getTaskDescription() == null ? "" : d.getTaskDescription().toUpperCase();
                    d.setTaskDescription(upper);
                    System.out.println("Description converted to UPPERCASE.");
                    break;

                case 6:
                    System.out.println("Modification cancelled.");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
            saveToFile();
        } catch (Exception e) {
            System.out.println("Error modifying task.");
        }
    }

    // -------------------- Module 2: Array + Binary Search demo --------------------
    // This method demonstrates creation of an array, sorting it, and using Arrays.binarySearch
    public void searchTaskBySubject(Scanner sc) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to search.");
            return;
        }

        // Build array of subjects
        String[] subjects = new String[tasks.size()];
        for (int i = 0; i < tasks.size(); i++) {
            subjects[i] = tasks.get(i).getSubject();
        }

        // Sort array (required for binary search)
        Arrays.sort(subjects, String.CASE_INSENSITIVE_ORDER);

        System.out.print("Enter subject to search: ");
        String key = sc.nextLine();

        int index = Arrays.binarySearch(subjects, key, String.CASE_INSENSITIVE_ORDER);
        if (index >= 0) {
            System.out.println("Task with subject '" + key + "' FOUND (at sorted index " + index + ").");
            // Optionally list all tasks matching that subject (case-insensitive)
            System.out.println("Matching tasks:");
            for (Deadline d : tasks) {
                if (d.getSubject().equalsIgnoreCase(key)) {
                    System.out.println(" - " + d.getSubject() + " : " + d.getTaskDescription() + " (by " + d.getDeadlineDate() + ")");
                }
            }
        } else {
            System.out.println("Task NOT FOUND!");
        }
    }

    // Interface implementation
    @Override
    public void search(Scanner sc) {
        searchTaskBySubject(sc);
    }

    // -------------------- Module 3: Recursion demo --------------------
    // counts tasks recursively
    public int countTasksRecursively() {
        return countTasksRecursivelyHelper(0);
    }

    private int countTasksRecursivelyHelper(int index) {
        if (index >= tasks.size()) return 0;
        return 1 + countTasksRecursivelyHelper(index + 1);
    }
}
