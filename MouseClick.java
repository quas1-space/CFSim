package src;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import src.sim.Main;

public class MouseClick implements MouseListener {
    public static int mouseClickX, mouseClickY;

    public static double[] getMousePos() {
        double[] pos = new double[2];

        pos[0] = (mouseClickX - Settings.xSize/2) / Settings.scale;
        pos[1] = -1 * (mouseClickY - Settings.ySize/2) / Settings.scale;

        return pos;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        mouseClickX = e.getX();
        mouseClickY = e.getY();

        Main.addCharge(getMousePos());

        Main.update();
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

}
