package org.example.Collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext ctx= new ClassPathXmlApplicationContext("collection.xml");
        Employee emp =ctx.getBean("employee", Employee.class);
        emp.display();
    }
}
