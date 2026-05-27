/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {

    private final String serverName = "localhost";
    private final String dbName = "KindergartenKitchen";
    private final String portNumber = "1433";
    private final String userID = "sa";
    private final String password = "123";

    public Connection getConnection() {
        try {
            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber
                    + ";databaseName=" + dbName
                    + ";encrypt=true;trustServerCertificate=true";

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection conn = DriverManager.getConnection(url, userID, password);

            System.out.println("Kết nối SQL Server thành công!");
            return conn;

        } catch (Exception e) {
            System.out.println("Kết nối SQL Server thất bại!");
            System.out.println("Lý do: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        DBContext db = new DBContext();
        Connection conn = db.getConnection();

        if (conn != null) {
            try {
                conn.close();
                System.out.println("Đã đóng kết nối.");
            } catch (Exception e) {
                System.out.println("Lỗi khi đóng kết nối!");
            }
        }
    }
}
