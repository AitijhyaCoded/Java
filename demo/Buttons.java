package demo;
import java.awt.*;
import javax.swing.*;

public class Buttons extends JFrame {
    public Buttons() {
        setTitle("Swing GUI Example");
        setLayout(new FlowLayout());
        add(new JButton("Button 1"));
        add(new JButton("Button 2"));
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Buttons();
    } 
}
