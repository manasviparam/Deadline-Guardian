// MainMenu.java
import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskManagerPage taskManager = new TaskManagerPage();
        InputPage inputPage = new InputPage();
        CalendarPage calendarPage = new CalendarPage(taskManager);

        while (true) {

            System.out.println("\n===== DEADLINE GUARDIAN MENU =====");
            System.out.println("1) Add Reminders");
            System.out.println("2) Modify Tasks");
            System.out.println("3) Check Deadlines");
            System.out.println("4) Search Task by Subject");
            System.out.println("5) Count Tasks");
            System.out.println("6) Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    inputPage.addReminder(taskManager, sc);
                    break;
                case 2:
                    taskManager.modifyTask(sc);
                    break;
                case 3:
                    calendarPage.showCalendar();
                    break;
                case 4:
                    // use Searchable interface implementation
                    taskManager.search(sc);
                    break;
                case 5:
                    int count = taskManager.countTasksRecursively();
                    System.out.println("Total tasks (counted recursively): " + count);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
