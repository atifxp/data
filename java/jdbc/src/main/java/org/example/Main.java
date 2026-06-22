package org.example;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String url="jdbc:mysql://localhost:3306/practice";
    private static final String username="root";
    private static final String password="root";
    public static void main(String[] args) {
        try{
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        try{
            //  2. Create Connection
            Connection conn = DriverManager.getConnection(url,username,password);

            conn.close();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}