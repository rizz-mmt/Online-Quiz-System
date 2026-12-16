import java.rmi.Naming;

public class ServerConnection {

    public static QuizService connect() {

        try {
            return (QuizService) Naming.lookup("rmi://localhost:1201/QuizService");

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}