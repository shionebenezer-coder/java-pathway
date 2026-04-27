import javax.swing.JFrame;
import javax.swing.JTextArea;
import java.awt.Font;

public class Myclass {
    public static void main(String[] args) {
        String message = "My First Java Program\n" +
                         "The Product is " + (90*8) + "\n" +
                         "The Difference is " + (100-30) + "\n" +
                         "The Sum is " + (50+100) + "\n" +
                         "The Quotient is " + (2500/50) + "\n" +
                         "The Modulus is " + (27%5); // Modulus is the reminder after division
        
        JFrame frame = new JFrame("My First Java GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600); // Explicitly setting a higher resolution/dimensions
        
        JTextArea textArea = new JTextArea(message);
        textArea.setFont(new Font("Algerian", Font.PLAIN, 32)); // Significant font increase for the new resolution
        textArea.setEditable(false);
        textArea.setMargin(new java.awt.Insets(30, 30, 30, 30));
        textArea.setBackground(new java.awt.Color(240, 240, 240));
        
        frame.add(textArea);
        frame.setLocationRelativeTo(null); // Centers window on the screen
        frame.setVisible(true);
    }
}
