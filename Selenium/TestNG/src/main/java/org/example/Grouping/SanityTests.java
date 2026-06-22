package org.example.Grouping;

import org.testng.annotations.Test;

public class SanityTests {
    @Test(groups = "sanity")
    public void signinWithGoogle(){
        System.out.println("Sign In With google");
    }
    @Test(groups = "sanity")
    public void signinWithFacebook(){
        System.out.println("Sign In With Facebook");
    }
    @Test(groups = "sanity")
    public void signinWithX(){
        System.out.println("Sign In With X");
    }
}
