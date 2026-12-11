package view;

import view.ViewConstants;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.*;


public class AppWindow extends JFrame {
    private static int X = ViewConstants.getWindowWidth();
    private static int Y = ViewConstants.getWindowHeight();

    private ArrayList<JPanel> panels = new ArrayList<>();

    public AppWindow(String framename, ArrayList<JPanel> panels) {
        IO.println("Panels: " + panels);
        for (JPanel panel : panels)
            this.add(panel);

        initComponents(framename);
    }
    

    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        
        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void addPanel(JPanel panel) {
        panels.add(panel);
    }

    public void removePanel(JPanel panel) {
        panels.remove(panel);
    }
}
