import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuestionManagementFrame extends JFrame {

    private QuizService service;

    private int selectedQuizId = -1;

    private JComboBox<String> quizComboBox;

    private JList<Question> questionList;
    private DefaultListModel<Question> listModel;

    private JTextArea questionField;

    private JTextField optionAField;
    private JTextField optionBField;
    private JTextField optionCField;
    private JTextField optionDField;

    private JComboBox<String> correctAnswerComboBox;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    private static final Color PRIMARY =
            new Color(28, 36, 56);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color TEXT =
            new Color(35, 38, 55);


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public QuestionManagementFrame(
            QuizService service) {

        this(service, -1);
    }


    public QuestionManagementFrame(
            QuizService service,
            int quizId) {

        this.service = service;

        this.selectedQuizId = quizId;

        setTitle("Question Management");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLayout(
                new BorderLayout()
        );


        // =================================================
        // HEADER
        // =================================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                PRIMARY
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        25,
                        15,
                        25
                )
        );


        JLabel title =
                new JLabel(
                        "Question Management"
                );

        title.setForeground(
                Color.WHITE
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );


        header.add(
                title,
                BorderLayout.WEST
        );


        add(
                header,
                BorderLayout.NORTH
        );


        // =================================================
        // MAIN PANEL
        // =================================================

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        mainPanel.setBackground(
                BACKGROUND
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );


        // =================================================
        // LEFT PANEL
        // =================================================

        JPanel leftPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        leftPanel.setBackground(
                Color.WHITE
        );

        leftPanel.setPreferredSize(
                new Dimension(
                        400,
                        500
                )
        );

        leftPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Questions"
                )
        );// ================= QUIZ SELECT =================

        JPanel quizPanel =
                new JPanel(
                        new BorderLayout(
                                5,
                                5
                        )
                );

        quizPanel.setBackground(
                Color.WHITE
        );


        JLabel quizLabel =
                new JLabel(
                        "Select Quiz:"
                );


        quizComboBox =
                new JComboBox<>();


        quizPanel.add(
                quizLabel,
                BorderLayout.WEST
        );

        quizPanel.add(
                quizComboBox,
                BorderLayout.CENTER
        );


        leftPanel.add(
                quizPanel,
                BorderLayout.NORTH
        );


        // ================= QUESTION LIST =================

        listModel =
                new DefaultListModel<>();


        questionList =
                new JList<>(
                        listModel
                );


        questionList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        questionList.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        JScrollPane questionScroll =
                new JScrollPane(
                        questionList
                );


        leftPanel.add(
                questionScroll,
                BorderLayout.CENTER
        );


        mainPanel.add(
                leftPanel,
                BorderLayout.WEST
        );


        // =================================================
        // RIGHT PANEL
        // =================================================

        JPanel formPanel =
                new JPanel();


        formPanel.setBackground(
                Color.WHITE
        );


        formPanel.setLayout(
                new BoxLayout(
                        formPanel,
                        BoxLayout.Y_AXIS
                )
        );


        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Question Details"
                )
        );


        // =================================================
        // QUESTION
        // =================================================

        JLabel questionLabel =
                new JLabel(
                        "Question:"
                );


        questionField =
                new JTextArea(
                        4,
                        30
                );


        questionField.setLineWrap(
                true
        );

        questionField.setWrapStyleWord(
                true
        );


        JScrollPane questionArea =
                new JScrollPane(
                        questionField
                );


        questionArea.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        90
                )
        );


        formPanel.add(questionLabel);

        formPanel.add(
                questionArea
        );

        formPanel.add(
                Box.createVerticalStrut(10)
        );


        // =================================================
        // OPTION A
        // =================================================

        optionAField =
                createTextField(
                        "Option A"
                );

        formPanel.add(
                optionAField
        );

        formPanel.add(
                Box.createVerticalStrut(8)
        );


        // =================================================
        // OPTION B
        // =================================================

        optionBField =
                createTextField(
                        "Option B"
                );

        formPanel.add(
                optionBField
        );

        formPanel.add(
                Box.createVerticalStrut(8)
        );// =================================================
        // OPTION C
        // =================================================

        optionCField =
                createTextField(
                        "Option C"
                );

        formPanel.add(
                optionCField
        );

        formPanel.add(
                Box.createVerticalStrut(8)
        );


        // =================================================
        // OPTION D
        // =================================================

        optionDField =
                createTextField(
                        "Option D"
                );

        formPanel.add(
                optionDField
        );

        formPanel.add(
                Box.createVerticalStrut(10)
        );


        // =================================================
        // CORRECT ANSWER
        // =================================================

        JPanel correctPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                5
                        )
                );

        correctPanel.setBackground(
                Color.WHITE
        );

        correctPanel.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );


        JLabel correctLabel =
                new JLabel(
                        "Correct Answer:"
                );


        correctAnswerComboBox =
                new JComboBox<>(
                        new String[]{
                                "A",
                                "B",
                                "C",
                                "D"
                        }
                );


        correctPanel.add(
                correctLabel,
                BorderLayout.WEST
        );

        correctPanel.add(
                correctAnswerComboBox,
                BorderLayout.CENTER
        );


        formPanel.add(
                correctPanel
        );

        formPanel.add(
                Box.createVerticalStrut(20)
        );


        // =================================================
        // BUTTONS
        // =================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                10,
                                5
                        )
                );

        buttonPanel.setBackground(
                Color.WHITE
        );


        addButton =
                createButton(
                        "ADD"
                );


        updateButton =
                createButton(
                        "UPDATE"
                );


        deleteButton =
                createButton(
                        "DELETE"
                );


        clearButton =
                createButton(
                        "CLEAR"
                );


        buttonPanel.add(
                addButton
        );

        buttonPanel.add(
                updateButton
        );

        buttonPanel.add(
                deleteButton
        );

        buttonPanel.add(
                clearButton
        );


        formPanel.add(
                buttonPanel
        );


        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );


        add(
                mainPanel,
                BorderLayout.CENTER
        );


        // =================================================
        // ACTIONS
        // =================================================

        quizComboBox.addActionListener(
                e -> quizChanged()
        );


        questionList.addListSelectionListener(
                e -> {

                    if (!e.getValueIsAdjusting()) {

                        Question selected =
                                questionList
                                        .getSelectedValue();

                        if (selected != null) {

                            showQuestion(
                                    selected
                            );
                        }
                    }
                }
        );


        addButton.addActionListener(
                e -> addQuestion()
        );


        updateButton.addActionListener(
                e -> updateQuestion()
        );


        deleteButton.addActionListener(
                e -> deleteQuestion()
        );


        clearButton.addActionListener(
                e -> clearForm()
        );


        // =================================================
        // LOAD QUIZZES
        // =================================================

        loadQuizzes();
    }


    // =====================================================
    // CREATE TEXT FIELD
    // =====================================================

    private JTextField createTextField(
            String title) {

        JTextField field =
                new JTextField();

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        field.setBorder(
                BorderFactory.createTitledBorder(
                        title
                )
        );

        return field;
    }


    // =====================================================
    // CREATE BUTTON
    // =====================================================

    private JButton createButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setBackground(
                PRIMARY
        );

        button.setForeground(
                Color.WHITE
        );

        button.setFocusPainted(false);

        return button;
    }


    // =====================================================
    // LOAD QUIZZES
    // =====================================================

    private void loadQuizzes() {

        try {

            List<Quiz> quizzes =
                    service.getQuizzes();


            quizComboBox.removeAllItems();


            if (
                    quizzes == null
                            ||
                    quizzes.isEmpty()
            ) {

                return;
            }


            int indexToSelect = 0;


            for (int i = 0;
                 i < quizzes.size();
                 i++) {

                Quiz quiz =
                        quizzes.get(i);


                quizComboBox.addItem(
                        quiz.getQuizId()
                                + " - "
                                + quiz.getTitle()
                );


                if (
                        quiz.getQuizId()
                                == selectedQuizId
                ) {

                    indexToSelect = i;
                }
            }


            if (
                    quizComboBox.getItemCount()
                            > 0
            ) {

                quizComboBox.setSelectedIndex(
                        indexToSelect
                );

                quizChanged();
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
    }


    // =====================================================
    // QUIZ CHANGED
    // =====================================================

    private void quizChanged() {

        String selected =
                (String)
                        quizComboBox
                                .getSelectedItem();


        if (selected == null) {

            return;
        }


        try {

            selectedQuizId =
                    Integer.parseInt(
                            selected
                                    .split(" - ")[0]
                    );loadQuestions();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =====================================================
    // LOAD QUESTIONS
    // =====================================================

    private void loadQuestions() {

        listModel.clear();


        if (selectedQuizId == -1) {

            return;
        }


        try {

            List<Question> questions =
                    service.getQuestionsByQuiz(
                            selectedQuizId
                    );


            if (questions == null) {

                return;
            }


            for (
                    Question question :
                    questions
            ) {

                listModel.addElement(
                        question
                );
            }


        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Cannot load questions.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =====================================================
    // SHOW QUESTION
    // =====================================================

    private void showQuestion(
            Question question) {

        questionField.setText(
                question.getQuestionText()
        );

        optionAField.setText(
                question.getOptionA()
        );

        optionBField.setText(
                question.getOptionB()
        );

        optionCField.setText(
                question.getOptionC()
        );

        optionDField.setText(
                question.getOptionD()
        );

        correctAnswerComboBox.setSelectedItem(
                question.getCorrectAnswer()
        );
    }


    // =====================================================
    // ADD QUESTION
    // =====================================================

    private void addQuestion() {

        if (selectedQuizId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a quiz first."
            );

            return;
        }


        String questionText =
                questionField
                        .getText()
                        .trim();


        String optionA =
                optionAField
                        .getText()
                        .trim();


        String optionB =
                optionBField
                        .getText()
                        .trim();


        String optionC =
                optionCField
                        .getText()
                        .trim();


        String optionD =
                optionDField
                        .getText()
                        .trim();


        String correctAnswer =
                (String)
                        correctAnswerComboBox
                                .getSelectedItem();


        if (
                questionText.isEmpty()
                        ||
                optionA.isEmpty()
                        ||
                optionB.isEmpty()
                        ||
                optionC.isEmpty()
                        ||
                optionD.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }


        try {

            Question question =
                    new Question(
                            0,
                            selectedQuizId,
                            questionText,
                            optionA,
                            optionB,
                            optionC,
                            optionD,
                            correctAnswer
                    );


            boolean success =
                    service.addQuestion(
                            question
                    );


            if (success) {JOptionPane.showMessageDialog(
                    this,
                    "Question added successfully!"
            );

            clearForm();

            loadQuestions();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add question.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }


    }  catch (Exception e) {
        e.printStackTrace();

        JOptionPane.showMessageDialog(
            this,
            "Cannot add question:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}


// =====================================================
// UPDATE QUESTION
// =====================================================

private void updateQuestion() {

    Question oldQuestion =
            questionList.getSelectedValue();


    if (oldQuestion == null) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a question."
        );

        return;
    }


    String questionText =
            questionField
                    .getText()
                    .trim();


    String optionA =
            optionAField
                    .getText()
                    .trim();


    String optionB =
            optionBField
                    .getText()
                    .trim();


    String optionC =
            optionCField
                    .getText()
                    .trim();


    String optionD =
            optionDField
                    .getText()
                    .trim();


    String correctAnswer =
            (String)
                    correctAnswerComboBox
                            .getSelectedItem();


    if (
            questionText.isEmpty()
                    ||
            optionA.isEmpty()
                    ||
            optionB.isEmpty()
                    ||
            optionC.isEmpty()
                    ||
            optionD.isEmpty()
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill all fields."
        );

        return;
    }


    try {

        Question question =
                new Question(
                        oldQuestion.getId(),
                        selectedQuizId,
                        questionText,
                        optionA,
                        optionB,
                        optionC,
                        optionD,
                        correctAnswer
                );


        boolean success =
                service.updateQuestion(
                        question
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Question updated successfully!"
            );

            clearForm();

            loadQuestions();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update question.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }


    } catch (Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Cannot update question.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}


// =====================================================
// DELETE QUESTION
// =====================================================

private void deleteQuestion() {

    Question question =questionList.getSelectedValue();


    if (question == null) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a question."
        );

        return;
    }


    int confirm =
            JOptionPane.showConfirmDialog(
                    this,
                    "Delete this question?",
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
                service.deleteQuestion(
                        question.getId()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Question deleted successfully!"
            );

            clearForm();

            loadQuestions();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete question.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }


    } catch (Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Cannot delete question.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}


// =====================================================
// CLEAR FORM
// =====================================================

private void clearForm() {

    

    questionField.setText("");

    optionAField.setText("");

    optionBField.setText("");

    optionCField.setText("");

    optionDField.setText("");

    correctAnswerComboBox.setSelectedIndex(0);
    questionList.setSelectedIndex(-1);
}
}