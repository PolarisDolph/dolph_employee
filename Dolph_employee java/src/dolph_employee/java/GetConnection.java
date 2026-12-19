/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dolph_employee.java;

import java.sql.*;

/**
 *
 * @author mir
 */
public class GetConnection {
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/Dolph_employee";
    static final String UNAME = "mir";
    static final String UPASS = "Mir@2026";

    public Connection connectionDatabase() {
        try {
            Class.forName(JDBC_DRIVER);
            Connection con = DriverManager.getConnection(DB_URL, UNAME, UPASS);
            System.out.println("Connected successfully!");
            return con;
        } catch (SQLException se) {
            se.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}