package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DAO {

    protected Connection con;

    public DAO() {
        try {
            // Nạp driver MySQL 8
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Kết nối tới đúng database mà ta vừa tạo
            String url = "jdbc:mysql://localhost:3306/online_department_store"
                       + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            String user = "root";    // sửa theo user MySQL của bạn
            String pass = "admin";   // sửa theo password MySQL của bạn

            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Kết nối DB thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
