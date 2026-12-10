import controller.CarController;
import model.Saab95;
import model.Volvo240;
import view.CarView;

void main() {
    // Instance of this class

    CarController cc = new CarController();
    CarView view = new CarView("CarSim 2.0", cc);
    
    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();
    
    volvo.setPosition(0, 0);
    saab.setPosition(100, 100);
    
    cc.addCar(volvo);
    cc.addCar(saab);

    cc.startTimer();
}