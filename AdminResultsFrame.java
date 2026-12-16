import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminResultsFrame extends JFrame {

    private QuizService service;
    private DefaultTableModel tableModel;
    private JTable table;

    private static final Color PRIMARY =
            new Color(28, 36, 56);

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    public AdminResultsFrame(QuizService service) {

        this.service = service;

        setTitle("Admin - Quiz Results");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLayout(new BorderLayout());


        // ================= HEADER =================

        JPanel header = new JPanel(
                new BorderLayout()
        );

        header.setBackground(
                PRIMARY
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );


        JLabel title =
                new JLabel("Quiz Results");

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


        JButton refreshButton =
                new JButton("REFRESH");

        refreshButton.setBackground(
                Color.WHITE
        );

        refreshButton.setForeground(
                PRIMARY
        );

        refreshButton.setFocusPainted(false);


        header.add(
                title,
                BorderLayout.WEST
        );

        header.add(
                refreshButton,
                BorderLayout.EAST
        );


        add(
                header,
                BorderLayout.NORTH
        );


        // ================= TABLE =================

        String[] columns = {
                "No.",
                "Total Questions",
                "Correct",
                "Wrong",
                "Score"
        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        table =
                new JTable(tableModel);

        table.setRowHeight(35);

        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        table.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                14
                        )
                );


        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );


        add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ================= REFRESH =================

        refreshButton.addActionListener(
                e -> loadResults()
        );


        loadResults();
    }


    // =====================================================
    // LOAD ALL RESULTS
    // =====================================================

    private void loadResults() {

        tableModel.setRowCount(0);


        try {

            List<Result> results =
                    service.getAllResults();


            if (
                    results == null||
                    results.isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "No quiz results available."
                );

                return;
            }


            int no = 1;


            for (Result result : results) {

                Object[] row = {

                        no++,

                        result.getTotal(),

                        result.getCorrect(),

                        result.getWrong(),

                        result.getScore() + "%"
                };


                tableModel.addRow(row);
            }


        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Cannot load quiz results.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}