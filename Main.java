package src.sim;

import java.awt.*;
import java.util.*;

import src.MouseMove;
import src.Settings;
import src.window.AddFrame;
import src.window.Frame;
import src.window.SensorFrame;

public class Main {
    public static ArrayList<ChargeSource> charges = new ArrayList<>();
    public static Frame mainFrame = new Frame(Settings.xSize, Settings.ySize);
    public static SensorFrame sFrame = new SensorFrame();
    public static AddFrame aFrame = new AddFrame();

    public static void main(String[] args) {

        //demo charges
        double x1 = -4;
        double y1 = -6;

        double x2 = 4;
        double y2 = -6;

        double x3 = 0;
        double y3 = 0;

        charges.add(new ChargeSource(x1, y1, 1));
        charges.add(new ChargeSource(x2, y2, 1));
        charges.add(new ChargeSource(x3, y3, -1));
    }

    public static void addCharge(double[] s) {
        //update settings
        Settings.addValue = Double.parseDouble(aFrame.charge.getText());
        Settings.len = Double.parseDouble(aFrame.len.getText());
        Settings.startAngle = Double.parseDouble(aFrame.startAngle.getText());
        Settings.arcAngle = Double.parseDouble(aFrame.arcAngle.getText());
        Settings.radius = Double.parseDouble(aFrame.radius.getText());

        //create charge
        ChargeSource c = new ChargeSource(0, 0, 0);

        if (Settings.addMode == 0) {
            c = new ChargeSource(s[0], s[1], Settings.addValue);
        }
        if (Settings.addMode == 1) {
            c = new ChargeSource(s[0], s[1], Settings.addValue, Settings.len);
        }
        if (Settings.addMode == 2) {
            c = new ChargeSource(s[0], s[1], Settings.addValue, Settings.startAngle, Settings.arcAngle, Settings.radius);
        }

        if (Settings.adding) { charges.add(c); }
    }

    public static void update() {
        // ----- resizing window ----- //

        //allow resizing
        mainFrame.setResizable(Settings.resizable);

        //update window size
        Settings.xSize = mainFrame.getWidth();
        Settings.ySize = mainFrame.getHeight();

        //set new panel size on window resize
        Frame.panel.setSize(new Dimension(Settings.xSize, Settings.ySize));
    
        // ----- sensor window ----- //

        //show/hide sensors miniframe
        sFrame.setVisible(Settings.showSensors);

        //update window text
        sFrame.info.setText("<html>Field Strength: " + Math.abs(ChargeSource.getEField(MouseMove.getMousePos())[0]) + "<br>" +
                            "Potential Difference: " + ChargeSource.getPotential(MouseMove.getMousePos()) + "<br>" +
                            "X: " + MouseMove.getMousePos()[0] + " Y: " + MouseMove.getMousePos()[1] + "</html>");

        // ----- addition settings window ----- //

        //reset settings
        aFrame.len.setEditable(false);
        aFrame.startAngle.setEditable(false);
        aFrame.arcAngle.setEditable(false);
        aFrame.radius.setEditable(false);
        
        //allow specific settings
        if (Settings.addMode == 1) {
            aFrame.len.setEditable(true);
        }

        if (Settings.addMode == 2) {
            aFrame.startAngle.setEditable(true);
            aFrame.arcAngle.setEditable(true);
            aFrame.radius.setEditable(true);
        }

        aFrame.mousePos.setText("<html>-- Position --<br>" +
                                "X: " + MouseMove.getMousePos()[0] + "<br>" +
                                "Y: " + MouseMove.getMousePos()[1] + "</html>");

        //show/hide settings miniframe
        aFrame.setVisible(Settings.adding);

        // ----- repaint panel ----- //
        
        if (Settings.resizable || Settings.adding) {
            Frame.panel.repaint();
        }
    }
}