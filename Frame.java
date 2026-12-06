package src.window;

import java.awt.*;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

import javax.swing.*;

import src.MouseClick;
import src.MouseMove;
import src.Settings;
import src.sim.Main;

public class Frame extends JFrame{
    private int xSize;
    private int ySize;
    public static Panel panel;

    public Frame(int x, int y) {
        //initialize sizes
        xSize = x;
        ySize = y;

        //window settings
        this.setTitle("Charges and Fields Simulation");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(xSize, ySize);
        this.setBackground(Color.black);
        this.setLocationRelativeTo(null);

        //add component listener
        this.addComponentListener(new ComponentListener() {

            @Override
            public void componentResized(ComponentEvent e) { Main.update(); }

            @Override
            public void componentMoved(ComponentEvent e) {}

            @Override
            public void componentShown(ComponentEvent e) {}

            @Override
            public void componentHidden(ComponentEvent e) {}
        });

        //add panel for drawing
        panel = new Panel();
        this.add(panel);

        //mouse click listener
        MouseClick mC = new MouseClick();
        panel.addMouseListener(mC);

        //mouse move listener
        MouseMove mM = new MouseMove();
        panel.addMouseMotionListener(mM);

        //add menus
        Menu menu = new Menu();
        this.setJMenuBar(menu.menubar);

        //pack
        this.setVisible(true);
        this.pack();
    }

    public void update() {
        Settings.xSize = this.getWidth();
        Settings.ySize = this.getHeight();
        
        repaint();
    }
}
