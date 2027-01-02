package com.clinic.util;

import java.sql.*;

public class DBUtil {
    private static final String URL = "jdbc:mariadb://localhost:3306/clinic";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static Connection getConnection()
            throws SQLException, ClassNotFoundException {
        Class.forName("org.mariadb.jdbc.Driver");          
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}