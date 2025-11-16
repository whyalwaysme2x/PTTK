package dao;

import model.Customer;
import model.User;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO extends DAO {

    public UserDAO() {
        super();
    }

    /**
     * Đăng nhập: trả về User nếu đúng tài khoản/mật khẩu, ngược lại null
     */
    public User checkLogin(String username, String password) {
        String sql = "SELECT id, username, full_name, birth_date, address, phone, role "
                   + "FROM tbluser WHERE username = ? AND password = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setFullName(rs.getString("full_name"));
                u.setBirthDate(rs.getDate("birth_date"));
                u.setAddress(rs.getString("address"));
                u.setPhone(rs.getString("phone"));
                u.setRole(rs.getString("role"));
                return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Thêm khách hàng mới: insert vào tbluser (role=CUSTOMER)
     */
    public boolean addCustomer(Customer c) {
        boolean kq = false;
        try {
            con.setAutoCommit(false);

            String sql = "INSERT INTO tbluser(username, password, full_name, birth_date, address, phone, role) "
                       + "VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getUsername());
            ps.setString(2, c.getPassword());
            ps.setString(3, c.getFullName());

            if (c.getBirthDate() != null) {
                ps.setDate(4, new Date(c.getBirthDate().getTime()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }

            ps.setString(5, c.getAddress());
            ps.setString(6, c.getPhone());
            ps.setString(7, "CUSTOMER");

            int rows = ps.executeUpdate();
            if (rows > 0) {
                con.commit();
                kq = true;
            }

        } catch (Exception e) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                con.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return kq;
    }

    // ====== HÀM MỚI ĐÃ SỬA DÙNG con ======

    public User getUserById(int id) {
        String sql = "SELECT * FROM tbluser WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));    // cần cột email trong tbluser
                u.setPhone(rs.getString("phone"));
                u.setAddress(rs.getString("address"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateProfile(User user) {
        String sql = "UPDATE tbluser "
                   + "SET full_name = ?, email = ?, phone = ?, address = ? "
                   + "WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getAddress());
            ps.setInt(5, user.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
