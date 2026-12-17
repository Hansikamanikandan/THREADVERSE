import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock extends JFrame {
    private final JLabel clockLabel;
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("hh:mm:ss a");

    public DigitalClock() {
        setTitle("Digital Clock");
        setSize(420, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15, 23, 42));

        clockLabel = new JLabel("", SwingConstants.CENTER);
        clockLabel.setFont(new Font("Consolas", Font.BOLD, 42));
        clockLabel.setForeground(new Color(34, 211, 238));

        JLabel title = new JLabel("LIVE DIGITAL CLOCK", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(Color.WHITE);

        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(clockLabel, BorderLayout.CENTER);

        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
        updateTime();
    }

    private void updateTime() {
        clockLabel.setText(LocalTime.now().format(formatter));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DigitalClock().setVisible(true));
    }
}
