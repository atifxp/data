package org.example.assignment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("assignment.xml");
        Airtel airtel= context.getBean("airtel", Airtel.class);
        airtel.activateService();
    }
}
