import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class DrawingApp extends JFrame implements ActionListener {

    DrawingPanel panel;

    public DrawingApp() {
        panel = new DrawingPanel();
        JButton rectBtn = new JButton("Rectangle");
        JButton ovalBtn = new JButton("Oval");
        JButton lineBtn = new JButton("Line");
        JButton roundBtn = new JButton("RoundRect");

        JPanel p = new JPanel();
        p.add(rectBtn); p.add(ovalBtn); p.add(lineBtn); p.add(roundBtn);

        rectBtn.addActionListener(this);
        ovalBtn.addActionListener(this);
        lineBtn.addActionListener(this);
        roundBtn.addActionListener(this);

        add(p, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getActionCommand().equals("Rectangle")) {
                String s = JOptionPane.showInputDialog("Enter x,y,w,h");
                panel.addShape(new RectShape(s));
            }
            else if (e.getActionCommand().equals("Oval")) {
                String s = JOptionPane.showInputDialog("Enter x,y,w,h");
                panel.addShape(new OvalShape(s));
            }
            else if (e.getActionCommand().equals("Line")) {
                String s = JOptionPane.showInputDialog("Enter x1,y1,x2,y2");
                panel.addShape(new LineShape(s));
            }
            else if (e.getActionCommand().equals("RoundRect")) {
                String s = JOptionPane.showInputDialog("Enter x,y,w,h");
                panel.addShape(new RoundRectShape(s));
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    public static void main(String[] args) {
        new DrawingApp();
    }
}

/* -------------------------
   OOP: Base + subclasses
--------------------------*/

abstract class MyShape {
    int a, b, c, d; // generic parameters
    MyShape(String s) {
        // split comma-separated input
        String[] p = s.split(",");
        a = Integer.parseInt(p[0].trim());
        b = Integer.parseInt(p[1].trim());
        c = Integer.parseInt(p[2].trim());
        d = Integer.parseInt(p[3].trim());
    }
    abstract void draw(Graphics g);
}

class RectShape extends MyShape {
    RectShape(String s) { super(s); }
    void draw(Graphics g) { g.drawRect(a, b, c, d); }
}

class OvalShape extends MyShape {
    OvalShape(String s) { super(s); }
    void draw(Graphics g) { g.drawOval(a, b, c, d); }
}

class RoundRectShape extends MyShape {
    RoundRectShape(String s) { super(s); }
    void draw(Graphics g) { g.drawRoundRect(a, b, c, d, 20, 20); }
}

class LineShape extends MyShape {
    LineShape(String s) { 
        super("0,0,0,0"); // dummy
        String[] p = s.split(",");
        a = Integer.parseInt(p[0].trim());
        b = Integer.parseInt(p[1].trim());
        c = Integer.parseInt(p[2].trim());
        d = Integer.parseInt(p[3].trim());
    }
    void draw(Graphics g) { g.drawLine(a, b, c, d); }
}

/* -------------------------
   Panel that draws shapes
--------------------------*/

class DrawingPanel extends JPanel {

    java.util.List<MyShape> shapes = new ArrayList<>();

    void addShape(MyShape s) {
        shapes.add(s);
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (MyShape s : shapes)
            s.draw(g);
    }
}
