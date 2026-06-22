package org.example.dao;

import org.example.entity.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNo) throws SQLException{
        return new Student(rs.getInt("id"),rs.getString("name"),rs.getString("city"));
    }
}
