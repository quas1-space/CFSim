package src.window;

import java.awt.*;
import javax.swing.*;

import src.sim.Main;

public class SensorFrame extends JFrame {
    public JPanel panel;

    //labels for 
    public JLabel info = new JLabel();

    public SensorFrame() {
        this.setTitle("Sensors");
        this.setAlwaysOnTop(true);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        this.setLocationRelativeTo(Main.mainFrame);
        this.setResizable(false);

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(400, 75));
        panel.setBackground(Color.black);

        info.setForeground(Color.white);

        panel.add(info);

        this.add(panel);

        this.pack();
    }
}
