import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface QuizService extends Remote {

    // ================= USER =================

    // LOGIN
    boolean login(
            String username,
            String password)
            throws RemoteException;

    // REGISTER
    boolean register(
            String username,
            String password)
            throws RemoteException;

    // GET ALL QUIZZES
    List<Quiz> getQuizzes()
            throws RemoteException;

    // GET QUESTIONS
    List<Question> getQuestions(
            int quizId)
            throws RemoteException;

    // SUBMIT QUIZ
    Result submitQuiz(
            int userId,
            int quizId,
            List<Answer> answers)
            throws RemoteException;

    // GET RESULTS
    List<Result> getResults(
            int userId)
            throws RemoteException;

    // DASHBOARD STATISTICS
    int getTotalQuizzes()
            throws RemoteException;

    int getCompletedQuizzes(
            int userId)
            throws RemoteException;

    double getBestScore(
            int userId)
            throws RemoteException;

    int getUserId(
            String username)
            throws RemoteException;


    // ================= ADMIN =================

    // ADMIN LOGIN
    boolean adminLogin(
            String username,
            String password)
            throws RemoteException;


    // ================= QUIZ MANAGEMENT =================

    // ADD QUIZ
    boolean addQuiz(
            Quiz quiz)
            throws RemoteException;

    // UPDATE QUIZ
    boolean updateQuiz(
            Quiz quiz)
            throws RemoteException;

    // DELETE QUIZ
    boolean deleteQuiz(
            int quizId)
            throws RemoteException;


    // ================= QUESTION MANAGEMENT =================

    // ADD QUESTION
    boolean addQuestion(
            Question question)
            throws RemoteException;

    // UPDATE QUESTION
    boolean updateQuestion(
            Question question)
            throws RemoteException;

    // DELETE QUESTION
    boolean deleteQuestion(
            int questionId)
            throws RemoteException;


    // ================= ADMIN RESULTS =================

    // GET ALL RESULTS
    List<Result> getAllResults()
            throws RemoteException;

	List<Question> getQuestionsByQuiz(int quizId) throws RemoteException;

	boolean importQuestions(List<Question> questions) throws RemoteException;
}