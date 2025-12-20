package demo;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class PracticeGUI implements ActionListener {
        JFrame f = new JFrame("Addition");
        JLabel l1 = new JLabel("First No.:");
        JLabel l2 = new JLabel("Second No.:");
        JTextField t1 = new JTextField(10);
        JTextField t2 = new JTextField(10);  
        JTextField t3 = new JTextField(10);   
        JButton b = new JButton("ADD"); 

    public PracticeGUI() {
        f.setSize(800, 400);
        f.setLayout(new FlowLayout());
        b.addActionListener(this);
        f.setVisible(true);
        f.add(l1); f.add(t1);
        f.add(l2); f.add(t2);
        f.add(b); f.add(t3);
        f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e){
        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        int result = a + b;
        t3.setText(String.valueOf(result));
    }
    public static void main(String[] args){
        new PracticeGUI();
    }
}
