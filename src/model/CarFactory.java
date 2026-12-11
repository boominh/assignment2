package model;

import java.util.Random;


public class CarFactory {
    private static double spawnX = 150;
    private static double spawnY = 150;

    public static Car createSaab95() {
        Saab95 saab =  new Saab95();
        setSpawnPos(saab);
        
        return saab;
    }

    public static Car createVolvo240() {
        Volvo240 volvo = new Volvo240();
        setSpawnPos(volvo);

        return volvo;
    }

    public static Car createRandomCar() {
        Random random = new Random();

        if (random.nextBoolean())
            return createSaab95();
        else
            return createVolvo240();
    }

    private static void setSpawnPos(Car car) {
        car.setPosition(spawnX, spawnY);
    }
}
