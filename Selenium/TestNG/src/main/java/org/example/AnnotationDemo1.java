package org.example;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo1 {

    @BeforeMethod
    void login(){
        System.out.println("Login");
    }
    @Test(priority = 1)
    void search(){
        System.out.println("This is search");
        Assert.assertEquals("Iphone","Realme");
    }
    @Test(priority = 2)
    void advancedSearch(){
        System.out.println("This is advanced search");
    }

    @AfterMethod
    void logout(){
        System.out.println("Logout");
    }
}
