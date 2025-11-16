package dao;

import model.Supplier;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO extends DAO {

    public SupplierDAO() {
        super();
    }

    public List<Supplier> searchSupplierByName(String name) {
        List<Supplier> ds = new ArrayList<>();
        String sql = "SELECT id, name, address, phone, email FROM tblSupplier WHERE name LIKE ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Supplier s = new Supplier();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setAddress(rs.getString("address"));
                s.setPhone(rs.getString("phone"));
                s.setEmail(rs.getString("email"));
                ds.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }

    public Supplier findById(int id) {
        String sql = "SELECT id, name, address, phone, email FROM tblSupplier WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Supplier s = new Supplier();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setAddress(rs.getString("address"));
                s.setPhone(rs.getString("phone"));
                s.setEmail(rs.getString("email"));
                return s;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addSupplier(Supplier s) {
        boolean kq = false;
        try {
            con.setAutoCommit(false);

            String sqlCheck = "SELECT id FROM tblSupplier WHERE name = ?";
            PreparedStatement ps1 = con.prepareStatement(sqlCheck);
            ps1.setString(1, s.getName());
            ResultSet rs = ps1.executeQuery();
            if (rs.next()) {
                return false;
            }

            String sql = "INSERT INTO tblSupplier(name, address, phone, email) VALUES (?,?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(sql);
            ps2.setString(1, s.getName());
            ps2.setString(2, s.getAddress());
            ps2.setString(3, s.getPhone());
            ps2.setString(4, s.getEmail());

            int rows = ps2.executeUpdate();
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
}
