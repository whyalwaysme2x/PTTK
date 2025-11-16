package dao;

import model.ImportInvoice;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ImportInvoiceDAO extends DAO {

    public ImportInvoiceDAO() {
        super();
    }

    public int saveImportInvoice(ImportInvoice invoice, int staffId, int supplierId) {
        int newId = -1;
        try {
            con.setAutoCommit(false);

            String sql = "INSERT INTO tblImportInvoice(staff_id, supplier_id, import_date, total_amount) "
                       + "VALUES (?,?,NOW(),?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, staffId);
            ps.setInt(2, supplierId);

            BigDecimal total = invoice.getTotalAmount();
            ps.setBigDecimal(3, total);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    newId = rs.getInt(1);
                    invoice.setId(newId);
                }
            }

            con.commit();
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
        return newId;
    }
}
