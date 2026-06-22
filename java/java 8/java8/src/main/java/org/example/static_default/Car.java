package org.example.static_default;

public class Car implements Vehicle, MotorVehicle{
    @Override
    public void drive() {

    }

    @Override
    public int doors() {
        return 0;
    }

    @Override
    public void engine() {

    }

    @Override
    public void isFast(){
        Vehicle.super.isFast();
    }
}
