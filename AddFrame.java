package src.window;

import java.awt.*;
import javax.swing.*;

import src.sim.Main;

public class AddFrame extends JFrame {
    public JPanel panel;
    
    public JLabel chargeLabel = new JLabel("Charge (nC): ");
    public JLabel lenLabel = new JLabel("Lenght (m): ");
    public JLabel startAngleLabel = new JLabel("Start Angle (rad): ");
    public JLabel arcAngleLabel = new JLabel("Arc Angle (rad): ");
    public JLabel radiusLabel = new JLabel("Radius (m): ");
    public JLabel mousePos = new JLabel();
    
    public JTextField charge = new JTextField("1.0", 25);
    public JTextField len = new JTextField("1.0", 25);
    public JTextField startAngle = new JTextField("0.0", 25);
    public JTextField arcAngle = new JTextField(Math.PI/2+"", 25);
    public JTextField radius = new JTextField("1.0", 25);

    public AddFrame() {
        this.setTitle("New Charge Settings");
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        this.setLocationRelativeTo(Main.mainFrame);
        this.setResizable(false);

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 300));
        panel.setBackground(Color.black);

        chargeLabel.setLabelFor(charge);
        lenLabel.setLabelFor(len);
        startAngleLabel.setLabelFor(startAngle);
        arcAngleLabel.setLabelFor(arcAngle);
        radiusLabel.setLabelFor(radius);

        chargeLabel.setForeground(Color.white);
        lenLabel.setForeground(Color.white);
        startAngleLabel.setForeground(Color.white);
        arcAngleLabel.setForeground(Color.white);
        radiusLabel.setForeground(Color.white);
        mousePos.setForeground(Color.white);

        panel.add(chargeLabel);
        panel.add(charge);
        panel.add(lenLabel);
        panel.add(len);
        panel.add(startAngleLabel);
        panel.add(startAngle);
        panel.add(arcAngleLabel);
        panel.add(arcAngle);
        panel.add(radiusLabel);
        panel.add(radius);
        panel.add(mousePos);

        this.add(panel);

        this.pack();
    }
}
