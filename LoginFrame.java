import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private QuizService service;

    private JTextField usernameField;
    private JPasswordField passwordField;


    // ================= COLORS =================

    private static final Color PRIMARY =
            new Color(108, 99, 255);

    private static final Color DARK =
            new Color(25, 28, 45);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color TEXT =
            new Color(25, 28, 45);

    private static final Color LOGIN_BLUE =
            new Color(50, 92, 165);

    private static final Color SECONDARY =
            new Color(110, 115, 125);


    // ================= CONSTRUCTOR =================

    public LoginFrame(QuizService service) {

        this.service = service;

        setTitle("Online Quiz System - Login");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);

        createUI();

        setVisible(true);
    }


    // ================= CREATE UI =================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        mainPanel.setBackground(
                BACKGROUND
        );


        // =========================================
        // LEFT PANEL
        // =========================================

        JPanel leftPanel =
                new JPanel();

        leftPanel.setPreferredSize(
                new Dimension(
                        400,
                        600
                )
        );

        leftPanel.setBackground(DARK);

        leftPanel.setLayout(
                new BoxLayout(
                        leftPanel,
                        BoxLayout.Y_AXIS
                )
        );


        // LOGO

        JLabel logo =
                new JLabel("OQS");

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        70
                )
        );

        logo.setForeground(PRIMARY);

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // TITLE

        JLabel systemTitle =
                new JLabel(
                        "ONLINE QUIZ SYSTEM"
                );

        systemTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        systemTitle.setForeground(
                Color.WHITE
        );

        systemTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // DESCRIPTION

        JLabel description =
                new JLabel(
                        "<html><center>"
                                + "Test your knowledge with"
                                + "<br>"
                                + "Online Quiz System"
                                + "</center></html>"
                );

        description.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        description.setForeground(
                new Color(
                        190,
                        193,
                        205
                )
        );

        description.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        leftPanel.add(
                Box.createVerticalGlue()
        );

        leftPanel.add(logo);

        leftPanel.add(
                Box.createVerticalStrut(10)
        );

        leftPanel.add(systemTitle);

        leftPanel.add(
                Box.createVerticalStrut(20)
        );

        leftPanel.add(description);

        leftPanel.add(
                Box.createVerticalGlue()
        );


        // =========================================
        // RIGHT PANEL
        // =========================================

        JPanel rightPanel =
                new JPanel();

        rightPanel.setBackground(
                Color.WHITE
        );

        rightPanel.setLayout(
                new BoxLayout(
                        rightPanel,
                        BoxLayout.Y_AXIS
                )
        );

        rightPanel.setBorder(
                new EmptyBorder(
                        45,
                        55,
                        35,
                        55
                )
        );


        // =========================================
        // LOGIN TITLE
        // =========================================

        JLabel loginTitle =
                new JLabel(
                        "Welcome Back!"
                );

        loginTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        29
                )
        );

        loginTitle.setForeground(TEXT);

        loginTitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        JLabel loginSubtitle =
                new JLabel(
                        "Login to continue"
                );

        loginSubtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        loginSubtitle.setForeground(
                SECONDARY
        );

        loginSubtitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        rightPanel.add(loginTitle);

        rightPanel.add(
                Box.createVerticalStrut(5)
        );

        rightPanel.add(loginSubtitle);

        rightPanel.add(
                Box.createVerticalStrut(28)
        );


        // =========================================
        // USERNAME
        // =========================================

        JLabel usernameLabel =
                new JLabel(
                        "Username"
                );

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        usernameLabel.setForeground(TEXT);

        usernameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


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
                        300,
                        40
                )
        );

        usernameField.setMaximumSize(
                new Dimension(
                        300,
                        40
                )
        );

        usernameField.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        usernameField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        215,
                                        218,
                                        228
                                )
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                12,
                                5,
                                12
                        )
                )
        );


        rightPanel.add(usernameLabel);

        rightPanel.add(
                Box.createVerticalStrut(8)
        );

        rightPanel.add(usernameField);

        rightPanel.add(
                Box.createVerticalStrut(18)
        );


        // =========================================
        // PASSWORD
        // =========================================

        JLabel passwordLabel =
                new JLabel(
                        "Password"
                );

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        passwordLabel.setForeground(TEXT);

        passwordLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        passwordField.setEchoChar('•');

        passwordField.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        12,
                        5,
                        5
                )
        );


        EyeButton eyeButton =
                new EyeButton(
                        passwordField
                );


        JPanel passwordPanel =
                new JPanel(
                        new BorderLayout()
                );

        passwordPanel.setBackground(
                Color.WHITE
        );

        passwordPanel.setPreferredSize(
                new Dimension(
                        300,
                        40
                )
        );

        passwordPanel.setMaximumSize(
                new Dimension(
                        300,
                        40
                )
        );

        passwordPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        passwordPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                215,
                                218,
                                228
                        )
                )
        );


        passwordPanel.add(
                passwordField,
                BorderLayout.CENTER
        );

        passwordPanel.add(
                eyeButton,
                BorderLayout.EAST
        );


        rightPanel.add(passwordLabel);

        rightPanel.add(
                Box.createVerticalStrut(8)
        );

        rightPanel.add(passwordPanel);

        rightPanel.add(
                Box.createVerticalStrut(25)
        );


        // =========================================
        // LOGIN BUTTON
        // =========================================

        JButton loginButton =
                new JButton(
                        "LOGIN"
                );

        loginButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setForeground(
                Color.WHITE
        );

        loginButton.setBackground(
                LOGIN_BLUE
        );

        loginButton.setFocusPainted(false);

        loginButton.setBorderPainted(false);

        loginButton.setPreferredSize(
                new Dimension(
                        300,
                        42
                )
        );

        loginButton.setMaximumSize(
                new Dimension(
                        300,
                        42
                )
        );

        loginButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        rightPanel.add(loginButton);

        rightPanel.add(
                Box.createVerticalStrut(12)
        );


        // =========================================
        // CREATE ACCOUNT BUTTON
        // =========================================

        JButton createAccountButton =
                new JButton(
                        "CREATE ACCOUNT"
                );

        createAccountButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        createAccountButton.setForeground(
                PRIMARY
        );

        createAccountButton.setBackground(
                Color.WHITE
        );

        createAccountButton.setFocusPainted(false);

        createAccountButton.setBorder(
                BorderFactory.createLineBorder(
                        PRIMARY,
                        1
                )
        );

        createAccountButton.setPreferredSize(
                new Dimension(
                        300,
                        42
                )
        );

        createAccountButton.setMaximumSize(
                new Dimension(
                        300,
                        42
                )
        );

        createAccountButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        rightPanel.add(
                createAccountButton
        );

        rightPanel.add(
                Box.createVerticalStrut(12)
        );


        // =========================================
        // ADMIN LOGIN BUTTON
        // =========================================

        JButton adminButton =
                new JButton(
                        "ADMIN LOGIN"
                );

        adminButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        adminButton.setForeground(
                Color.WHITE
        );

        adminButton.setBackground(DARK);

        adminButton.setFocusPainted(false);

        adminButton.setBorderPainted(false);

        adminButton.setPreferredSize(
                new Dimension(
                        300,
                        42
                )
        );

        adminButton.setMaximumSize(
                new Dimension(
                        300,
                        42
                )
        );

        adminButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        rightPanel.add(adminButton);


        // =========================================
        // BUTTON ACTIONS
        // =========================================

        loginButton.addActionListener(
                e -> login()
        );


        createAccountButton.addActionListener(
                e -> {

                    new RegisterFrame(
                            service
                    );

                    dispose();
                }
        );


        adminButton.addActionListener(
                e -> {

                    new AdminLoginFrame(
                            service
                    );

                    dispose();
                }
        );


        // ENTER KEY LOGIN

        passwordField.addActionListener(
                e -> login()
        );


        // =========================================
        // ADD PANELS
        // =========================================

        mainPanel.add(
                leftPanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                rightPanel,
                BorderLayout.CENTER
        );


        add(mainPanel);
    }


    // =========================================
    // LOGIN METHOD
    // =========================================

    private void login() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );


        // EMPTY CHECK

        if (
                username.isEmpty()
                        ||
                        password.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        try {

            // =========================================
            // DATABASE LOGIN
            // =========================================

            boolean success =
                    service.login(
                            username,
                            password
                    );


            if (success) {

                // =========================================
                // GET LOGGED-IN USER ID
                // =========================================

                int userId =
                        service.getUserId(
                                username
                        );


                if (userId == -1) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User account not found.",
                            "Login Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }


                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!\nWelcome "
                                + username,
                        "Login",
                        JOptionPane.INFORMATION_MESSAGE
                );


                // =========================================
                // OPEN USER DASHBOARD
                // =========================================

                new DashboardFrame(
                        service,
                        userId,
                        username
                );


                dispose();


            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }


        } catch (Exception e) {

            e.printStackTrace();


            JOptionPane.showMessageDialog(
                    this,
                    "Cannot connect to server.\n\n"
                            + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}