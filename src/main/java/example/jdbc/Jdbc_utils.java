package example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Jdbc_utils {
    public static Connection getConnaction() throws SQLException, ClassNotFoundException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
        String url="jdbc:mysql://localhost:3306/cdac";
        String username="root";
        String pass="password";
        Connection db=DriverManager.getConnection(url,username,pass);
        return db;
    }

}