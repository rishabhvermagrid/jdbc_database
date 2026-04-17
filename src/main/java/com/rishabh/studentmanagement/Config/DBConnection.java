package com.rishabh.studentmanagement.Config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/Student_db1";
    private static final String USER = "root";
    private static final String PASSWORD = "Rishabh9161@";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
