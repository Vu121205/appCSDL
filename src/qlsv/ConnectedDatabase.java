package qlsv;

import java.sql.Connection;
import java.sql.DriverManager;


public class ConnectedDatabase {
    private static String url = "jdbc:mysql://localhost:3306/student_db";
    private static String user = "root";
    private static String password = "";

    public static Connection connectDatabase() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Kết nối thành công!");
        } catch (Exception e) {
            System.err.println("Kết nối thất bại: " + e.getMessage());
        }
        return connection;
    }

}
