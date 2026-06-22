package org.example.ioc;

public class Airtel implements Sim{
    String pack;
    Utility util;
    public Airtel(){
        System.out.println("Constructed Airtel");
    }

    public void setPack(String pack) {
        this.pack = pack;
    }

    public void setUtil(Utility util) {
        this.util = util;
    }

    @Override
    public void calling() {

        System.out.println("Calling using airtel mobile" + this.pack);
        util.use();
    }

    @Override
    public void data() {
        System.out.println("browsing using airtel mobile");
    }
}
