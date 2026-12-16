import java.io.Serializable;

public class Answer implements Serializable {

    private static final long serialVersionUID = 1L;

    private int questionId;
    private String selectedAnswer;

    public Answer(
            int questionId,
            String selectedAnswer) {

        this.questionId = questionId;
        this.selectedAnswer = selectedAnswer;
    }

    public int getQuestionId() {
        return questionId;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

	
}