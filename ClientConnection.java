import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientConnection {

    public static QuizService connect() throws Exception {

        Registry registry =
                LocateRegistry.getRegistry("localhost", 9400);

        return (QuizService) registry.lookup("QuizService");
    }
}