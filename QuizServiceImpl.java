import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;


public class QuizServiceImpl
        extends UnicastRemoteObject
        implements QuizService {

    public QuizServiceImpl() throws RemoteException {
        super();
    }


    // =====================================================
    // USER LOGIN
    // =====================================================

    @Override
    public boolean login(
            String username,
            String password)
            throws RemoteException {

        String sql =
                "SELECT id FROM users " +
                "WHERE username = ? AND password = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, username.trim());
            ps.setString(2, password);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =====================================================
    // REGISTER
    // =====================================================

    @Override
    public boolean register(
            String username,
            String password)
            throws RemoteException {

        String checkSql =
                "SELECT id FROM users " +
                "WHERE username = ?";

        String insertSql =
                "INSERT INTO users " +
                "(username, password) " +
                "VALUES (?, ?)";

        try (
                Connection con =
                        DatabaseConnection.getConnection()
        ) {

            // Check username
            try (
                    PreparedStatement checkPs =
                            con.prepareStatement(checkSql)
            ) {

                checkPs.setString(
                        1,
                        username.trim()
                );

                try (
                        ResultSet rs =
                                checkPs.executeQuery()
                ) {

                    if (rs.next()) {
                        return false;
                    }
                }
            }


            // Insert new user
            try (
                    PreparedStatement insertPs =
                            con.prepareStatement(insertSql)
            ) {

                insertPs.setString(
                        1,
                        username.trim()
                );

                insertPs.setString(
                        2,
                        password
                );

                return insertPs.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =====================================================
    // GET ALL QUIZZES
    // =====================================================

    @Override
    public List<Quiz> getQuizzes()
            throws RemoteException {

        List<Quiz> quizzes =
                new ArrayList<Quiz>();

        String sql =
                "SELECT * FROM quizzes";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                Quiz quiz =
                        new Quiz(
                                rs.getInt("id"),

                                rs.getString("subject"),

                                rs.getString("title"),

                                rs.getDate("start_date")
                                        .toLocalDate(),

                                rs.getTime("start_time")
                                        .toLocalTime(),

                                rs.getDate("end_date")
                                        .toLocalDate(),

                                rs.getTime("end_time")
                                        .toLocalTime(),

                                rs.getInt("duration")
                        );

                quizzes.add(quiz);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return quizzes;
    }


    // =====================================================
    // GET QUESTIONS
    // =====================================================

    @Override
    public List<Question> getQuestionsByQuiz(
            int quizId)
            throws RemoteException {

        List<Question> questions =
                new ArrayList<Question>();

        String sql =
                "SELECT * FROM questions " +
                "WHERE quiz_id = ? " +
                "ORDER BY id " ;
           

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, quizId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                while (rs.next()) {

                    Question question =
                            new Question(
                                    rs.getInt("id"),

                                    rs.getInt("quiz_id"),

                                    rs.getString(
                                            "question_text"
                                    ),

                                    rs.getString(
                                            "option_a"
                                    ),

                                    rs.getString(
                                            "option_b"
                                    ),

                                    rs.getString(
                                            "option_c"
                                    ),

                                    rs.getString(
                                            "option_d"
                                    ),

                                    rs.getString(
                                            "correct_answer"
                                    )
                            );

                    questions.add(question);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return questions;
    }


    // =====================================================
    // SUBMIT QUIZ
    // =====================================================

    @Override
    public Result submitQuiz(
            int userId,
            int quizId,
            List<Answer> answers)
            throws RemoteException {

        int total = answers.size();
        int correct = 0;

        String sql =
                "SELECT correct_answer " +
                "FROM questions " +
                "WHERE id = ? AND quiz_id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            for (Answer answer : answers) {

                if (answer == null) {
                    continue;
                }

                ps.setInt(
                        1,
                        answer.getQuestionId()
                );

                ps.setInt(
                        2,
                        quizId
                );

                try (
                        ResultSet rs =
                                ps.executeQuery()
                ) {

                    if (rs.next()) {

                        String correctAnswer =
                                rs.getString(
                                        "correct_answer"
                                );

                        String userAnswer =
                                answer.getSelectedAnswer();

                        if (
                                correctAnswer != null
                                &&
                                userAnswer != null
                                &&
                                correctAnswer
                                        .trim()
                                        .equalsIgnoreCase(
                                                userAnswer.trim()
                                        )
                        ) {

                            correct++;
                        }
                    }
                }
            }


            int wrong =
                    total - correct;

            double score =
                    total > 0
                            ?
                            (correct * 100.0) / total
                            :
                            0.0;


            // SAVE RESULT

            String insertSql =
                    "INSERT INTO results " +
                    "(user_id, quiz_id, score, total_questions) " +
                    "VALUES (?, ?, ?, ?)";

            try (
                    PreparedStatement insertPs =
                            con.prepareStatement(insertSql)
            ) {

                insertPs.setInt(
                        1,
                        userId
                );

                insertPs.setInt(
                        2,
                        quizId
                );

                insertPs.setDouble(
                        3,
                        score
                );

                insertPs.setInt(
                        4,
                        total
                );

                insertPs.executeUpdate();
            }


            return new Result(
                    total,
                    correct,
                    wrong,
                    score
            );

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot submit quiz",
                    e
            );
        }
    }


    // =====================================================
    // GET RESULTS
    // =====================================================

    @Override
    public List<Result> getResults(
            int userId)
            throws RemoteException {

        List<Result> results =
                new ArrayList<Result>();

        String sql =
                "SELECT score, total_questions " +
                "FROM results " +
                "WHERE user_id = ? " +
                "ORDER BY id DESC";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                while (rs.next()) {

                    int total =
                            rs.getInt(
                                    "total_questions"
                            );

                    double score =
                            rs.getDouble(
                                    "score"
                            );

                    int correct =
                            (int) Math.round(
                                    (score * total) / 100.0
                            );

                    int wrong =
                            total - correct;

                    results.add(
                            new Result(
                                    total,
                                    correct,
                                    wrong,
                                    score
                            )
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return results;
    }


    // =====================================================
    // TOTAL QUIZZES
    // =====================================================

    @Override
    public int getTotalQuizzes()
            throws RemoteException {

        String sql =
                "SELECT COUNT(*) FROM quizzes";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot get total quizzes",
                    e
            );
        }

        return 0;
    }


    // =====================================================
    // COMPLETED QUIZZES
    // =====================================================

    @Override
    public int getCompletedQuizzes(
            int userId)
            throws RemoteException {

        String sql =
                "SELECT COUNT(DISTINCT quiz_id) " +
                "FROM results " +
                "WHERE user_id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot get completed quizzes",
                    e
            );
        }

        return 0;
    }


    // =====================================================
    // BEST SCORE
    // =====================================================

    @Override
    public double getBestScore(
            int userId)
            throws RemoteException {

        String sql =
                "SELECT MAX(score) " +
                "FROM results " +
                "WHERE user_id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot get best score",
                    e
            );
        }

        return 0.0;
    }


    // =====================================================
    // GET USER ID
    // =====================================================

    @Override
    public int getUserId(
            String username)
            throws RemoteException {

        String sql =
                "SELECT id FROM users " +
                "WHERE username = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    username
            );

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getInt("id");
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot get user ID",
                    e
            );
        }

        return -1;
    }


    // =====================================================
    // ADMIN LOGIN
    // =====================================================

    @Override
    public boolean adminLogin(
            String username,
            String password)
            throws RemoteException {

        if (
                !"admin".equalsIgnoreCase(username)
                ||
                !"1234".equals(password)
        ) {

            System.out.println(
                    "ADMIN LOGIN FAILED: "
                            + username
            );

            return false;
        }

        System.out.println(
                "ADMIN LOGIN SUCCESS: "
                        + username
        );

        return true;
    }


    // =====================================================
    // ADD QUIZ
    // =====================================================

    @Override
    public boolean addQuiz(
            Quiz quiz)
            throws RemoteException {

        String sql =
                "INSERT INTO quizzes " +
                "(title, subject, start_date, start_time, " +
                "end_date, end_time, duration) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    quiz.getTitle()
            );

            ps.setString(
                    2,
                    quiz.getSubject()
            );

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            quiz.getStartDate()
                    )
            );

            ps.setTime(
                    4,
                    java.sql.Time.valueOf(
                            quiz.getStartTime()
                    )
            );

            ps.setDate(
                    5,
                    java.sql.Date.valueOf(
                            quiz.getEndDate()
                    )
            );

            ps.setTime(
                    6,
                    java.sql.Time.valueOf(
                            quiz.getEndTime()
                    )
            );

            ps.setInt(
                    7,
                    quiz.getDuration()
            );


            int rows =
                    ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot add quiz: "
                            + e.getMessage(),
                    e
            );
        }
    }


    // =====================================================
    // UPDATE QUIZ
    // =====================================================

    @Override
    public boolean updateQuiz(
            Quiz quiz)
            throws RemoteException {

        String sql =
                "UPDATE quizzes SET " +
                "title = ?, " +
                "subject = ?, " +
                "start_date = ?, " +
                "start_time = ?, " +
                "end_date = ?, " +
                "end_time = ?, " +
                "duration = ? " +
                "WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    quiz.getTitle()
            );

            ps.setString(
                    2,
                    quiz.getSubject()
            );

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            quiz.getStartDate()
                    )
            );

            ps.setTime(
                    4,
                    java.sql.Time.valueOf(
                            quiz.getStartTime()
                    )
            );

            ps.setDate(
                    5,
                    java.sql.Date.valueOf(
                            quiz.getEndDate()
                    )
            );

            ps.setTime(
                    6,
                    java.sql.Time.valueOf(
                            quiz.getEndTime()
                    )
            );

            ps.setInt(
                    7,
                    quiz.getDuration()
            );

            ps.setInt(
                    8,
                    quiz.getQuizId()
            );


            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot update quiz: "
                            + e.getMessage(),
                    e
            );
        }
    }


    // =====================================================
    // DELETE QUIZ
    // =====================================================

    @Override
    public boolean deleteQuiz(
            int quizId)
            throws RemoteException {

        String deleteQuestions =
                "DELETE FROM questions " +
                "WHERE quiz_id = ?";

        String deleteQuiz =
                "DELETE FROM quizzes " +
                "WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection()
        ) {

            con.setAutoCommit(false);

            try {

                // Delete questions first
                try (
                        PreparedStatement ps =
                                con.prepareStatement(
                                        deleteQuestions
                                )
                ) {

                    ps.setInt(
                            1,
                            quizId
                    );

                    ps.executeUpdate();
                }


                // Delete quiz
                try (
                        PreparedStatement ps =
                                con.prepareStatement(
                                        deleteQuiz
                                )
                ) {

                    ps.setInt(
                            1,
                            quizId
                    );

                    int result =
                            ps.executeUpdate();

                    con.commit();

                    return result > 0;
                }

            } catch (Exception e) {

                con.rollback();

                throw e;
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot delete quiz",
                    e
            );
        }
    }


    // =====================================================
    // ADD QUESTION
    // =====================================================

    @Override
    public boolean addQuestion(
            Question question)
            throws RemoteException {

        String sql =
                "INSERT INTO questions " +
                "(quiz_id, question_text, option_a, " +
                "option_b, option_c, option_d, correct_answer) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    question.getQuizId()
            );

            ps.setString(
                    2,
                    question.getQuestionText()
            );

            ps.setString(
                    3,
                    question.getOptionA()
            );

            ps.setString(
                    4,
                    question.getOptionB()
            );

            ps.setString(
                    5,
                    question.getOptionC()
            );

            ps.setString(
                    6,
                    question.getOptionD()
            );

            ps.setString(
                    7,
                    question.getCorrectAnswer()
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot add question",
                    e
            );
        }
    }


    // =====================================================
    // IMPORT MULTIPLE QUESTIONS
    // =====================================================

    //@Override
    public boolean importQuestions(
            List<Question> questions)
            throws RemoteException {

        if (
                questions == null
                ||
                questions.isEmpty()
        ) {
            return false;
        }

        String sql =
                "INSERT INTO questions " +
                "(quiz_id, question_text, option_a, " +
                "option_b, option_c, option_d, correct_answer) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            con.setAutoCommit(false);

            try {

                for (Question question : questions) {

                    ps.setInt(
                            1,
                            question.getQuizId()
                    );

                    ps.setString(
                            2,
                            question.getQuestionText()
                    );

                    ps.setString(
                            3,
                            question.getOptionA()
                    );

                    ps.setString(
                            4,
                            question.getOptionB()
                    );

                    ps.setString(
                            5,
                            question.getOptionC()
                    );

                    ps.setString(
                            6,
                            question.getOptionD()
                    );

                    ps.setString(
                            7,
                            question.getCorrectAnswer()
                    );

                    ps.addBatch();
                }


                ps.executeBatch();

                con.commit();

                return true;

            } catch (Exception e) {

                con.rollback();

                e.printStackTrace();

                return false;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot import questions",
                    e
            );
        }
    }


    // =====================================================
    // UPDATE QUESTION
    // =====================================================

    @Override
    public boolean updateQuestion(
            Question question)
            throws RemoteException {

        String sql =
                "UPDATE questions SET " +
                "quiz_id = ?, " +
                "question_text = ?, " +
                "option_a = ?, " +
                "option_b = ?, " +
                "option_c = ?, " +
                "option_d = ?, " +
                "correct_answer = ? " +
                "WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    question.getQuizId()
            );

            ps.setString(
                    2,
                    question.getQuestionText()
            );

            ps.setString(
                    3,
                    question.getOptionA()
            );

            ps.setString(
                    4,
                    question.getOptionB()
            );

            ps.setString(
                    5,
                    question.getOptionC()
            );

            ps.setString(
                    6,
                    question.getOptionD()
            );

            ps.setString(
                    7,
                    question.getCorrectAnswer()
            );

            ps.setInt(
                    8,
                    question.getId()
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot update question",
                    e
            );
        }
    }


    // =====================================================
    // DELETE QUESTION
    // =====================================================

    @Override
    public boolean deleteQuestion(
            int questionId)
            throws RemoteException {

        String sql =
                "DELETE FROM questions " +
                "WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    questionId
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot delete question",
                    e
            );
        }
    }


    // =====================================================
    // GET ALL RESULTS
    // =====================================================

    @Override
    public List<Result> getAllResults()
            throws RemoteException {

        List<Result> results =
                new ArrayList<Result>();

        String sql =
                "SELECT score, total_questions " +
                "FROM results " +
                "ORDER BY id DESC";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                int total =
                        rs.getInt(
                                "total_questions"
                        );

                double score =
                        rs.getDouble(
                                "score"
                        );

                int correct =
                        (int) Math.round(
                                (score * total) / 100.0
                        );

                int wrong =
                        total - correct;

                results.add(
                        new Result(
                                total,
                                correct,
                                wrong,
                                score
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RemoteException(
                    "Cannot get all results",
                    e
            );
        }

        return results;
    }


	@Override
	public List<Question> getQuestions(int quizId) throws RemoteException {
		// TODO Auto-generated method stub
		return null;
	}
}
