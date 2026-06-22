package org.example.life_cycle;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Student {
    User user;

    public Student() {
        System.out.println("Initializing Bean");
    }

    public void setUser(User user) {
        System.out.println("Setter Injection");
        this.user = user;
    }

    public void use(){
        System.out.println("Using bean");
        System.out.println(user);
    }

    @PostConstruct
    public void init(){
        System.out.println("Init lifecycle method");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("Destroy method");
    }
}
