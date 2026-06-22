package org.example;

import org.example.dao.StudentDao;
import org.example.dao.StudentDaoImpl;
import org.example.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        ApplicationContext context= new ClassPathXmlApplicationContext("bean.xml");
        ApplicationContext context= new AnnotationConfigApplicationContext(JdbcConfig.class);
        StudentDao studentDao= context.getBean("student_dao", StudentDao.class);
//        int res=studentDao.insert(new Student(124,"Mukesh","Chennai"));

//        int res=studentDao.update(new Student(124,"Rohan","Mumbai"));

//        int res=studentDao.delete("124");

//        Student student= studentDao.getStudent("123");
//        System.out.println(student);

        List<Student> list= studentDao.getAllStudent();
        System.out.println(list);



    }
}