import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Quiz implements Serializable {

    private int quizId;

    private String subject;

    private String title;

    private LocalDate startDate;
    private LocalTime startTime;

    private LocalDate endDate;
    private LocalTime endTime;

    private int duration;

    public Quiz(int quizId,
                String subject,
                String title,
                LocalDate startDate,
                LocalTime startTime,
                LocalDate endDate,
                LocalTime endTime,
                int duration) {

        this.quizId = quizId;
        this.subject = subject;
        this.title = title;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endDate = endDate;
        this.endTime = endTime;
        this.duration = duration;
    }

    public int getQuizId() {
        return quizId;
    }

    public String getSubject() {
        return subject;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getDuration() {
        return duration;
    }
}