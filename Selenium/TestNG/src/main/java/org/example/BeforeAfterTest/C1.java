package org.example.BeforeAfterTest;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {
    @Test
    public void abc(){
        System.out.println("This is abc from C1 class");
    }

    @BeforeTest
    public void bt(){
        System.out.println("This is Before Test in C1");
    }

    @AfterTest
    public void at(){
        System.out.println("This is After Test in C1");
    }

    @BeforeSuite
    public void bs(){
        System.out.println("This is Before Suite in C1");
    }
}
