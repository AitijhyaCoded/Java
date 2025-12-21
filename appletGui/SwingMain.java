import java.awt.FlowLayout;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;

class SwingGUI implements ActionListener {
    JLabel label;
    SwingGUI() {
        // Create frame
        JFrame frame = new JFrame("Date Time Display");
        frame.setSize(350, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout()); // using absolute layout for simplicity

        // Create label
        label = new JLabel("Click the button to show date & time");

        // Create button
        JButton button = new JButton("Show Date & Time");

        // Add action listener
        button.addActionListener(this);

        // Add components
        frame.add(label);
        frame.add(button);

        // Show frame
        frame.setVisible(true);   
    }

    public void actionPerformed(ActionEvent e) {
        Date d = new Date();
        label.setText("Current: " + d.toString());
    }
}

public class SwingMain {
    public static void main(String[] args) {
        new SwingGUI();
    }
}
