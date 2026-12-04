import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<DrawableUpdateListener> listeners = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (Car car : cars)
                car.move(); 

            notifyCarMoved();
        }
    }
    
    public void addCar(Car car) {
        cars.add(car);
        notifyCarAdded(car);
    }

    public void removeCar(Car car) {
        cars.remove(car);
        notifyCarRemoved(car);
    }

    void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    void brake(int amount) {
       double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOn();
            }
        }
    }

    void turboOff(){
        for (Car car : cars) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOff();
            }
        }
    }

    void startEngine(){
        for (Car car : cars) {
            car.startEngine();
        }
    }    

    void stopEngine(){
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    // -- Observer pattern methods --
    // TODO: debate whether this controller is too thicc ( ⅄ )

    public void subscribe(DrawableUpdateListener listener) {
        // Prevents duplicates
        if (listeners.contains(listener))
            return;

        listeners.add(listener);

        // Adds existing cars
        for (Car car : cars) {
            listener.onDrawableAdded(car);
        }
    }

    public void thumbsDownReportUnsubscribe(DrawableUpdateListener listener) {
        listeners.remove(listener);
    }

    private void notifyCarMoved() {
        for (DrawableUpdateListener listener : listeners) {
            listener.onDrawableUpdated();
        }            
    }

    private void notifyCarAdded(Car car) {
        for (DrawableUpdateListener listener : listeners) {
            listener.onDrawableAdded(car);
        }            
    }
        
    private void notifyCarRemoved(Car car) {
        for (DrawableUpdateListener listener : listeners) {
            listener.onDrawableRemoved(car);
        }            
    }
}
