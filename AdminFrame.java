import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AdminFrame extends JFrame {

    private QuizService service;
    private JPanel quizPanel;

    private static final Color PRIMARY =
            new Color(28, 36, 56);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color TEXT =
            new Color(35, 38, 55);

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss");


    public AdminFrame(QuizService service) {

        this.service = service;

        setTitle("Admin Dashboard");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLayout(new BorderLayout());


        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();

        sidebar.setBackground(PRIMARY);

        sidebar.setPreferredSize(
                new Dimension(230, 700)
        );

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );


        JLabel logo = new JLabel("OQ");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        38
                )
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        sidebar.add(
                Box.createVerticalStrut(30)
        );

        sidebar.add(logo);

        sidebar.add(
                Box.createVerticalStrut(40)
        );


        JLabel adminLabel =
                new JLabel("ADMIN PANEL");

        adminLabel.setForeground(
                Color.LIGHT_GRAY
        );

        adminLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        adminLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        sidebar.add(adminLabel);

        sidebar.add(
                Box.createVerticalStrut(30)
        );


        JButton dashboardButton =
                createSidebarButton(
                        "ADMIN DASHBOARD"
                );

        JButton questionButton =
                createSidebarButton(
                        "QUESTIONS"
                );

        JButton resultButton =
                createSidebarButton(
                        "RESULTS"
                );

        JButton logoutButton =
                createSidebarButton(
                        "LOGOUT"
                );


        sidebar.add(dashboardButton);

        sidebar.add(
                Box.createVerticalStrut(10)
        );

        sidebar.add(questionButton);

        sidebar.add(
                Box.createVerticalStrut(10)
        );

        sidebar.add(resultButton);

        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logoutButton);

        sidebar.add(
                Box.createVerticalStrut(30)
        );


        add(
                sidebar,
                BorderLayout.WEST
        );


        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(
                new BorderLayout()
        );

        mainPanel.setBackground(
                BACKGROUND
        );


        // ================= HEADER =================

        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(
                BACKGROUND
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        30,
                        20,30
                        )
                );


                JLabel title =
                        new JLabel("Admin Dashboard");

                title.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                28
                        )
                );

                title.setForeground(TEXT);


                JButton addQuizButton =
                        new JButton("+ ADD QUIZ");

                addQuizButton.setBackground(
                        PRIMARY
                );

                addQuizButton.setForeground(
                        Color.WHITE
                );

                addQuizButton.setFocusPainted(false);

                addQuizButton.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                14
                        )
                );


                header.add(
                        title,
                        BorderLayout.WEST
                );

                header.add(
                        addQuizButton,
                        BorderLayout.EAST
                );


                mainPanel.add(
                        header,
                        BorderLayout.NORTH
                );


                // ================= QUIZ PANEL =================

                quizPanel = new JPanel();

                quizPanel.setBackground(
                        BACKGROUND
                );

                quizPanel.setLayout(
                        new BoxLayout(
                                quizPanel,
                                BoxLayout.Y_AXIS
                        )
                );


                JScrollPane scrollPane =
                        new JScrollPane(quizPanel);

                scrollPane.setBorder(null);

                scrollPane.getVerticalScrollBar()
                        .setUnitIncrement(16);


                mainPanel.add(
                        scrollPane,
                        BorderLayout.CENTER
                );


                add(
                        mainPanel,
                        BorderLayout.CENTER
                );


                // ================= ACTIONS =================

                addQuizButton.addActionListener(
                        e -> showQuizDialog(null)
                );


                dashboardButton.addActionListener(
                        e -> loadQuizzes()
                );


                questionButton.addActionListener(
                        e -> {

                            new QuestionManagementFrame(
                                    service
                            ).setVisible(true);
                        }
                );


                resultButton.addActionListener(
                        e -> {

                            new AdminResultsFrame(
                                    service
                            ).setVisible(true);
                        }
                );


                logoutButton.addActionListener(
                        e -> {

                            dispose();

                            new AdminLoginFrame(
                                    service
                            ).setVisible(true);
                        }
                );


                // Load quizzes
                loadQuizzes();
            }


            // =====================================================
            // SIDEBAR BUTTON
            // =====================================================

            private JButton createSidebarButton(
                    String text) {

                JButton button =
                        new JButton(text);

                button.setMaximumSize(
                        new Dimension(
                                190,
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

                button.setBorderPainted(false);

                button.setFocusPainted(false);

                button.setHorizontalAlignment(
                        SwingConstants.LEFT
                );

                return button;
            }


            // =====================================================
            // LOAD QUIZZES
            // =====================================================

            private void loadQuizzes() {

                quizPanel.removeAll();

                try {

                    List<Quiz> quizzes =
                            service.getQuizzes();


                    if (quizzes == null
                            || quizzes.isEmpty()) {

                        JLabel emptyLabel =
                                new JLabel("No quizzes available."
                                        );

                        emptyLabel.setFont(
                                new Font(
                                        "Arial",
                                        Font.PLAIN,
                                        18
                                )
                        );

                        emptyLabel.setAlignmentX(
                                Component.CENTER_ALIGNMENT
                        );

                        quizPanel.add(
                                Box.createVerticalStrut(30)
                        );

                        quizPanel.add(emptyLabel);

                    } else {

                        for (Quiz quiz : quizzes) {

                            quizPanel.add(
                                    createQuizCard(quiz)
                            );

                            quizPanel.add(
                                    Box.createVerticalStrut(15)
                            );
                        }
                    }


                } catch (Exception e) {

                    e.printStackTrace();

                    JOptionPane.showMessageDialog(
                            this,
                            "Cannot load quizzes.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }


                quizPanel.revalidate();

                quizPanel.repaint();
            }


            // =====================================================
            // QUIZ CARD
            // =====================================================

            private JPanel createQuizCard(
                    Quiz quiz) {

                JPanel card = new JPanel(
                        new BorderLayout()
                );

                card.setBackground(
                        Color.WHITE
                );

                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(
                                                220,
                                                223,
                                                230
                                        )
                                ),
                                BorderFactory.createEmptyBorder(
                                        18,
                                        20,
                                        18,
                                        20
                                )
                        )
                );

                card.setMaximumSize(
                        new Dimension(
                                Integer.MAX_VALUE,
                                150
                        )
                );


                // ================= INFO =================

                JPanel infoPanel = new JPanel();

                infoPanel.setBackground(
                        Color.WHITE
                );

                infoPanel.setLayout(
                        new BoxLayout(
                                infoPanel,
                                BoxLayout.Y_AXIS
                        )
                );


                JLabel title =
                        new JLabel(
                                quiz.getTitle()
                        );

                title.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                21
                        )
                );

                title.setForeground(TEXT);


                JLabel subject =
                        new JLabel(
                                "Subject: "
                                        + quiz.getSubject()
                        );

                subject.setFont(
                        new Font(
                                "Arial",
                                Font.PLAIN,
                                14
                        )
                );


                JLabel date =
                        new JLabel(
                                "Date: "
                                        + quiz.getStartDate()
                                        + " → "
                                        + quiz.getEndDate()
                        );


                JLabel time =
                        new JLabel(
                                "Time: "
                                        + quiz.getStartTime()
                                        + " → "
                                        + quiz.getEndTime()
                        );


                JLabel duration =
                        new JLabel(
                                "Duration: "
                                        + quiz.getDuration()
                                        + " minutes");


                infoPanel.add(title);

                infoPanel.add(
                        Box.createVerticalStrut(5)
                );

                infoPanel.add(subject);

                infoPanel.add(date);

                infoPanel.add(time);

                infoPanel.add(duration);


                card.add(
                        infoPanel,
                        BorderLayout.CENTER
                );


                // ================= BUTTONS =================

                JPanel buttonPanel =
                        new JPanel();

                buttonPanel.setBackground(
                        Color.WHITE
                );

                buttonPanel.setLayout(
                        new BoxLayout(
                                buttonPanel,
                                BoxLayout.Y_AXIS
                        )
                );


                JButton questionButton =
                        new JButton("QUESTIONS");

                JButton editButton =
                        new JButton("EDIT");

                JButton deleteButton =
                        new JButton("DELETE");


                styleSmallButton(questionButton);

                styleSmallButton(editButton);

                deleteButton.setBackground(
                        new Color(
                                180,
                                50,
                                50
                        )
                );

                deleteButton.setForeground(
                        Color.WHITE
                );

                deleteButton.setFocusPainted(false);


                buttonPanel.add(
                        questionButton
                );

                buttonPanel.add(
                        Box.createVerticalStrut(5)
                );

                buttonPanel.add(
                        editButton
                );

                buttonPanel.add(
                        Box.createVerticalStrut(5)
                );

                buttonPanel.add(
                        deleteButton
                );


                card.add(
                        buttonPanel,
                        BorderLayout.EAST
                );


                // ================= ACTIONS =================

                questionButton.addActionListener(
                        e -> {

                            new QuestionManagementFrame(
                                    service,
                                    quiz.getQuizId()
                            ).setVisible(true);
                        }
                );


                editButton.addActionListener(
                        e -> showQuizDialog(quiz)
                );


                deleteButton.addActionListener(
                        e -> deleteQuiz(quiz)
                );


                return card;
            }


            // =====================================================
            // SMALL BUTTON STYLE
            // =====================================================

            private void styleSmallButton(
                    JButton button) {

                button.setBackground(
                        PRIMARY
                );

                button.setForeground(
                        Color.WHITE
                );

                button.setFocusPainted(false);

                button.setPreferredSize(
                        new Dimension(
                                110,
                                30
                        )
                );
            }


            // =====================================================
            // ADD / EDIT QUIZ DIALOG
            // =====================================================

            private void showQuizDialog(Quiz quiz) {

                boolean isEdit = quiz != null;

                JDialog dialog = new JDialog(this,
                        isEdit ? "EDIT QUIZ" : "ADD QUIZ",
                        true);

                dialog.setSize(500, 550);
                dialog.setLocationRelativeTo(this);
                dialog.setLayout(new BorderLayout());

                JPanel formPanel = new JPanel(new GridLayout(7, 1, 10, 10));
                formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

                // ================= FIELDS =================

                JTextField titleField = createField("Quiz Title");

                JTextField subjectField = createField("Subject");

                JTextField startDateField =
                        createField("Start Date (yyyy-MM-dd)");

                JTextField startTimeField =
                        createField("Start Time (HH:mm:ss)");

                JTextField endDateField =
                        createField("End Date (yyyy-MM-dd)");

                JTextField endTimeField =
                        createField("End Time (HH:mm:ss)");

                JTextField durationField =
                        createField("Duration (minutes)");

                // ================= EDIT DATA =================

                if (isEdit) {

                    titleField.setText(quiz.getTitle());
                    subjectField.setText(quiz.getSubject());

                    startDateField.setText(
                            quiz.getStartDate().format(DATE_FORMAT));

                    startTimeField.setText(
                            quiz.getStartTime().format(TIME_FORMAT));

                    endDateField.setText(
                            quiz.getEndDate().format(DATE_FORMAT));

                    endTimeField.setText(
                            quiz.getEndTime().format(TIME_FORMAT));

                    durationField.setText(
                            String.valueOf(quiz.getDuration()));
                }

                // ================= ADD FIELDS =================

                formPanel.add(titleField);
                formPanel.add(subjectField);
                formPanel.add(startDateField);
                formPanel.add(startTimeField);
                formPanel.add(endDateField);
                formPanel.add(endTimeField);
                formPanel.add(durationField);

                dialog.add(formPanel, BorderLayout.CENTER);

                // ================= BUTTONS =================

                JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

                JButton cancelButton = new JButton("CANCEL");
                JButton saveButton = new JButton(
                        isEdit ? "UPDATE QUIZ" : "ADD QUIZ");

                buttonPanel.add(cancelButton);
                buttonPanel.add(saveButton);

                dialog.add(buttonPanel, BorderLayout.SOUTH);

                // ================= CANCEL =================

                cancelButton.addActionListener(e -> dialog.dispose());

                // ================= SAVE =================

                saveButton.addActionListener(e -> {

                    try {

                        String title = titleField.getText().trim();
                        String subject = subjectField.getText().trim();

                        String startDateText =
                                startDateField.getText().trim();

                        String startTimeText =
                                startTimeField.getText().trim();

                        String endDateText =
                                endDateField.getText().trim();

                        String endTimeText =
                                endTimeField.getText().trim();

                        String durationText =
                                durationField.getText().trim();

                        // ================= VALIDATION =================

                        if (title.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Please enter Quiz Title.");
                            return;
                        }

                        if (subject.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Please enter Subject.");
                            return;
                        }

                        if (startDateText.isEmpty()
                                || startTimeText.isEmpty()
                                || endDateText.isEmpty()
                                || endTimeText.isEmpty()
                                || durationText.isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Please fill all fields.");

                            return;
                        }

                        // ================= PARSE =================

                        LocalDate startDate =
                                LocalDate.parse(
                                        startDateText,
                                        DATE_FORMAT);

                        LocalTime startTime =
                                LocalTime.parse(
                                        startTimeText,
                                        TIME_FORMAT);

                        LocalDate endDate =
                                LocalDate.parse(
                                        endDateText,
                                        DATE_FORMAT);

                        LocalTime endTime =
                                LocalTime.parse(
                                        endTimeText,
                                        TIME_FORMAT);

                        int duration =
                                Integer.parseInt(durationText);

                        if (duration <= 0) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Duration must be greater than 0.");

                            return;
                        }

                        // ================= CREATE QUIZ =================

                        int quizId = isEdit
                                ? quiz.getQuizId()
                                : 0;

                        Quiz newQuiz = new Quiz(
                                quizId,
                                subject,
                                title,
                                startDate,
                                startTime,
                                endDate,
                                endTime,
                                duration
                        );

                        // ================= DATABASE =================

                        boolean success;

                        if (isEdit) {

                            success = service.updateQuiz(newQuiz);

                        } else {

                            success = service.addQuiz(newQuiz);
                        }

                        // ================= RESULT =================

                        if (success) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    isEdit
                                            ? "Quiz updated successfully!"
                                            : "Quiz added successfully!");

                            dialog.dispose();

                            // Reload quiz cards
                            loadQuizzes();

                        } else {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Quiz could not be saved.",
                                    "Save Error",
                                    JOptionPane.ERROR_MESSAGE);
                        }

                    } catch (java.time.format.DateTimeParseException ex) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Invalid date/time format.\n\n"
                                + "Date: yyyy-MM-dd\n"
                                + "Time: HH:mm:ss",
                                "Format Error",
                                JOptionPane.ERROR_MESSAGE);

                    } catch (NumberFormatException ex) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Duration must be a number.",
                                "Format Error",
                                JOptionPane.ERROR_MESSAGE);

                    } catch (Exception ex) {

                        // IMPORTANT:
                        // Show the REAL error instead of hiding it.

                        ex.printStackTrace();

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Cannot save quiz.\n\n"
                                + ex.getMessage(),
                                "Database / Server Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                });

                dialog.setVisible(true);
            }
            // =====================================================
            // CREATE FIELD
            // =====================================================

            private JTextField createField(
                    String title) {

                JTextField field =
                        new JTextField();

                field.setMaximumSize(
                        new Dimension(
                                Integer.MAX_VALUE,
                                45
                        )
                );

                field.setBorder(BorderFactory.createTitledBorder(
                        title
                )
        );

        return field;
    }


    // =====================================================
    // DELETE QUIZ
    // =====================================================

    private void deleteQuiz(
            Quiz quiz) {

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete quiz \""
                                + quiz.getTitle()
                                + "\"?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                confirm
                        != JOptionPane.YES_OPTION
        ) {

            return;
        }


        try {

            boolean success =
                    service.deleteQuiz(
                            quiz.getQuizId()
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Quiz deleted successfully!"
                );

                loadQuizzes();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete failed.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }


        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Cannot delete quiz.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}