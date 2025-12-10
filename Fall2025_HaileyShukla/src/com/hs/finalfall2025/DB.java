/*
 * Establishing database connection
 * Author: HaileyShukla
 * COMP228 Final Fall 2025
 */
package com.hs.finalfall2025;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    // my DB
    private static final String URL  = "jdbc:mysql://localhost:3306/final_exam_db";
    private static final String USER = "root";
    private static final String PASS = "sqlcen";

    static {
        try {
            // for MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
