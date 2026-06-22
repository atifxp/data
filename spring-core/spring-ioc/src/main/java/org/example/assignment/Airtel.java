package org.example.assignment;

public class Airtel {
    Service service;
    public Airtel(Service service){
        this.service= service;
    }

    public void activateService(){
        service.service();
    }
}
