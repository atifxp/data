package org.example.dao;

import org.example.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("student_dao")
public class StudentDaoImpl implements StudentDao{

    private JdbcTemplate template;
    @Autowired
    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public int update(Student student) {
        String query= "UPDATE STUDENT SET NAME=?, CITY=? WHERE ID=?";
        int res=template.update(query,student.getName(), student.getCity(), student.getId());
        return res;
    }

    @Override
    public int delete(String id) {
        String query="DELETE from Student WHERE id=?";
        return template.update(query,id);
    }

    @Override
    public int insert(Student student) {
        String query= "INSERT INTO  STUDENT(id,name,city) VALUES (?,?,?)";

        int res= template.update(query,student.getId(), student.getName(), student.getCity() );
        System.out.println("No of record updated: "+ res);

        return 0;
    }

    @Override
    public Student getStudent(String id) {
        String query="Select * FROM Student Where id=?";
        Student student=this.template.queryForObject(query,new StudentMapper(), id);
        return student;
    }

    @Override
    public List<Student> getAllStudent(){
        String query= "Select * FROM Student";
        List<Student> students= this.template.query(query, new StudentMapper());
        return students;
    }
}
