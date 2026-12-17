import javax.swing.*;
import java.awt.*;

public class TrafficSignal extends JFrame {
    private final JPanel redLight = createLight();
    private final JPanel yellowLight = createLight();
    private final JPanel greenLight = createLight();
    private final JLabel status = new JLabel("", SwingConstants.CENTER);
    private int signal = 0;

    public TrafficSignal() {
        setTitle("Traffic Signal Simulation");
        setSize(300, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 41, 59));

        JPanel lights = new JPanel();
        lights.setBackground(new Color(30, 41, 59));
        lights.setLayout(new GridLayout(3, 1, 12, 12));
        lights.add(redLight);
        lights.add(yellowLight);
        lights.add(greenLight);

        status.setFont(new Font("Segoe UI", Font.BOLD, 22));
        status.setForeground(Color.WHITE);

        add(lights, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        Timer timer = new Timer(2000, e -> changeSignal());
        timer.start();
        updateSignal();
    }

    private JPanel createLight() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(100, 100));
        panel.setBackground(new Color(71, 85, 105));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
        return panel;
    }

    private void changeSignal() {
        signal = (signal + 1) % 3;
        updateSignal();
    }

    private void updateSignal() {
        Color off = new Color(71, 85, 105);
        redLight.setBackground(signal == 0 ? Color.RED : off);
        yellowLight.setBackground(signal == 1 ? Color.YELLOW : off);
        greenLight.setBackground(signal == 2 ? Color.GREEN : off);

        String[] messages = {"STOP", "WAIT", "GO"};
        status.setText(messages[signal]);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficSignal().setVisible(true));
    }
}
