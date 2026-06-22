package org.example.static_default;

public class FlyingCar  implements Vehicle{
    @Override
    public void drive() {

    }

    @Override
    public int doors() {
        return 0;
    }

    @Override
    public void fly() {
        System.out.println("Flying");
    }
}
