package org.example.Grouping;

import org.testng.annotations.Test;

public class FunctionalTest {
    @Test(groups = {"regression","sanity","functional"})
    public void paymentInRupees(){
        System.out.println("Payment In Rupees");
    }
    @Test(groups = {"regression","sanity","functional"})
    public void paymentInDollars(){
        System.out.println("Payment In Dollars");
    }
}
