package dao;

import model.ImportGoods;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ImportGoodsDAO extends DAO {

    public ImportGoodsDAO() {
        super();
    }

    public boolean saveImportGoods(List<ImportGoods> items, int importInvoiceId) {
        boolean kq = false;
        if (items == null || items.isEmpty()) {
            return false;
        }

        String sql = "INSERT INTO tblImportGoods(import_invoice_id, goods_id, quantity, unit_price, sub_total) "
                   + "VALUES (?,?,?,?,?)";
        try {
            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement(sql);

            for (ImportGoods item : items) {
                ps.setInt(1, importInvoiceId);
                ps.setInt(2, item.getGoods().getId());
                ps.setInt(3, item.getQuantity());
                ps.setBigDecimal(4, item.getUnitPrice());
                ps.setBigDecimal(5, item.getSubTotal());
                ps.addBatch();
            }

            int[] res = ps.executeBatch();
            if (res.length == items.size()) {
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
