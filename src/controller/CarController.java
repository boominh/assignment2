package controller;
import javax.swing.*;

import model.Car;
import model.CarFactory;
import model.Saab95;
import service.CarUpdateObserver;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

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
    private int maxCarAmount = 10;

    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<CarUpdateObserver> observers = new ArrayList<>();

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
        if (cars.size() >= maxCarAmount)
            return;
    
        if (car == null)
            car = CarFactory.createRandomCar();

        cars.add(car);
        notifyCarAdded(car);
    }

    public void removeCar(Car car) {
        if (cars.isEmpty())
            return;

        if (car == null) {
            Random random = new Random();            
            car = cars.get(random.nextInt(cars.size()));
        }
        
        cars.remove(car);
        notifyCarRemoved(car);
    }

    public void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    public void brake(int amount) {
       double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOn();
            }
        }
    }

    public void turboOff(){
        for (Car car : cars) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOff();
            }
        }
    }

    public void startEngine(){
        for (Car car : cars) {
            car.startEngine();
        }
    }    

    public void stopEngine(){
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    // -- Observer pattern methods --
    // TODO: debate whether this controller is too thicc ( ⅄ )

    public void subscribe(CarUpdateObserver listener) {
        // Prevents duplicates
        if (observers.contains(listener))
            return;

        observers.add(listener);

        // Adds existing cars
        for (Car car : cars) {
            listener.onDrawableAdded(car);
        }
    }

    public void thumbsDownReportUnsubscribe(CarUpdateObserver listener) {
        observers.remove(listener);
    }

    private void notifyCarMoved() {
        for (CarUpdateObserver listener : observers) {
            listener.onDrawableUpdated();
        }            
    }

    private void notifyCarAdded(Car car) {
        for (CarUpdateObserver listener : observers) {
            listener.onDrawableAdded(car);
        }            
    }
        
    private void notifyCarRemoved(Car car) {
        for (CarUpdateObserver listener : observers) {
            listener.onDrawableRemoved(car);
        }            
    }
}
