// CalendarPage.java
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;

public class CalendarPage {

    private TaskManagerPage taskManager;

    public CalendarPage(TaskManagerPage taskManager) {
        this.taskManager = taskManager;
    }

    public void showCalendar() {

        System.out.println("\n===== DEADLINE CALENDAR =====");

        ArrayList<Deadline> tasks = taskManager.getTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks available!");
            return;
        }

        tasks.sort(Comparator.comparing(Deadline::getDeadlineDate));

        LocalDate today = LocalDate.now();

        for (Deadline d : tasks) {

            long daysLeft = ChronoUnit.DAYS.between(today, d.getDeadlineDate());

            System.out.println("\n--------------------------------");
            System.out.println("Subject       : " + d.getSubject());
            System.out.println("Task          : " + d.getTaskDescription());
            System.out.println("Deadline Date : " + d.getDeadlineDate());
            System.out.println("Days Left     : " + daysLeft);

            // Module 3: bitwise even/odd check demonstration
            if ((daysLeft & 1L) == 0L) {
                System.out.println("Days Left is EVEN (bitwise check).");
            } else {
                System.out.println("Days Left is ODD (bitwise check).");
            }

            if (daysLeft > 10)
                System.out.println("Status        : SAFE");
            else if (daysLeft >= 5)
                System.out.println("Status        : MODERATE");
            else if (daysLeft >= 2)
                System.out.println("Status        : URGENT");
            else if (daysLeft == 1)
                System.out.println("Status        : CRITICAL (Tomorrow!)");
            else if (daysLeft == 0)
                System.out.println("Status        : CRITICAL (Today!)");
            else
                System.out.println("Status        : MISSED");
        }
    }
}
