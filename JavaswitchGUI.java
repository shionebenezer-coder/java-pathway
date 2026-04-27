import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class JavaswitchGUI {

    private static Map<String, java.util.List<String>> activitiesMap = new HashMap<>();

    public static void main(String[] args) {
        // Define activities for each day
        activitiesMap.put("Sunday", Arrays.asList("Church", "Family Lunch", "Relax"));
        activitiesMap.put("Monday", Arrays.asList("Gym", "Work", "Read a Book"));
        activitiesMap.put("Tuesday", Arrays.asList("Sauna", "Team Meeting", "Jogging"));
        activitiesMap.put("Wednesday", Arrays.asList("Movies", "Dinner Out", "Study"));
        activitiesMap.put("Thursday", Arrays.asList("Shopping", "Cooking Class", "Yoga"));
        activitiesMap.put("Friday", Arrays.asList("Drive", "Hangout with Friends", "Concert"));
        activitiesMap.put("Saturday", Arrays.asList("Games", "Picnic", "Sports"));

        // Create the frame
        JFrame frame = new JFrame("Weekly Activities");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.getContentPane().setBackground(Color.BLACK);

        // Dropdown for days
        JComboBox<String> dayDropdown = new JComboBox<>(activitiesMap.keySet().toArray(new String[0]));
        dayDropdown.setBackground(Color.BLACK);
        dayDropdown.setForeground(Color.WHITE);

        // Text area to display activities
        JTextArea activitiesArea = new JTextArea();
        activitiesArea.setEditable(false);
        activitiesArea.setFont(new Font("Arial", Font.PLAIN, 14));
        activitiesArea.setBackground(new Color(43, 43, 43));
        activitiesArea.setForeground(Color.BLACK);

        // Button to show activities
        JButton showButton = new JButton("Show Activities");
        showButton.setBackground(Color.DARK_GRAY);
        showButton.setForeground(Color.WHITE);
        showButton.setFocusPainted(false);

        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedDay = (String) dayDropdown.getSelectedItem();
                java.util.List<String> activities = activitiesMap.get(selectedDay);

                activitiesArea.setText("Activities for " + selectedDay + ":\n");
                for (String activity : activities) {
                    activitiesArea.append("- " + activity + "\n");
                }
            }
        });

        // Layout
        frame.setLayout(new BorderLayout());
        frame.add(dayDropdown, BorderLayout.NORTH);
        frame.add(showButton, BorderLayout.CENTER);
        frame.add(new JScrollPane(activitiesArea), BorderLayout.SOUTH);

        // Make visible
        frame.setVisible(true);
    }
}

