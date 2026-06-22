package org.example.life_cycle;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Student2 implements InitializingBean, DisposableBean {
    User user;

    public Student2() {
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

    @Override
    public void destroy() throws Exception {
        System.out.println("Destroyed");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("After properties set");
    }
}
