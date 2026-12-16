import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public class QuizFrame extends JFrame {

    private QuizService service;

    private int userId;

    private Quiz quiz;

    private List<Question> questions;

    private List<Answer> answers;

    private int currentQuestion = 0;


    // ================= TIMER =================

    private JLabel timerLabel;

    private Timer quizTimer;

    private int remainingSeconds;


    // ================= QUESTION UI =================

    private JLabel questionNumberLabel;

    private JTextArea questionLabel;

    private JRadioButton optionA;

    private JRadioButton optionB;

    private JRadioButton optionC;

    private JRadioButton optionD;

    private ButtonGroup optionGroup;

    private JButton previousButton;

    private JButton nextButton;

    private JButton submitButton;


    // ================= COLORS =================

    private static final Color PRIMARY =
            new Color(108, 99, 255);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color TEXT =
            new Color(35, 38, 55);


    // ================= CONSTRUCTOR =================

    public QuizFrame(

            QuizService service,

            int userId,

            Quiz quiz

    ) {

        this.service = service;

        this.userId = userId;

        this.quiz = quiz;


        questions =
                new ArrayList<Question>();


        answers =
                new ArrayList<Answer>();


        setTitle(
                "Online Quiz - "
                        + quiz.getTitle()
        );


        setSize(
                1000,
                700
        );


        setLocationRelativeTo(null);


        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );


        setLayout(
                new BorderLayout()
        );


        createUI();

        loadQuestions();

        setVisible(true);
    }


    // ================= CREATE UI =================

    private void createUI() {


        // ================= HEADER =================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );


        header.setBackground(
                Color.WHITE
        );


        header.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        25,
                        15,
                        25
                )
        );


        // ================= TITLE =================

        JLabel titleLabel =
                new JLabel(
                        quiz.getTitle()
                );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        titleLabel.setForeground(
                TEXT
        );


        // ================= TIMER =================

        timerLabel =
                new JLabel(
                        "TIME LEFT: 00:00"
                );


        timerLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        timerLabel.setForeground(
                PRIMARY
        );


        header.add(
                titleLabel,
                BorderLayout.WEST
        );


        header.add(
                timerLabel,
                BorderLayout.EAST
        );


        add(
                header,
                BorderLayout.NORTH
        );


        // ================= CENTER =================

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout()
                );


        centerPanel.setBackground(
                BACKGROUND
        );


        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        40,
                        25,
                        40
                )
        );


        // ================= QUESTION NUMBER =================

        questionNumberLabel =
                new JLabel(
                        "Question 1"
                );


        questionNumberLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        questionNumberLabel.setForeground(
                PRIMARY
        );


        centerPanel.add(
                questionNumberLabel,
                BorderLayout.NORTH
        );


        // ================= QUESTION =================

        questionLabel =
                new JTextArea();


        questionLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );


        questionLabel.setForeground(
                TEXT
        );


        questionLabel.setBackground(
                BACKGROUND
        );


        questionLabel.setLineWrap(
                true
        );


        questionLabel.setWrapStyleWord(
                true
        );


        questionLabel.setEditable(
                false
        );


        questionLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        0,
                        20,
                        0
                )
        );


        JScrollPane questionScroll =
                new JScrollPane(
                        questionLabel
                );


        questionScroll.setBorder(
                null
        );


        questionScroll.getViewport()
                .setBackground(
                        BACKGROUND
                );


        centerPanel.add(
                questionScroll,
                BorderLayout.CENTER
        );


        // ================= OPTIONS =================

        JPanel optionPanel =
                new JPanel();


        optionPanel.setLayout(
                new BoxLayout(
                        optionPanel,
                        BoxLayout.Y_AXIS
                )
        );


        optionPanel.setBackground(
                BACKGROUND
        );


        optionA =
                new JRadioButton();

        optionB =
                new JRadioButton();

        optionC =
                new JRadioButton();

        optionD =
                new JRadioButton();


        optionGroup =
                new ButtonGroup();


        optionGroup.add(
                optionA
        );

        optionGroup.add(
                optionB
        );

        optionGroup.add(
                optionC
        );

        optionGroup.add(
                optionD
        );


        setupOption(
                optionA,
                optionPanel
        );


        setupOption(
                optionB,
                optionPanel
        );


        setupOption(
                optionC,
                optionPanel
        );


        setupOption(
                optionD,
                optionPanel
        );


        centerPanel.add(
                optionPanel,
                BorderLayout.SOUTH
        );


        add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ================= BOTTOM =================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                15,
                                15
                        )
                );


        bottomPanel.setBackground(
                Color.WHITE
        );


        previousButton =
                new JButton(
                        "PREVIOUS"
                );


        nextButton =
                new JButton(
                        "NEXT"
                );


        submitButton =
                new JButton(
                        "SUBMIT QUIZ"
                );


        styleButton(
                previousButton
        );


        styleButton(
                nextButton
        );


        styleButton(
                submitButton
        );


        bottomPanel.add(
                previousButton
        );


        bottomPanel.add(
                nextButton
        );


        bottomPanel.add(
                submitButton
        );


        add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // ================= BUTTON EVENTS =================

        previousButton.addActionListener(
                e -> previousQuestion()
        );


        nextButton.addActionListener(
                e -> nextQuestion()
        );


        submitButton.addActionListener(
                e -> submitQuiz()
        );

    }


    // ================= OPTION STYLE =================

    private void setupOption(

            JRadioButton button,

            JPanel panel

    ) {

        button.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        17
                )
        );


        button.setForeground(
                TEXT
        );


        button.setBackground(
                Color.WHITE
        );


        button.setFocusPainted(
                false
        );


        button.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        50
                )
        );


        button.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        220,
                                        220,
                                        220
                                )
                        ),

                        BorderFactory.createEmptyBorder(
                                12,
                                15,
                                12,
                                15
                        )
                )
        );


        panel.add(
                button
        );


        panel.add(
                Box.createVerticalStrut(
                        8
                )
        );

    }


    // ================= BUTTON STYLE =================

    private void styleButton(

            JButton button

    ) {

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        button.setForeground(
                Color.WHITE
        );


        button.setBackground(
                PRIMARY
        );


        button.setFocusPainted(
                false
        );


        button.setBorderPainted(
                false
        );


        button.setPreferredSize(
                new Dimension(
                        140,
                        40
                )
        );

    }


    // ================= LOAD QUESTIONS =================

    private void loadQuestions() {

        try {

            questions =
                    service.getQuestionsByQuiz(
                            quiz.getQuizId()
                    );


            if (
                    questions == null
                    ||
                    questions.isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "No questions available."
                );

                dispose();

                return;
            }


            // =========================================
            // RANDOM QUESTION ORDER
            // =========================================

            Collections.shuffle(
                    questions
            );


            // =========================================
            // CREATE ANSWERS
            // =========================================

            answers.clear();


            for (
                    Question question
                    : questions
            ) {

                answers.add(
                        new Answer(
                                question.getId(),
                                ""
                        )
                );
            }


            currentQuestion = 0;


            showQuestion();


            // =========================================
            // START TIMER
            // =========================================

            startTimer(
                    quiz.getDuration()
            );

        }

        catch (Exception e) {

            e.printStackTrace();


            JOptionPane.showMessageDialog(
                    this,
                    "Cannot load questions.\n\n"
                            + e.getMessage()
            );

        }

    }


    // ================= SHOW QUESTION =================

    private void showQuestion() {


        if (
                questions == null
                ||
                questions.isEmpty()
        ) {

            return;

        }


        Question question =
                questions.get(
                        currentQuestion
                );


        // ================= QUESTION NUMBER =================

        questionNumberLabel.setText(

                "Question "
                        + (currentQuestion + 1)
                        + " / "
                        + questions.size()

        );


        // ================= QUESTION TEXT =================

        questionLabel.setText(

                question.getQuestionText()

        );


        questionLabel.setCaretPosition(
                0
        );


        // ================= OPTIONS =================

        optionA.setText(

                "A. "
                        + question.getOptionA()

        );


        optionB.setText(

                "B. "
                        + question.getOptionB()

        );


        optionC.setText(

                "C. "
                        + question.getOptionC()

        );


        optionD.setText(

                "D. "
                        + question.getOptionD()

        );


        // ================= CLEAR SELECTION =================

        optionGroup.clearSelection();


        // ================= RESTORE PREVIOUS ANSWER =================

        Answer answer =
                answers.get(
                        currentQuestion
                );


        if (
                answer != null
                &&
                answer.getSelectedAnswer()
                        != null
        ) {

            String selected =
                    answer.getSelectedAnswer();


            if (
                    selected.equalsIgnoreCase(
                            "A"
                    )
            ) {

                optionA.setSelected(
                        true
                );

            }


            else if (
                    selected.equalsIgnoreCase(
                            "B"
                    )
            ) {

                optionB.setSelected(
                        true
                );

            }


            else if (
                    selected.equalsIgnoreCase(
                            "C"
                    )
            ) {

                optionC.setSelected(
                        true
                );

            }


            else if (
                    selected.equalsIgnoreCase(
                            "D"
                    )
            ) {

                optionD.setSelected(
                        true
                );

            }

        }


        // ================= BUTTON STATUS =================

        previousButton.setEnabled(

                currentQuestion > 0

        );


        nextButton.setEnabled(

                currentQuestion
                        <
                        questions.size() - 1

        );

    }


    // ================= SAVE CURRENT ANSWER =================

    private void saveCurrentAnswer() {


        String selected = "";


        if (
                optionA.isSelected()
        ) {

            selected = "A";

        }


        else if (
                optionB.isSelected()
        ) {

            selected = "B";

        }


        else if (
                optionC.isSelected()
        ) {

            selected = "C";

        }


        else if (
                optionD.isSelected()
        ) {

            selected = "D";

        }


        Question question =
                questions.get(
                        currentQuestion
                );


        Answer answer =
                new Answer(

                        question.getId(),

                        selected

                );


        answers.set(

                currentQuestion,

                answer

        );

    }


    // ================= NEXT QUESTION =================

    private void nextQuestion() {


        saveCurrentAnswer();


        if (

                currentQuestion
                        <
                        questions.size() - 1

        ) {

            currentQuestion++;


            showQuestion();

        }

    }


    // ================= PREVIOUS QUESTION =================

    private void previousQuestion() {


        saveCurrentAnswer();


        if (
                currentQuestion > 0
        ) {

            currentQuestion--;


            showQuestion();

        }

    }


    // ================= START TIMER =================

    private void startTimer(

            int durationMinutes

    ) {


        remainingSeconds =
                durationMinutes * 60;


        updateTimerLabel();


        quizTimer =
                new Timer(

                        1000,

                        e -> {


                            remainingSeconds--;


                            if (

                                    remainingSeconds <= 0

                            ) {

                                remainingSeconds = 0;


                                updateTimerLabel();


                                quizTimer.stop();


                                JOptionPane.showMessageDialog(

                                        this,

                                        "Time is up!\n\n"
                                                +
                                                "Your quiz will be submitted.",

                                        "Time Up",

                                        JOptionPane.INFORMATION_MESSAGE

                                );


                                submitQuizAutomatically();


                                return;

                            }


                            updateTimerLabel();

                        }

                );


        quizTimer.start();

    }


    // ================= UPDATE TIMER =================

    private void updateTimerLabel() {


        int minutes =
                remainingSeconds / 60;


        int seconds =
                remainingSeconds % 60;


        timerLabel.setText(

                String.format(

                        "TIME LEFT: %02d:%02d",

                        minutes,

                        seconds

                )

        );


        if (

                remainingSeconds <= 60

        ) {

            timerLabel.setForeground(
                    Color.RED
            );

        }

        else {

            timerLabel.setForeground(
                    PRIMARY
            );

        }

    }


    // ================= SUBMIT QUIZ =================

    private void submitQuiz() {


        saveCurrentAnswer();


        int unanswered =
                countUnansweredQuestions();


        if (

                unanswered > 0

                &&

                remainingSeconds > 0

        ) {


            int result =

                    JOptionPane.showConfirmDialog(

                            this,

                            unanswered
                                    +
                                    " question(s) unanswered.\n\n"
                                    +
                                    "Do you want to submit?",

                            "Submit Quiz",

                            JOptionPane.YES_NO_OPTION,

                            JOptionPane.WARNING_MESSAGE

                    );


            if (

                    result
                            !=
                            JOptionPane.YES_OPTION

            ) {

                return;

            }

        }


        submitQuizToServer();

    }


    // ================= AUTO SUBMIT =================

    private void submitQuizAutomatically() {


        saveCurrentAnswer();


        submitQuizToServer();

    }


    // ================= COUNT UNANSWERED =================

    private int countUnansweredQuestions() {


        int unanswered = 0;


        for (

                Answer answer
                : answers

        ) {


            if (
                    answer == null
            ) {

                unanswered++;

                continue;

            }


            if (

                    answer.getSelectedAnswer()
                            == null

            ) {

                unanswered++;

                continue;

            }


            if (

                    answer.getSelectedAnswer()
                            .trim()
                            .isEmpty()

            ) {

                unanswered++;

            }

        }


        return unanswered;

    }


    // ================= SUBMIT TO SERVER =================

    private void submitQuizToServer() {


        try {


            // ================= STOP TIMER =================

            if (
                    quizTimer != null
            ) {

                quizTimer.stop();

            }


            // ================= DISABLE BUTTONS =================

            previousButton.setEnabled(
                    false
            );

            nextButton.setEnabled(
                    false
            );

            submitButton.setEnabled(
                    false
            );


            // ================= SUBMIT QUIZ =================

            Result result =

                    service.submitQuiz(

                            userId,

                            quiz.getQuizId(),

                            answers

                    );


            // ================= CHECK RESULT =================

            if (
                    result == null
            ) {


                JOptionPane.showMessageDialog(

                        this,

                        "Quiz submitted but Result cannot be generated.",

                        "Result Error",

                        JOptionPane.ERROR_MESSAGE

                );


                submitButton.setEnabled(
                        true
                );


                return;

            }


            // ================= SHOW RESULT =================

            JOptionPane.showMessageDialog(

                    this,

                    "QUIZ RESULT\n\n"

                            + "Score: "
                            + String.format(
                                    "%.2f",
                                    result.getScore()
                            )
                            + "%\n\n"

                            + "Correct Answers: "
                            + result.getCorrect()
                            + "\n"

                            + "Wrong Answers: "
                            + result.getWrong()
                            + "\n"

                            + "Total Questions: "
                            + result.getTotal(),

                    "Quiz Result",

                    JOptionPane.INFORMATION_MESSAGE

            );


            // ================= CLOSE QUIZ =================

            dispose();

        }


        catch (Exception e) {


            e.printStackTrace();


            JOptionPane.showMessageDialog(

                    this,

                    "Cannot submit quiz.\n\n"
                            + e.getMessage(),

                    "Error",

                    JOptionPane.ERROR_MESSAGE

            );


            previousButton.setEnabled(
                    true
            );


            nextButton.setEnabled(
                    true
            );


            submitButton.setEnabled(
                    true
            );

        }

    }


    // ================= CLOSE WINDOW =================

    @Override

    public void dispose() {


        if (
                quizTimer != null
        ) {

            quizTimer.stop();

        }


        super.dispose();

    }

}