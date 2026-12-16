import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.util.List;

public class ResultFrame extends JFrame {

    private QuizService service;
    private String username;
    private int userId; 
    private JPanel resultPanel;


    // ================= CONSTRUCTOR =================

    public ResultFrame(
            QuizService service,
            int userId,
            String username) {

        this.service = service;
        this.userId=userId;
        this.username = username;
       

        setTitle(
                "Online Quick System - Results"
        );

        setSize(
                900,
                650
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        createUI();

        loadResults();

        setVisible(true);
    }


    // ================= CREATE UI =================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        mainPanel.setBackground(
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
                        20,
                        30,
                        20,
                        30
                )
        );


        JLabel title =
                new JLabel(
                        "QUIZ RESULTS"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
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
                        14
                )
        );


        header.add(
                title,
                BorderLayout.WEST
        );

        header.add(
                user,
                BorderLayout.EAST
        );


        // ================= RESULT PANEL =================

        resultPanel =
                new JPanel();

        resultPanel.setBackground(
                new Color(
                        245,
                        247,
                        250
                )
        );

        resultPanel.setLayout(
                new BoxLayout(
                        resultPanel,
                        BoxLayout.Y_AXIS
                )
        );

        resultPanel.setBorder(
                new EmptyBorder(
                        30,
                        40,
                        30,
                        40
                )
        );


        JScrollPane scroll =
                new JScrollPane(
                        resultPanel
                );

        scroll.setBorder(null);


        // ================= BACK BUTTON =================

        JButton backButton =
                new JButton(
                        "← BACK TO DASHBOARD"
                );

        backButton.setFocusPainted(false);


        backButton.addActionListener(
                e -> {

                    new DashboardFrame(
                            service,
                            userId,
                            username
                    );

                    dispose();
                }
        );


        JPanel bottom =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        bottom.setBackground(
                new Color(
                        245,
                        247,
                        250
                )
        );bottom.add(
                backButton
        );


        // ================= ADD =================

        mainPanel.add(
                header,
                BorderLayout.NORTH
        );

        mainPanel.add(
                scroll,
                BorderLayout.CENTER
        );

        mainPanel.add(
                bottom,
                BorderLayout.SOUTH
        );


        add(mainPanel);
    }


    // ================= LOAD RESULTS =================

    private void loadResults() {

        try {

            /*
             * Temporary user ID
             */
            int userId = 1;


            List<Result> results =
                    service.getResults(
                            userId
                    );


            if (
                    results == null
                    ||
                    results.isEmpty()
            ) {

                JLabel noResult =
                        new JLabel(
                                "No quiz results yet."
                        );

                noResult.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                18
                        )
                );

                noResult.setAlignmentX(
                        Component.CENTER_ALIGNMENT
                );

                resultPanel.add(
                        noResult
                );

                return;
            }


            for (
                    Result result :
                    results
            ) {

                resultPanel.add(
                        createResultCard(
                                result
                        )
                );

                resultPanel.add(
                        Box.createVerticalStrut(
                                15
                        )
                );
            }


            resultPanel.revalidate();

            resultPanel.repaint();


        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,

                    "Cannot load results.\n"
                            + e.getMessage(),

                    "Error",

                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= RESULT CARD =================

    private JPanel createResultCard(
            Result result) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                Color.WHITE
        );

        card.setBorder(
                new EmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );

        card.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        150
                )
        );


        // ================= LEFT =================

        JPanel left =
                new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                ));


        JLabel quizTitle =
                new JLabel(
                        "QUIZ RESULT"
                );

        quizTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        JLabel total =
                new JLabel(
                        "Total Questions: "
                                + result.getTotal()
                );


        JLabel correct =
                new JLabel(
                        "Correct Answers: "
                                + result.getCorrect()
                );


        JLabel wrong =
                new JLabel(
                        "Wrong Answers: "
                                + result.getWrong());


        total.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        correct.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        wrong.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        left.add(
                quizTitle
        );

        left.add(
                Box.createVerticalStrut(
                        10
                )
        );

        left.add(total);

        left.add(correct);

        left.add(wrong);


        // ================= SCORE =================

        JLabel score =
                new JLabel(
                        String.format(
                                "%.1f%%",
                                result.getScore()
                        )
                );

        score.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        score.setForeground(
                new Color(
                        45,
                        85,
                        160
                )
        );


        card.add(
                left,
                BorderLayout.CENTER
        );

        card.add(
                score,
                BorderLayout.EAST
        );


        return card;
    }
}