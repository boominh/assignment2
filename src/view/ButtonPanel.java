package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;

import controller.CarController;

public class ButtonPanel {
    private static int X = ViewConstants.getWindowWidth();

    JPanel controlPanel = new JPanel();
    JPanel gasPanel = new JPanel();
    JSpinner gasSpinner;
    int gasAmount = 50;
    int brakeAmount = 50;
    JLabel gasLabel = new JLabel("Amount of gas");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");
    JButton addCarButton = new JButton("Add Car");
    JButton removeCarButton = new JButton("Remove Car");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");
    
    public ButtonPanel(CarController carC) {
        initComponents(carC);
    }

    private void initComponents(CarController carC) {
        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
                gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);
        
        controlPanel.setLayout(new GridLayout(2,5));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.setPreferredSize(new Dimension((X), 200));
        controlPanel.setBackground(Color.CYAN);
        
        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X/5-15,200));

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X/5-15,200));

        controlPanel.add(startButton, 6);
        controlPanel.add(stopButton, 7);
        controlPanel.add(addCarButton, 8);
        controlPanel.add(removeCarButton, 9);

        gasButton.addActionListener(e -> {
            carC.gas(gasAmount);
        });
        brakeButton.addActionListener(e -> {
            carC.brake(brakeAmount);
        });
        leftButton.addActionListener(e -> {
            carC.turnLeft();
        });
        rightButton.addActionListener(e -> {
            carC.turnRight();
        });
        turboOnButton.addActionListener(e -> {
            carC.turboOn();
        });
        turboOffButton.addActionListener(e -> {
            carC.turboOff();
        });
        startButton.addActionListener(e -> {
            carC.startEngine();
        });
        stopButton.addActionListener(e -> {
            carC.stopEngine();
        });
        addCarButton.addActionListener(e -> {
            carC.addCar();
        });
        removeCarButton.addActionListener(e -> {
            carC.removeCar();
        });
    }

    public ArrayList<JPanel> getPanels() {
        return new ArrayList<>(Arrays.asList(controlPanel, gasPanel));
    }
}
