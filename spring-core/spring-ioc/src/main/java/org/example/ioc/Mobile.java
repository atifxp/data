package org.example.ioc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mobile {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
        // read config file and create objects in IOC container
        System.out.println("Config loaded");

        Sim sim = context.getBean("sim1",Sim.class);
        sim.calling();
        sim.data();

        Airtel air= (Airtel) sim;
        System.out.println(air.pack);
        air.pack="lol";
        System.out.println(air.pack);
        air = (Airtel) context.getBean("sim1",Sim.class);
        System.out.println(air.pack);
    }
}
