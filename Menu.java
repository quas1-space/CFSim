package src.window;

import java.awt.event.ActionEvent;
import javax.swing.*;

import src.Settings;
import src.sim.Main;

public class Menu {
    //variables for menus
    public JMenuBar menubar;

    private JMenu simMenu, tools;

    private JMenuItem grid, fields, addPoint, addLine, addArc, clear, sensors, resize;

    public Menu() {
        //menu bar
        menubar = new JMenuBar();

        //menus
        simMenu = new JMenu("Simulation");
        tools  = new JMenu("Tools");

        grid = new JCheckBoxMenuItem(new AbstractAction("Show Grid") {
            public void actionPerformed(ActionEvent e) {
                Settings.showGrid = !Settings.showGrid;
                Main.update();
            }
        });

        resize = new JCheckBoxMenuItem(new AbstractAction("Resizeable Window") {
            public void actionPerformed(ActionEvent e) {
                Settings.resizable = !Settings.resizable;
                Main.update();
            }
        });

        fields = new JCheckBoxMenuItem(new AbstractAction("Show Fields") {
            public void actionPerformed(ActionEvent e) {
                Settings.showFields = !Settings.showFields;
                Main.update();
            }
        });

        addPoint = new JRadioButtonMenuItem(new AbstractAction("Add Point Charges") {
            public void actionPerformed(ActionEvent e) {
                addLine.setSelected(false);
                addArc.setSelected(false);

                Settings.adding = addPoint.isSelected();
                Settings.addMode = 0;
                Main.update();
            }
        });
        
        addLine = new JRadioButtonMenuItem(new AbstractAction("Add Charged Lines") {
            public void actionPerformed(ActionEvent e) {
                addPoint.setSelected(false);
                addArc.setSelected(false);
                
                Settings.adding = addLine.isSelected();
                Settings.addMode = 1;
                Main.update();
            }
        });

        addArc = new JRadioButtonMenuItem(new AbstractAction("Add Charged Arcs") {
            public void actionPerformed(ActionEvent e) {
                addPoint.setSelected(false);
                addLine.setSelected(false);

                Settings.adding = addArc.isSelected();
                Settings.addMode = 2;
                Main.update();
            }
        });

        clear = new JMenuItem(new AbstractAction("Clear Charges") {
            public void actionPerformed(ActionEvent e) {
                Main.charges.clear();
                Main.update();
            }
        });

        sensors = new JCheckBoxMenuItem(new AbstractAction("Show Sensors") {
            public void actionPerformed(ActionEvent e) {
                Settings.showSensors = !Settings.showSensors;
                Main.update();
            }
        });

        //sim menu setup
        simMenu.add(fields);

        simMenu.addSeparator();

        simMenu.add(addPoint);
        simMenu.add(addLine);
        simMenu.add(addArc);
        simMenu.add(clear);

        //tools menu setup
        tools.add(grid);
        tools.add(resize);

        tools.addSeparator();

        tools.add(sensors);

        //add menus to menubar
        menubar.add(simMenu);
        menubar.add(tools);
    }
}
