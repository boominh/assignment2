package model;

import java.util.ArrayList;
import java.util.Random;

import javax.swing.*;

import service.CarUpdateObserver;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarManager {
    private static CarManager theCarManager;
    public static CarManager getInstance() {
        if (theCarManager == null)
            theCarManager = new CarManager();

        return theCarManager;
    }
    
    private int maxCarAmount = 10;
    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<CarUpdateObserver> observers = new ArrayList<>();

    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    public void startTimer() {
        this.timer.start();
    }

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (Car car : cars)
                car.move(); 

            notifyCarMoved();
        }
    }

    public void addCar() {
        Car car = CarFactory.createRandomCar();
        addCar(car);
    }

    public void addCar(Car car) {
        if (cars.size() >= maxCarAmount)
            return;
    
        cars.add(car);
        notifyCarAdded(car);
    }

    public void removeCar() {
        Random random = new Random();            
        Car car = cars.get(random.nextInt(cars.size()));
        removeCar(car);
    }

    public void removeCar(Car car) {
        if (cars.isEmpty())
            return;
    
        cars.remove(car);
        notifyCarRemoved(car);
    }

    public ArrayList<Car> getCars(){
        return cars;
    }

    // -- Observer pattern methods --
    public void subscribe(CarUpdateObserver observer) {
        // Prevents duplicates
        if (observers.contains(observer))
            return;

        observers.add(observer);

        // Adds existing cars
        for (Car car : cars) {
            observer.onDrawableAdded(car);
        }
    }

    public void thumbsDownReportUnsubscribe(CarUpdateObserver observer) {
        observers.remove(observer);
    }

    private void notifyCarMoved() {
        for (CarUpdateObserver observer : observers) {
            observer.onDrawableUpdated();
        }            
    }

    private void notifyCarAdded(Car car) {
        for (CarUpdateObserver observer : observers) {
            observer.onDrawableAdded(car);
        }            
    }
        
    private void notifyCarRemoved(Car car) {
        for (CarUpdateObserver observer : observers) {
            observer.onDrawableRemoved(car);
        }            
    }
}
