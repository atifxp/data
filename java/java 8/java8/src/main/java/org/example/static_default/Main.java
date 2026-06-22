package org.example.static_default;

public class Main {
    public static void main(String[] args) {
        Vehicle bike= new Bike();
        bike.fly();

        Vehicle flyingcar= new FlyingCar();
        flyingcar.fly();
        flyingcar.isFast();

    }
}

