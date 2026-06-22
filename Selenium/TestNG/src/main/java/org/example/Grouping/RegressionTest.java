package org.example.Grouping;

import org.testng.annotations.Test;

public class RegressionTest {
    @Test(groups = "regression")
    public void loginWithGoogle(){
        System.out.println("Log In With google");
    }
    @Test(groups = "regression")
    public void loginWithFacebook(){
        System.out.println("Log In With Facebook");
    }
    @Test(groups = "regression")
    public void loginWithX(){
        System.out.println("Log In With X");
    }
}
