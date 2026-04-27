import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyMaths {
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread to ensure UI thread safety
        SwingUtilities.invokeLater(() -> {
            // Create the main application window
            JFrame frame = new JFrame("Math Operations Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Stop script execution when window is closed
            frame.setSize(300, 300);
            
            // Use a GridLayout: 8 rows, 2 columns, with a 5-pixel space between columns and rows
            frame.setLayout(new GridLayout(8, 2, 5, 5));

            // Create input fields and their descriptors for the user
            JLabel lblVal1 = new JLabel("  Value 1:");
            JTextField txtVal1 = new JTextField();

            JLabel lblVal2 = new JLabel("  Value 2:");
            JTextField txtVal2 = new JTextField();

            // Create the calculation button
            JButton btnCalc = new JButton("Calculate");
            frame.getRootPane().setDefaultButton(btnCalc); // This maps the Enter key to the Calculate button
            
            // Create the output labels that will eventually hold our answers
            JLabel lblProd = new JLabel("  Product: ");
            JLabel lblQuot = new JLabel("  Quotient: ");
            JLabel lblSum = new JLabel("  Sum: ");
            JLabel lblDiff = new JLabel("  Difference: ");

            // Define the action that runs when the button is clicked (or when Enter is pressed)
            btnCalc.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Extract text from text fields and convert them to decimals
                        float x = Float.parseFloat(txtVal1.getText());
                        float y = Float.parseFloat(txtVal2.getText());
                        
                        // Perform calculations and update the output labels
                        lblProd.setText("  Product: " + (x * y));
                        lblQuot.setText("  Quotient: " + (x / y));
                        lblSum.setText("  Sum: " + (x + y));
                        lblDiff.setText("  Difference: " + (x - y));
                    } catch (NumberFormatException ex) {
                        // Catch the error if a user enters a letter instead of a number, and show a popup
                        JOptionPane.showMessageDialog(frame, "Please enter valid numbers.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            // Add all the components to the window's grid in order (left-to-right, then top-to-bottom)
            
            // Row 1
            frame.add(lblVal1);
            frame.add(txtVal1);
            
            // Row 2
            frame.add(lblVal2);
            frame.add(txtVal2);
            
            // Row 3
            frame.add(new JLabel("")); // Empty spacer block to push the button to the right side
            frame.add(btnCalc);
            
            // Row 4
            frame.add(lblProd);
            frame.add(new JLabel("")); // Empty spacer block
            
            // Row 5
            frame.add(lblQuot);
            frame.add(new JLabel("")); // Empty spacer block
            
            // Row 6
            frame.add(lblSum);
            frame.add(new JLabel("")); // Empty spacer block
            
            // Row 7
            frame.add(lblDiff);
            frame.add(new JLabel("")); // Empty spacer block

            // Finalize display properties
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setVisible(true); // Display it to the user
        });
    }
}
