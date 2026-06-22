package org.example;

import org.testng.annotations.Test;

public class TestExample {
    public void openApp(){
        System.out.println("Starting App....");
    }

    @Test(priority = 2)
    public void Login(){
        System.out.println("Login....");
    }

    @Test(priority = 3)
    public void Logout(){
        System.out.println("Logout....");
    }
}
