import javax.swing.SwingUtilities;

public class ClientMain {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                QuizService service = ClientConnection.connect();
                new LoginFrame(service);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}