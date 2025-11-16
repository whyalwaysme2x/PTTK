package dao;

import model.Goods;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GoodsDAO extends DAO {

    public GoodsDAO() {
        super();
    }

    public List<Goods> searchGoodsByName(String name) {
        List<Goods> ds = new ArrayList<>();
        String sql = "SELECT id, name, unit, description FROM tblGoods WHERE name LIKE ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Goods g = new Goods();
                g.setId(rs.getInt("id"));
                g.setName(rs.getString("name"));
                g.setUnit(rs.getString("unit"));
                g.setDescription(rs.getString("description"));
                ds.add(g);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }

    public Goods findById(int id) {
        String sql = "SELECT id, name, unit, description FROM tblGoods WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Goods g = new Goods();
                g.setId(rs.getInt("id"));
                g.setName(rs.getString("name"));
                g.setUnit(rs.getString("unit"));
                g.setDescription(rs.getString("description"));
                return g;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addGoods(Goods g) {
        boolean kq = false;
        try {
            con.setAutoCommit(false);

            String sqlCheck = "SELECT id FROM tblGoods WHERE name = ?";
            PreparedStatement ps1 = con.prepareStatement(sqlCheck);
            ps1.setString(1, g.getName());
            ResultSet rs = ps1.executeQuery();
            if (rs.next()) {
                return false;
            }

            String sql = "INSERT INTO tblGoods(name, unit, description) VALUES (?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(sql);
            ps2.setString(1, g.getName());
            ps2.setString(2, g.getUnit());
            ps2.setString(3, g.getDescription());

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
