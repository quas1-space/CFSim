package src;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import src.sim.Main;

public class MouseMove implements MouseMotionListener {
    public static int mouseMoveX, mouseMoveY;

    public static double[] getMousePos() {
        double[] pos = new double[2];

        pos[0] = (mouseMoveX - Settings.xSize/2) / Settings.scale;
        pos[1] = -1 * (mouseMoveY - Settings.ySize/2) / Settings.scale;

        return pos;
    }

    @Override
    public void mouseDragged(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseMoveX = e.getX();
        mouseMoveY = e.getY();

        Main.update();
    }
    
}
