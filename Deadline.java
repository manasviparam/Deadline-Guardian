// Deadline.java
import java.time.LocalDate;

public class Deadline {

    private String subject;
    private String taskDescription;
    private LocalDate currentDate;
    private LocalDate deadlineDate;

    public Deadline(String subject, String taskDescription, LocalDate currentDate, LocalDate deadlineDate) {
        this.subject = subject;
        this.taskDescription = taskDescription;
        this.currentDate = currentDate;
        this.deadlineDate = deadlineDate;
    }

    public String getSubject() {
        return subject;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public LocalDate getDeadlineDate() {
        return deadlineDate;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public void setDeadlineDate(LocalDate deadlineDate) {
        this.deadlineDate = deadlineDate;
    }

    @Override
    public String toString() {
        return subject + "|" + taskDescription + "|" + currentDate + "|" + deadlineDate;
    }
}
