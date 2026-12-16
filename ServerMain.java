import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerMain {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.createRegistry(9400);

            QuizService service =
                    new QuizServiceImpl();

            registry.rebind("QuizService", service);

            System.out.println("Server started...");
            System.out.println("QuizService is ready...");

        } catch (Exception e) {
            System.out.println("Server failed");
            e.printStackTrace();
        }
    }
}