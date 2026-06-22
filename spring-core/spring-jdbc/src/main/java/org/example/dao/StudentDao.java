package org.example.dao;

import org.example.entity.Student;
import org.springframework.stereotype.Component;

import java.util.List;

public interface StudentDao {
    public int insert(Student student);
    public int update(Student student);
    public int delete(String id);
    public Student getStudent(String id);
    public List<Student> getAllStudent();
}
