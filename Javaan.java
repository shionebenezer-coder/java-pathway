import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

class Vehicle {
    // We will override this in our GUI logic
    void startEngine(JLabel statusLabel) {
        statusLabel.setText("Engine status: Unknown");
    }

    void showTime(JLabel timeLabel) {
        LocalTime myObj = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        timeLabel.setText("Current time: " + myObj.format(formatter));
    }
}

public class Javaan {
    public static void main(String[] args) {
        // Create the frame (the window)
        JFrame frame = new JFrame("Vehicle Control System");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 1, 10, 10));

        // UI Components
        JLabel statusLabel = new JLabel("Engine is off", SwingConstants.CENTER);
        JLabel timeLabel = new JLabel("Time: --:--:--", SwingConstants.CENTER);
        JButton startButton = new JButton("Start Toyota Engine");
        JButton timeButton = new JButton("Refresh Time");

        // Creating the anonymous class for the Toyota logic
        Vehicle myToyota = new Vehicle() {
            @Override
            void startEngine(JLabel label) {
                label.setText("Toyota engine starts quietly.");
                label.setForeground(new Color(34, 139, 34)); // Forest Green
            }
        };

        // Button Action: Start Engine
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                myToyota.startEngine(statusLabel);
            }
        });

        // Button Action: Show Time
        timeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                myToyota.showTime(timeLabel);
            }
        });

        // Add components to frame
        frame.add(statusLabel);
        frame.add(timeLabel);
        frame.add(startButton);
        frame.add(timeButton);

        // Center and show the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}