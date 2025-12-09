// InputPage.java
import java.time.LocalDate;
import java.util.Scanner;

public class InputPage /* can remain a normal class (we add inheritance minimal) */ {

    public void addReminder(TaskManagerPage taskManager, Scanner sc) {

        System.out.println("\n===== ADD REMINDER =====");

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        if (subject.isBlank()) {
            System.out.println("Subject cannot be empty!");
            return;
        }

        System.out.print("Enter Task Description: ");
        String taskDescription = sc.nextLine();

        System.out.print("Enter Deadline Date (YYYY-MM-DD): ");

        LocalDate deadlineDate;

        try {
            deadlineDate = LocalDate.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid date format!");
            return;
        }

        LocalDate currentDate = LocalDate.now();

        Deadline d = new Deadline(subject, taskDescription, currentDate, deadlineDate);

        taskManager.addTask(d);

        System.out.println("\nTask Added Successfully!");
    }
}
