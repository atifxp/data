package org.example.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("student.xml");
        Address a1= (Address) context.getBean("address");
        Student s1 = context.getBean("student",Student.class);
        a1.showDetails();
        s1.displayStudentInformation();
    }
}
