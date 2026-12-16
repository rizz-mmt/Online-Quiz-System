import javax.swing.*;
import java.awt.*;

public class AdminLoginFrame extends JFrame {

    private QuizService service;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private static final Color PRIMARY =
            new Color(28, 36, 56);

    private static final Color TEXT =
            new Color(35, 38, 55);


    // ================= CONSTRUCTOR =================

    public AdminLoginFrame(QuizService service) {

        this.service = service;

        setTitle("Admin Login");

        setSize(
                900,
                600
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);

        createUI();

        // IMPORTANT
        setVisible(true);
    }


    // ================= CREATE UI =================

    private void createUI() {

        setLayout(
                new BorderLayout()
        );


        // ================= LEFT PANEL =================

        JPanel leftPanel =
                new JPanel();

        leftPanel.setBackground(
                PRIMARY
        );

        leftPanel.setPreferredSize(
                new Dimension(
                        400,
                        600
                )
        );

        leftPanel.setLayout(
                new GridBagLayout()
        );


        JLabel logo =
                new JLabel("OQ");

        logo.setForeground(
                Color.WHITE
        );

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        60
                )
        );


        leftPanel.add(
                logo
        );


        add(
                leftPanel,
                BorderLayout.WEST
        );


        // ================= RIGHT PANEL =================

        JPanel rightPanel =
                new JPanel();

        rightPanel.setBackground(
                Color.WHITE
        );

        rightPanel.setLayout(
                new GridBagLayout()
        );


        JPanel form =
                new JPanel();

        form.setBackground(
                Color.WHITE
        );

        form.setLayout(
                new BoxLayout(
                        form,
                        BoxLayout.Y_AXIS
                )
        );


        // ================= TITLE =================

        JLabel title =
                new JLabel(
                        "Admin Login"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        title.setForeground(
                TEXT
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        JLabel subtitle =
                new JLabel(
                        "Login to manage quizzes"
                );

        subtitle.setForeground(
                Color.GRAY
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        form.add(
                title
        );

        form.add(
                Box.createVerticalStrut(
                        8
                )
        );

        form.add(
                subtitle
        );

        form.add(
                Box.createVerticalStrut(
                        30
                )
        );


        // ================= USERNAME =================

        usernameField =
                new JTextField();

        usernameField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        usernameField.setPreferredSize(
                new Dimension(
                        320,
                        45
                )
        );

        usernameField.setMinimumSize(
                new Dimension(
                        320,
                        45
                ));

        usernameField.setMaximumSize(
                new Dimension(
                        320,
                        45
                )
        );

        usernameField.setBorder(
                BorderFactory.createTitledBorder(
                        "Username"
                )
        );

        usernameField.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        form.add(
                usernameField
        );

        form.add(
                Box.createVerticalStrut(
                        15
                )
        );


        // ================= PASSWORD PANEL =================

        JPanel passwordPanel =
                new JPanel(
                        new BorderLayout()
                );

        passwordPanel.setBackground(
                Color.WHITE
        );

        passwordPanel.setPreferredSize(
                new Dimension(
                        320,
                        45
                )
        );

        passwordPanel.setMinimumSize(
                new Dimension(
                        320,
                        45
                )
        );

        passwordPanel.setMaximumSize(
                new Dimension(
                        320,
                        45
                )
        );


        // ================= PASSWORD =================

        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        passwordField.setEchoChar(
                '•'
        );

        passwordField.setBorder(
                BorderFactory.createTitledBorder(
                        "Password"
                )
        );


        passwordPanel.add(
                passwordField,
                BorderLayout.CENTER
        );


        // ================= EYE BUTTON =================

        EyeButton eyeButton =
                new EyeButton(
                        passwordField
                );

        passwordPanel.add(
                eyeButton,
                BorderLayout.EAST
        );


        form.add(
                passwordPanel
        );

        form.add(
                Box.createVerticalStrut(
                        25
                )
        );


        // ================= ADMIN LOGIN BUTTON =================

        JButton loginButton =
                createButton(
                        "ADMIN LOGIN"
                );

        form.add(
                loginButton
        );

        form.add(
                Box.createVerticalStrut(
                        12
                )
        );


        // ================= BACK BUTTON =================

        JButton backButton =
                createButton(
                        "BACK TO USER LOGIN"
                );

        form.add(
                backButton
        );


        // ================= LOGIN ACTION =================

        loginButton.addActionListener(
                e -> adminLogin()
        );


        // ================= BACK ACTION =================

        backButton.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame(
                            service
                    );
                }
        );


        // ================= ADD FORM =================

        rightPanel.add(
                form
        );


        add(
                rightPanel,
                BorderLayout.CENTER
        );
    }


    // ================= CREATE BUTTON =================

    private JButton createButton(
            String text) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        button.setMaximumSize(new Dimension(
                320,
                45
        )
);

button.setPreferredSize(
        new Dimension(
                320,
                45
        )
);

button.setAlignmentX(
        Component.CENTER_ALIGNMENT
);

button.setBackground(
        PRIMARY
);

button.setForeground(
        Color.WHITE
);

button.setFocusPainted(
        false
);

button.setBorderPainted(
        false
);

return button;
}


// ================= ADMIN LOGIN =================

private void adminLogin() {

String username =
        usernameField
                .getText()
                .trim();


String password =
        new String(
                passwordField
                        .getPassword()
        );


// ================= EMPTY CHECK =================

if (
        username.isEmpty()
        ||
        password.isEmpty()
) {

    JOptionPane.showMessageDialog(
            this,
            "Please enter username and password.",
            "Admin Login",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}


// ================= SERVER LOGIN =================

try {

    boolean success =
            service.adminLogin(
                    username,
                    password
            );


    if (success) {

        JOptionPane.showMessageDialog(
                this,
                "Admin Login Successful!",
                "Admin Login",
                JOptionPane.INFORMATION_MESSAGE
        );


        dispose();


        new AdminFrame(
                service
        ).setVisible(true);


    } else {

        JOptionPane.showMessageDialog(
                this,
                "Invalid admin username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }


} catch (Exception e) {

    e.printStackTrace();

    JOptionPane.showMessageDialog(
            this,
            "Cannot connect to server.\n"
            + e.getMessage(),
            "Connection Error",
            JOptionPane.ERROR_MESSAGE
    );
}
}
}