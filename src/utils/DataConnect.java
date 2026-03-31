package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataConnect {
    public final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    public final static String URL = "jdbc:mysql://localhost:3306/booking_meeting";
    public final static String USER = "root";
    public final static String PASS = "21012005";

    public static Connection openConnection() {
        Connection connection;
        try{
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL,USER,PASS);
        }catch(ClassNotFoundException | SQLException e){
            throw new RuntimeException(e);
        }
        return connection;
    }
}
