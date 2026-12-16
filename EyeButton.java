import javax.swing.*;
import java.awt.*;

public class EyeButton extends JButton {

    private boolean visible = false;

    public EyeButton(JPasswordField passwordField) {

        setPreferredSize(new Dimension(40, 40));
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addActionListener(e -> {

            visible = !visible;

            if (visible) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('•');
            }

            repaint();
        });
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        g2.setColor(
                new Color(100, 105, 120)
        );

        // eye

        g2.drawArc(
                7,
                9,
                w - 14,
                h - 18,
                0,
                180
        );

        g2.drawArc(
                7,
                15,
                w - 14,
                h - 18,
                180,
                180
        );

        // pupil

        g2.fillOval(
                w / 2 - 4,
                h / 2 - 4,
                8,
                8
        );

        // slash

        if (!visible) {

            g2.drawLine(
                    7,
                    h - 8,
                    w - 7,
                    8
            );
        }

        g2.dispose();
    }
}