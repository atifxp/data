package org.example.static_default;

public interface MotorVehicle {
    void engine();
    default void isFast(){
        System.out.println("its slow");
    }
}
