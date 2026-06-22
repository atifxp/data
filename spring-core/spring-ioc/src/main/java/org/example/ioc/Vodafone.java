package org.example.ioc;

public class Vodafone implements Sim{
    String plan;
    Utility util;
    Vodafone(String plan, Utility util){
        System.out.println("Constructed Vodafone");
        this.plan = plan;
        this.util=util;
    }
    @Override
    public void calling() {
        System.out.println("Calling using vodafone mobile"+ plan);
        util.use();
    }

    @Override
    public void data() {
        System.out.println("browsing using vodafone mobile");
    }
}
