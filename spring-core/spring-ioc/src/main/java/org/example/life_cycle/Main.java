package org.example.life_cycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        AbstractApplicationContext context= new ClassPathXmlApplicationContext("life.xml");
        context.registerShutdownHook();
        Student2 student= context.getBean("student2", Student2.class);
        student.use();
    }
}
