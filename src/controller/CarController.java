package controller;

import model.Car;
import model.CarManager;
import model.Saab95;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {

    public void addCar() {
        CarManager.getInstance().addCar();
    }

    public void addCar(Car car) {
        CarManager.getInstance().addCar(car);
    }

    public void removeCar() {
        CarManager.getInstance().removeCar();
    }
    
    public void removeCar(Car car) {
        CarManager.getInstance().removeCar(car); 
    }

    public void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : CarManager.getInstance().getCars()) {
            car.gas(gas);
        }
    }

    public void brake(int amount) {
       double brake = ((double) amount) / 100;
        for (Car car : CarManager.getInstance().getCars()) {
            car.brake(brake);
        }
    }

    public void turnLeft() {
        for (Car car : CarManager.getInstance().getCars()) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : CarManager.getInstance().getCars()) {
            car.turnRight();
        }
    }

    public void turboOn() {
        for (Car car : CarManager.getInstance().getCars()) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOn();
            }
        }
    }

    public void turboOff(){
        for (Car car : CarManager.getInstance().getCars()) {
            if (car instanceof Saab95){
                ((Saab95)car).setTurboOff();
            }
        }
    }

    public void startEngine(){
        for (Car car : CarManager.getInstance().getCars()) {
            car.startEngine();
        }
    }    

    public void stopEngine(){
        for (Car car : CarManager.getInstance().getCars()) {
            car.stopEngine();
        }
    }
}
