package model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class ImportInvoice {

    private int id;
    private Timestamp createdAt;
    private BigDecimal totalAmount;

    private Staff staff;
    private Supplier supplier;
    private List<ImportGoods> items;

    public ImportInvoice() {
    }

    public ImportInvoice(int id, Timestamp createdAt, BigDecimal totalAmount,
                         Staff staff, Supplier supplier, List<ImportGoods> items) {
        this.id = id;
        this.createdAt = createdAt;
        this.totalAmount = totalAmount;
        this.staff = staff;
        this.supplier = supplier;
        this.items = items;
    }

    // getters & setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public List<ImportGoods> getItems() {
        return items;
    }

    public void setItems(List<ImportGoods> items) {
        this.items = items;
    }
}
