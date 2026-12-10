import javax.swing.JPanel;

import controller.CarController;
import model.Saab95;
import model.Volvo240;
import view.AppWindow;
import view.ButtonPanel;
import view.CarPanel;
import view.ViewConstants;

void main() {
    // Instance of this class

    CarController cc = new CarController();
    ButtonPanel buttonPanel = new ButtonPanel(cc);

    CarPanel carPanel = new CarPanel(ViewConstants.getWindowWidth()
                                    , ViewConstants.getWindowWidth()-240);
    cc.subscribe(carPanel);

    ArrayList<JPanel> panels = buttonPanel.getPanels();
    panels.add(carPanel);

    AppWindow window = new AppWindow("CarSim 3.0", panels);
    
    //CarView view = new CarView("CarSim 2.0", cc);
    
    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    
    volvo.setPosition(0, 0);
    saab.setPosition(100, 100);
    
    cc.addCar(volvo);
    cc.addCar(saab);

    cc.startTimer();
}