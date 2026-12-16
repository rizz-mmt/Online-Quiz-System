import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private QuizService service;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    // ================= COLORS =================

    private static final Color PRIMARY =
            new Color(108, 99, 255);

    private static final Color DARK =
            new Color(25, 28, 45);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color TEXT =
            new Color(25, 28, 45);

    private static final Color SECONDARY =
            new Color(110, 115, 125);

    private static final Color LOGIN_BLUE =
            new Color(50, 92, 165);


    // ================= CONSTRUCTOR =================

    public RegisterFrame(QuizService service) {

        this.service = service;

        setTitle(
                "Online Quiz System - Create Account"
        );

        setSize(
                850,
                550
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(false);

        createUI();

        setVisible(true);
    }


    // ================= CREATE UI =================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(
                        new GridLayout(1, 2)
                );


        // =================================================
        // LEFT PANEL
        // =================================================

        JPanel leftPanel =
                new JPanel();

        leftPanel.setBackground(
                DARK
        );

        leftPanel.setLayout(
                new BoxLayout(
                        leftPanel,
                        BoxLayout.Y_AXIS
                )
        );

        leftPanel.setBorder(
                new EmptyBorder(
                        60,
                        45,
                        60,
                        45
                )
        );


        // ================= LOGO =================

        JLabel logo =
                new JLabel(
                        "OQS"
                );

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        60
                )
        );

        logo.setForeground(
                PRIMARY
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // ================= SYSTEM NAME =================

        JLabel name =
                new JLabel(
                        "ONLINE QUIZ SYSTEM"
                );

        name.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        name.setForeground(
                Color.WHITE
        );

        name.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        // ================= DESCRIPTION =================

        JLabel text =
                new JLabel(
                        "<html><center>"
                        + "Create your account<br>"
                        + "and start your quiz journey"
                        + "</center></html>"
                );

        text.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        text.setForeground(
                new Color(
                        190,
                        193,
                        205
                )
        );

        text.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        leftPanel.add(
                Box.createVerticalGlue()
        );

        leftPanel.add(
                logo
        );

        leftPanel.add(
                Box.createVerticalStrut(20
                        )
                );

                leftPanel.add(
                        name
                );

                leftPanel.add(
                        Box.createVerticalStrut(
                                25
                        )
                );

                leftPanel.add(
                        text
                );

                leftPanel.add(
                        Box.createVerticalGlue()
                );


                // =================================================
                // RIGHT PANEL
                // =================================================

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
                                40,
                                55
                        )
                );


                // =================================================
                // TITLE
                // =================================================

                JLabel title =
                        new JLabel(
                                "Create Account"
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
                        Component.LEFT_ALIGNMENT
                );


                JLabel subtitle =
                        new JLabel(
                                "Create your account to start your quiz"
                        );

                subtitle.setFont(
                        new Font(
                                "Arial",
                                Font.PLAIN,
                                14
                        )
                );

                subtitle.setForeground(
                        SECONDARY
                );

                subtitle.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );


                rightPanel.add(
                        title
                );

                rightPanel.add(
                        Box.createVerticalStrut(
                                8
                        )
                );

                rightPanel.add(
                        subtitle
                );

                rightPanel.add(
                        Box.createVerticalStrut(
                                22
                        )
                );


                // =================================================
                // USERNAME
                // =================================================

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

                usernameLabel.setForeground(
                        TEXT
                );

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

                usernameField.setMinimumSize(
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
                                                215,218,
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


                        rightPanel.add(
                                usernameLabel
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        7
                                )
                        );

                        rightPanel.add(
                                usernameField
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        13
                                )
                        );


                        // =================================================
                        // PASSWORD
                        // =================================================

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

                        passwordLabel.setForeground(
                                TEXT
                        );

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

                        passwordField.setEchoChar(
                                '•'
                        );

                        passwordField.setBorder(
                                BorderFactory.createEmptyBorder(
                                        5,
                                        10,
                                        5,
                                        5
                                )
                        );


                        EyeButton passwordEye =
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

                        passwordPanel.setBorder(
                                BorderFactory.createLineBorder(
                                        new Color(
                                                215,
                                                218,
                                                228
                                        )
                                )
                        );

                        passwordPanel.setPreferredSize(
                                new Dimension(
                                        300,
                                        40
                                )
                        );

                        passwordPanel.setMinimumSize(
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


                        passwordPanel.add(
                                passwordField,
                                BorderLayout.CENTER
                        );

                        passwordPanel.add(
                                passwordEye,
                                BorderLayout.EAST
                        );


                        rightPanel.add(
                                passwordLabel
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        7
                                )
                        );

                        rightPanel.add(
                                passwordPanel
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        13
                                )
                        );


                        // =================================================
                        // CONFIRM PASSWORD
                        // =================================================

                        JLabel confirmLabel =
                                new JLabel(
                                        "Confirm Password"
                                );

                        confirmLabel.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        14)
                                );

                        confirmLabel.setForeground(
                                TEXT
                        );

                        confirmLabel.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );


                        confirmPasswordField =
                                new JPasswordField();

                        confirmPasswordField.setFont(
                                new Font(
                                        "Arial",
                                        Font.PLAIN,
                                        15
                                )
                        );

                        confirmPasswordField.setEchoChar(
                                '•'
                        );

                        confirmPasswordField.setBorder(
                                BorderFactory.createEmptyBorder(
                                        5,
                                        10,
                                        5,
                                        5
                                )
                        );


                        EyeButton confirmEye =
                                new EyeButton(
                                        confirmPasswordField
                                );


                        JPanel confirmPanel =
                                new JPanel(
                                        new BorderLayout()
                                );

                        confirmPanel.setBackground(
                                Color.WHITE
                        );

                        confirmPanel.setBorder(
                                BorderFactory.createLineBorder(
                                        new Color(
                                                215,
                                                218,
                                                228
                                        )
                                )
                        );

                        confirmPanel.setPreferredSize(
                                new Dimension(
                                        300,
                                        40
                                )
                        );

                        confirmPanel.setMinimumSize(
                                new Dimension(
                                        300,
                                        40
                                )
                        );

                        confirmPanel.setMaximumSize(
                                new Dimension(
                                        300,
                                        40
                                )
                        );

                        confirmPanel.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );


                        confirmPanel.add(
                                confirmPasswordField,
                                BorderLayout.CENTER
                        );

                        confirmPanel.add(
                                confirmEye,
                                BorderLayout.EAST
                        );


                        rightPanel.add(
                                confirmLabel
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        7
                                )
                        );

                        rightPanel.add(
                                confirmPanel
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        18
                                )
                        );


                        // =================================================
                        // CREATE ACCOUNT BUTTON
                        // =================================================

                        JButton createButton =
                                new JButton(
                                        "CREATE ACCOUNT"
                                );

                        createButton.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        14
                                )
                        );

                        createButton.setForeground(
                                Color.WHITE
                        );

                        createButton.setBackground(
                                LOGIN_BLUE
                        );

                        createButton.setFocusPainted(
                                false
                        );

                        createButton.setBorderPainted(
                                false
                        );

                        createButton.setPreferredSize(
                                new Dimension(
                                        300,
                                        44
                                )
                        );

                        createButton.setMinimumSize(
                                new Dimension(
                                        300,
                                        44
                                )
                        );

                        createButton.setMaximumSize(
                                new Dimension(
                                        300,
                                        44
                                )
                        );

                        createButton.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );


                        rightPanel.add(
                                createButton
                        );

                        rightPanel.add(
                                Box.createVerticalStrut(
                                        10
                                )
                        );


                        // =================================================
                        // BACK TO LOGIN// =================================================

                        JButton backButton =
                                new JButton(
                                        "BACK TO LOGIN"
                                );

                        backButton.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        12
                                )
                        );

                        backButton.setForeground(
                                PRIMARY
                        );

                        backButton.setBackground(
                                Color.WHITE
                        );

                        backButton.setFocusPainted(
                                false
                        );

                        backButton.setBorder(
                                BorderFactory.createLineBorder(
                                        PRIMARY,
                                        1
                                )
                        );

                        backButton.setBorderPainted(
                                true
                        );

                        backButton.setPreferredSize(
                                new Dimension(
                                        300,
                                        38
                                )
                        );

                        backButton.setMinimumSize(
                                new Dimension(
                                        300,
                                        38
                                )
                        );

                        backButton.setMaximumSize(
                                new Dimension(
                                        300,
                                        38
                                )
                        );

                        backButton.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );


                        rightPanel.add(
                                backButton
                        );


                        // =================================================
                        // BUTTON ACTIONS
                        // =================================================

                        createButton.addActionListener(
                                e -> register()
                        );


                        backButton.addActionListener(
                                e -> {

                                    new LoginFrame(
                                            service
                                    );

                                    dispose();
                                }
                        );


                        // =================================================
                        // MAIN PANEL
                        // =================================================

                        mainPanel.add(
                                leftPanel
                        );

                        mainPanel.add(
                                rightPanel
                        );

                        add(
                                mainPanel
                        );
                    }


                    // =================================================
                    // REGISTER METHOD
                    // =================================================

                    private void register() {

                        String username =
                                usernameField.getText()
                                        .trim();

                        String password =
                                new String(
                                        passwordField.getPassword()
                                );

                        String confirmPassword =
                                new String(
                                        confirmPasswordField.getPassword()
                                );


                        // =================================================
                        // EMPTY FIELD CHECK
                        // =================================================

                        if (
                                username.isEmpty()
                                ||
                                password.isEmpty()
                                ||
                                confirmPassword.isEmpty()
                        ) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Please fill all fields.",
                                    "Create Account",
                                    JOptionPane.WARNING_MESSAGE
                            );

                            return;
                        }


                        // =================================================
                        // PASSWORD MATCH CHECK
                        // =================================================

                        if (
                                !password.equals(
                                        confirmPassword
                                )
                        ) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Passwords do not match.",
                                    "Create Account",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            return;
                        }


                        // =================================================
                        // REGISTER
                        // =================================================

                        try {

                            boolean success =
                                    service.register(username,
                                            password
                                            );


                                    if (success) {

                                        JOptionPane.showMessageDialog(
                                                this,
                                                "Account created successfully!",
                                                "Create Account",
                                                JOptionPane.INFORMATION_MESSAGE
                                        );

                                        new LoginFrame(
                                                service
                                        );

                                        dispose();

                                    } else {

                                        JOptionPane.showMessageDialog(
                                                this,
                                                "Username already exists.",
                                                "Create Account",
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