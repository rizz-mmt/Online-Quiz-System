import java.io.Serializable;

public class Result implements Serializable {

    private int total;
    private int correct;
    private int wrong;
    private double score;

    public Result(int total,
                  int correct,
                  int wrong,
                  double score) {

        this.total = total;
        this.correct = correct;
        this.wrong = wrong;
        this.score = score;
    }

    public int getTotal() {
        return total;
    }

    public int getCorrect() {
        return correct;
    }

    public int getWrong() {
        return wrong;
    }

    public double getScore() {
        return score;
    }
}