package src.window;

import java.awt.*;
import javax.swing.*;

import src.Settings;
import src.Type;
import src.sim.ChargeSource;

public class Panel extends JPanel {
    public Panel() {
        //set panel size
        this.setPreferredSize(new Dimension(Settings.xSize, Settings.ySize));
    }

    public void paint(Graphics g) {
        //update size
        this.setPreferredSize(new Dimension(Settings.xSize, Settings.ySize));

        //convert to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        //set brush
        g2d.setColor(Color.darkGray);
        g2d.setStroke( new BasicStroke(4) );
        
        //draw grid
        if (Settings.showGrid) {
            //major grid lines
            g2d.setStroke( new BasicStroke(3) );
            g2d.drawLine(Settings.xSize/2, 0, Settings.xSize/2, Settings.ySize);
            g2d.drawLine(0, Settings.ySize/2, Settings.xSize, Settings.ySize/2);

            //reset brush
            g2d.setColor(Color.darkGray);
            g2d.setStroke( new BasicStroke(1) );

            //minor grid lines
            for (int x = Settings.xSize/2; x < Settings.xSize; x += Settings.scale) {
                g2d.drawLine(x, 0, x, Settings.ySize);
                g2d.drawLine(Settings.xSize-x, 0, Settings.xSize-x, Settings.ySize);
            }
            for (int y = Settings.ySize/2; y < Settings.ySize; y += Settings.scale) {
                g2d.drawLine(0, y, Settings.xSize, y);
                g2d.drawLine(0, Settings.ySize-y, Settings.xSize, Settings.ySize-y);
            }
        }

        //set brush
        g2d.setColor(Color.white);
        g2d.setStroke( new BasicStroke(1) );

        //draw efields
        double xM, yM;
        int x2, y2;
        double[] fieldVector;

        if (Settings.showFields) {
            for (int x = (int)((Settings.xSize/2)%Settings.scale); x <= Settings.xSize; x+= Settings.fieldDensity) {
                for (int y = (int)((Settings.ySize/2)%Settings.scale); y <= Settings.ySize; y+= Settings.fieldDensity) {
                    //get position
                    xM = (x - Settings.xSize/2) / Settings.scale;
                    yM = -1 * (y - Settings.ySize/2) / Settings.scale;
                    double s[] = { xM, yM };

                    //get field vector
                    fieldVector = ChargeSource.getEField(s);

                    //draw line
                    x2 = (int)(x + 10 * Math.cos(fieldVector[1]) * fieldVector[0]/Math.abs(fieldVector[0]));
                    y2 = (int)(y - 10 * Math.sin(fieldVector[1]) * fieldVector[0]/Math.abs(fieldVector[0]));

                    if (!Double.isNaN(fieldVector[1]) && fieldVector[0] != 0) {
                        g2d.drawLine(x2, y2, x, y);
                        g2d.fillOval(x2-2, y2-2, 4, 4);
                    }
                }
            }
        }

        //draw charges
        for (ChargeSource c : src.sim.Main.charges) {
            //set color for positives/negatives/neutrals
            if (c.getCharge() > 0) {
                g2d.setColor(Color.red);
            } else if (c.getCharge() < 0) {
                g2d.setColor(Color.blue);
            } else {
                g2d.setColor(Color.gray);
            }

            if (c.t == Type.POINT) {
                g2d.fillOval(c.getX()-4, c.getY()-4, 8, 8);
            }

            if (c.t == Type.LINE) {
                g2d.setStroke(new BasicStroke(5));
                g2d.drawLine((int)(c.getX()+c.getLen()/2), c.getY(), (int)(c.getX()-c.getLen()/2), c.getY());
            }

            if (c.t == Type.ARC) {
                g2d.setStroke(new BasicStroke(5));
                g2d.drawArc((int)(c.getX()-c.getRadius()), (int)(c.getY()-c.getRadius()), (int)(2*c.getRadius()), (int)(2*c.getRadius()), 
                            (int)Math.toDegrees(c.getAngle(0)), (int)Math.toDegrees(c.getAngle(1)));
            }
        }
    }
}