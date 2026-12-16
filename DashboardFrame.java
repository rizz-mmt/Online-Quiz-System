import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DashboardFrame extends JFrame {

    private QuizService service;

    private int userId;

    private String username;

    private JPanel quizPanel;


    // ================= CONSTRUCTOR =================

    public DashboardFrame(
            QuizService service,
            int userId,
            String username) {

        this.service = service;
        this.userId = userId;
        this.username = username;

        setTitle("Online Quiz System");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        createDashboard();

        setVisible(true);
    }


    // ================= DASHBOARD =================

    private void createDashboard() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        mainPanel.setBackground(
                new Color(245, 247, 250)
        );


        // ================= SIDEBAR =================

        JPanel sidebar =
                new JPanel();

        sidebar.setPreferredSize(
                new Dimension(210, 700)
        );

        sidebar.setBackground(
                new Color(35, 39, 47)
        );

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );


        JLabel logo =
                new JLabel(" OQS");

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        32
                )
        );

        logo.setForeground(
                Color.WHITE
        );

        logo.setBorder(
                new EmptyBorder(
                        25,
                        20,
                        30,
                        10
                )
        );

        sidebar.add(logo);


        JButton homeButton =
                createMenuButton("HOME");

        JButton quizButton =
                createMenuButton("MY QUIZZES");

        JButton resultButton =
                createMenuButton("RESULTS");

        JButton logoutButton =
                createMenuButton("LOGOUT");


        sidebar.add(homeButton);

        sidebar.add(quizButton);

        sidebar.add(resultButton);

        sidebar.add(
                Box.createVerticalGlue()
        );

        sidebar.add(logoutButton);


        // ================= CONTENT =================

        JPanel content =
                new JPanel(
                        new BorderLayout()
                );

        content.setBackground(
                new Color(
                        245,
                        247,
                        250
                )
        );


        // ================= HEADER =================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                Color.WHITE
        );

        header.setBorder(
                new EmptyBorder(
                        15,
                        30,
                        15,
                        30
                )
        );


        JLabel systemName =
                new JLabel(
                        "ONLINE QUIZ"
                );

        systemName.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        JLabel user =
                new JLabel(
                        "Welcome, "
                                + username
                );

        user.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );


        header.add(
                systemName,BorderLayout.WEST
                );

                header.add(
                        user,
                        BorderLayout.EAST
                );


                content.add(
                        header,
                        BorderLayout.NORTH
                );


                // ================= CENTER =================

                JPanel center =
                        new JPanel();

                center.setBackground(
                        new Color(
                                245,
                                247,
                                250
                        )
                );

                center.setLayout(
                        new BoxLayout(
                                center,
                                BoxLayout.Y_AXIS
                        )
                );

                center.setBorder(
                        new EmptyBorder(
                                30,
                                35,
                                30,
                                35
                        )
                );


                // ================= WELCOME =================

                JLabel welcome =
                        new JLabel(
                                "Good Morning, "
                                        + username
                                        + "!"
                        );

                welcome.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                28
                        )
                );

                welcome.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                center.add(welcome);


                JLabel subtitle =
                        new JLabel(
                                "Test your knowledge in OODD"
                        );

                subtitle.setFont(
                        new Font(
                                "Arial",
                                Font.PLAIN,
                                15
                        )
                );

                subtitle.setForeground(
                        new Color(
                                100,
                                105,
                                115
                        )
                );

                subtitle.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                center.add(subtitle);


                center.add(
                        Box.createVerticalStrut(25)
                );


                // ================= STATISTICS =================

                JPanel stats =
                        new JPanel(
                                new GridLayout(
                                        1,
                                        3,
                                        15,
                                        0
                                )
                        );

                stats.setOpaque(false);

                stats.setMaximumSize(
                        new Dimension(
                                Integer.MAX_VALUE,
                                100
                        )
                );

                stats.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );


                try {

                    int totalQuizzes =
                            service.getTotalQuizzes();

                    int completedQuizzes =
                            service.getCompletedQuizzes(
                                    userId
                            );

                    double bestScore =
                            service.getBestScore(
                                    userId
                            );


                    stats.add(
                            createStatCard(
                                    "TOTAL QUIZZES",
                                    String.valueOf(
                                            totalQuizzes
                                    )
                            )
                    );


                    stats.add(
                            createStatCard(
                                    "COMPLETED",
                                    String.valueOf(
                                            completedQuizzes
                                    )
                            )
                    );


                    stats.add(
                            createStatCard(
                                    "BEST SCORE",
                                    String.format(
                                            "%.0f%%",
                                            bestScore
                                    )
                            )
                    );


                } catch (Exception e) {

                    e.printStackTrace();

                    stats.add(
                            createStatCard(
                                    "TOTAL QUIZZES","0"
                                    )
                            );

                            stats.add(
                                    createStatCard(
                                            "COMPLETED",
                                            "0"
                                    )
                            );

                            stats.add(
                                    createStatCard(
                                            "BEST SCORE",
                                            "0%"
                                    )
                            );
                        }


                        center.add(stats);


                        center.add(
                                Box.createVerticalStrut(25)
                        );
                     // ================= SUBJECT =================

                        JPanel subjectCard =

                                new JPanel(

                                        new BorderLayout()

                                );

                        subjectCard.setBackground(

                                Color.WHITE

                        );

                        subjectCard.setBorder(

                                new EmptyBorder(

                                        20,

                                        25,

                                        20,

                                        25

                                )

                        );

                        subjectCard.setMaximumSize(

                                new Dimension(

                                        Integer.MAX_VALUE,

                                        120

                                )

                        );

                        subjectCard.setAlignmentX(

                                Component.LEFT_ALIGNMENT

                        );

                        JPanel subjectText =

                                new JPanel();

                        subjectText.setOpaque(false);

                        subjectText.setLayout(

                                new BoxLayout(

                                        subjectText,

                                        BoxLayout.Y_AXIS

                                )

                        );

                        JLabel subjectTitle =

                                new JLabel(

                                        "CURRENT SUBJECT"

                                );

                        subjectTitle.setFont(

                                new Font(

                                        "Arial",

                                        Font.BOLD,

                                        12

                                )

                        );

                        subjectTitle.setForeground(

                                new Color(

                                        100,

                                        105,

                                        115

                                )

                        );

                        JLabel subject =

                                new JLabel(

                                        "Object-Oriented Design and Development(OODD)"

                                );

                        subject.setFont(

                                new Font(

                                        "Arial",

                                        Font.BOLD,

                                        20

                                )

                        );

                        subjectText.add(

                                subjectTitle

                        );

                        subjectText.add(

                                Box.createVerticalStrut(8)

                        );

                        subjectText.add(subject);

                        subjectCard.add(

                                subjectText,

                                BorderLayout.CENTER

                        );

                        center.add(subjectCard);

                        center.add(

                                Box.createVerticalStrut(25)

                        );


                        // ================= UPCOMING QUIZ =================

                        JLabel upcoming =
                                new JLabel(
                                        "UPCOMING QUIZ"
                                );

                        upcoming.setFont(
                                new Font(
                                        "Arial",
                                        Font.BOLD,
                                        18
                                )
                        );

                        upcoming.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );

                        center.add(upcoming);


                        center.add(
                                Box.createVerticalStrut(10)
                        );

                        
                        // ================= QUIZ PANEL =================

                        quizPanel =
                                new JPanel();

                        quizPanel.setOpaque(false);

                        quizPanel.setLayout(
                                new BoxLayout(
                                        quizPanel,
                                        BoxLayout.Y_AXIS
                                )
                        );

                        quizPanel.setAlignmentX(
                                Component.LEFT_ALIGNMENT
                        );


                        JScrollPane scroll =
                                new JScrollPane(
                                        quizPanel
                                );

                        scroll.setBorder(null);

                        scroll.setOpaque(false);

                        scroll.getViewport()
                                .setOpaque(false);


                        center.add(scroll);


                        content.add(
                                center,
                                BorderLayout.CENTER
                        );


                        // ================= ADD TO FRAME =================

                        mainPanel.add(
                                sidebar,
                                BorderLayout.WEST
                        );

                        mainPanel.add(
                                content,
                                BorderLayout.CENTER
                        );

                        add(mainPanel);


                        // ================= LOAD QUIZZES =================

                        loadQuizzes();


                        // ================= RESULTS =================

                        resultButton.addActionListener(
                                e -> {

                                    new ResultFrame(
                                            service,
                                            userId,
                                            username
                                    );

                                    dispose();
                                }
                        );


                        // ================= HOME =================

                        homeButton.addActionListener(
                                e -> {

                                    JOptionPane.showMessageDialog(
                                            this,
                                            "You are already on HOME."
                                    );
                                }
                        );


                        // ================= MY QUIZZES =================

                        quizButton.addActionListener(
                                e -> {

                                    JOptionPane.showMessageDialog(
                                            this,
                                            "Your quizzes are shown below."
                                    );
                                }
                        );


                        // ================= LOGOUT =================

                        logoutButton.addActionListener(
                                e -> {

                                    dispose();

                                    new LoginFrame(
                                            service
                                    );
                                }
                        );
                    }


                    // ================= MENU BUTTON =================

                    private JButton createMenuButton(
                            String text) {

                        JButton button =
                                new JButton(text);

                        button.setMaximumSize(
                                new Dimension(
                                        210,
                                        50
                                )
                        );

                        button.setAlignmentX(
                                Component.CENTER_ALIGNMENT
                        );

                        button.setHorizontalAlignment(
                                SwingConstants.LEFT
                        );

                        button.setBorder(
                                new EmptyBorder(
                                        10,
                                        25,
                                        10,10
                                        )
                                );

                                button.setFocusPainted(false);

                                button.setBorderPainted(false);

                                button.setBackground(
                                        new Color(
                                                35,
                                                39,
                                                47
                                        )
                                );

                                button.setForeground(
                                        Color.WHITE
                                );

                                button.setFont(
                                        new Font(
                                                "Arial",
                                                Font.BOLD,
                                                13
                                        )
                                );

                                return button;
                            }


                            // ================= STAT CARD =================

                            private JPanel createStatCard(
                                    String title,
                                    String value) {

                                JPanel card =
                                        new JPanel();

                                card.setBackground(
                                        Color.WHITE
                                );

                                card.setLayout(
                                        new BoxLayout(
                                                card,
                                                BoxLayout.Y_AXIS
                                        )
                                );

                                card.setBorder(
                                        new EmptyBorder(
                                                15,
                                                20,
                                                15,
                                                20
                                        )
                                );


                                JLabel titleLabel =
                                        new JLabel(title);

                                titleLabel.setFont(
                                        new Font(
                                                "Arial",
                                                Font.BOLD,
                                                11
                                        )
                                );

                                titleLabel.setForeground(
                                        new Color(
                                                110,
                                                115,
                                                125
                                        )
                                );


                                JLabel valueLabel =
                                        new JLabel(value);

                                valueLabel.setFont(
                                        new Font(
                                                "Arial",
                                                Font.BOLD,
                                                25
                                        )
                                );


                                card.add(titleLabel);

                                card.add(
                                        Box.createVerticalStrut(8)
                                );

                                card.add(valueLabel);


                                return card;
                            }


                            // ================= LOAD QUIZZES =================

                            private void loadQuizzes() {

                                try {

                                    List<Quiz> quizzes =
                                            service.getQuizzes();


                                    if (
                                            quizzes == null
                                            ||
                                            quizzes.isEmpty()
                                    ) {

                                        JLabel noQuiz =
                                                new JLabel(
                                                        "No quizzes available."
                                                );

                                        noQuiz.setFont(
                                                new Font(
                                                        "Arial",
                                                        Font.PLAIN,
                                                        16
                                                )
                                        );

                                        noQuiz.setAlignmentX(
                                                Component.LEFT_ALIGNMENT
                                        );

                                        quizPanel.add(noQuiz);

                                        return;
                                    }


                                    DateTimeFormatter dateFormat =
                                            DateTimeFormatter.ofPattern(
                                                    "dd MMM yyyy"
                                            );


                                    DateTimeFormatter timeFormat =
                                            DateTimeFormatter.ofPattern(
                                                    "hh:mm a"
                                            );


                                    for (Quiz quiz : quizzes) {

                                        JPanel card =
                                                createQuizCard(
                                                        quiz,
                                                        dateFormat,
                                                        timeFormat
                                                );


                                        quizPanel.add(card);


                                        quizPanel.add(
                                                Box.createVerticalStrut(
                                                        12
                                                )
                                        );
                                    }


                                    quizPanel.revalidate();

                                    quizPanel.repaint();


                                } catch (Exception e) {

                                    e.printStackTrace();

                                    JOptionPane.showMessageDialog(
                                            this,

                                            "Cannot Load Quiz.\n"
                                                    + e.getMessage(),

                                            "Error",

                                            JOptionPane.ERROR_MESSAGE);
                                }
                            }


                            // ================= QUIZ CARD =================

                            private JPanel createQuizCard(
                                    Quiz quiz,
                                    DateTimeFormatter dateFormat,
                                    DateTimeFormatter timeFormat) {

                                JPanel card =
                                        new JPanel(
                                                new BorderLayout(
                                                        20,
                                                        10
                                                )
                                        );

                                card.setBackground(
                                        Color.WHITE
                                );

                                card.setBorder(
                                        new EmptyBorder(
                                                18,
                                                20,
                                                18,
                                                20
                                        )
                                );


                                // ================= TITLE =================

                                JLabel title =
                                        new JLabel(
                                                quiz.getTitle()
                                        );

                                title.setFont(
                                        new Font(
                                                "Arial",
                                                Font.BOLD,
                                                18
                                        )
                                );


                                // ================= INFORMATION =================

                                JLabel information =
                                        new JLabel(
                                                "<html>"
                                                        + "Subject: "
                                                        + quiz.getSubject()
                                                        + "<br>"
                                                        + "Date: "
                                                        + quiz.getStartDate()
                                                        .format(dateFormat)
                                                        + "<br>"
                                                        + "Time: "
                                                        + quiz.getStartTime()
                                                        .format(timeFormat)
                                                        + " - "
                                                        + quiz.getEndTime()
                                                        .format(timeFormat)
                                                        + "<br>"
                                                        + "Duration: "
                                                        + quiz.getDuration()
                                                        + " minutes"
                                                        + "</html>"
                                        );


                                information.setFont(
                                        new Font(
                                                "Arial",
                                                Font.PLAIN,
                                                13
                                        )
                                );


                                // ================= TEXT =================

                                JPanel text =
                                        new JPanel();

                                text.setOpaque(false);

                                text.setLayout(
                                        new BoxLayout(
                                                text,
                                                BoxLayout.Y_AXIS
                                        )
                                );


                                text.add(title);

                                text.add(
                                        Box.createVerticalStrut(8)
                                );

                                text.add(information);


                                // ================= START BUTTON =================

                                JButton startButton =
                                        new JButton(
                                                "START QUIZ →"
                                        );

                                startButton.setFont(
                                        new Font(
                                                "Arial",
                                                Font.BOLD,
                                                13
                                        )
                                );

                                startButton.setFocusPainted(false);


                                startButton.addActionListener(
                                        e -> {

                                            new QuizFrame(
                                                    service,
                                                    userId,
                                                    quiz
                                            );

                                            dispose();
                                        }
                                );


                                // ================= ADD =================

                                card.add(
                                        text,
                                        BorderLayout.CENTER
                                );

                                card.add(
                                        startButton,
                                        BorderLayout.EAST
                                );


                                return card;
                            }
                        }