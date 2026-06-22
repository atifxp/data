package org.example.dependancy;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsExample {
    @Test
    public void login(){
        Assert.assertTrue(true);
    }
    @Test(dependsOnMethods = {"login"})
    public void verifyUser(){
        Assert.assertTrue(false);
    }
    @Test(dependsOnMethods = {"login","verifyUser"})
    public void dashboard(){
        Assert.assertTrue(true);
    }
}
