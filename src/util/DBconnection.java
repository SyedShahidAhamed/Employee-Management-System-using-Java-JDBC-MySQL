package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root";
    private  static final String PASSWORD = "king@786";
   public static Connection getConnection()
   {
try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL,USER,PASSWORD);
    } catch (ClassNotFoundException|SQLException e) {
            System.out.println("Database Connection Failed..");
            e.printStackTrace();
    }

        return null;
   }   
}
