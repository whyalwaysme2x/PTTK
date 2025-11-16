package model;

import java.math.BigDecimal;
import java.util.Objects;

public class ImportGoods {

    private int id;
    private int quantity;
    private BigDecimal unitPrice;

    private Goods goods;
    private ImportInvoice invoice;

    public ImportGoods() {
    }

    public ImportGoods(int id, int quantity, BigDecimal unitPrice,
                       Goods goods, ImportInvoice invoice) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.goods = goods;
        this.invoice = invoice;
    }

    // getters & setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Goods getGoods() {
        return goods;
    }

    public void setGoods(Goods goods) {
        this.goods = goods;
    }

    public ImportInvoice getInvoice() {
        return invoice;
    }

    public void setInvoice(ImportInvoice invoice) {
        this.invoice = invoice;
    }

    public BigDecimal getSubTotal() {
        if (unitPrice == null) return BigDecimal.ZERO;
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ImportGoods)) return false;
        ImportGoods other = (ImportGoods) obj;
        return this.id == other.id;
    }
}
