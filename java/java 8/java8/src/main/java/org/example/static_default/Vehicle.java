package org.example.static_default;

public interface Vehicle {
    default void fly(){
        System.out.println("This vehicle cannot fly");
    }
    void drive();
    int doors();

    default void isFast(){
        System.out.println("its slow");
    }

    static void serviceVehicle(){
        System.out.println("Vehicle servicing done");
    }
}
