package org.example.BeforeAfterTest;

import org.testng.annotations.*;

public class C2 {
    @Test
    public void abc(){
        System.out.println("This is abc from C2 class");
    }

    @BeforeTest
    public void bt(){
        System.out.println("This is Before Test in C2");
    }

    @AfterTest
    public void at(){
        System.out.println("This is After Test in C2");
    }

    @AfterSuite
    public void bs(){
        System.out.println("This is After Suite in C2");
    }
}
