package paqueteArticuloFactura;

public class ArticuloFactura {

    private String id;
    private String desc;
    private int qty;
    private double unitPrice;

    public ArticuloFactura(String id, String desc, int qty, double unitPrice) {
        this.id = id;
        this.desc = desc;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public String getID() {
        return id;
    }

    public String getDesc() {
        return desc;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getTotal() {
        return unitPrice * qty;
    }

    @Override
    public String toString() {
        return "Artículo de factura[id=" + id + ",desc=" + desc + ",qty=" + qty + ",precio unitario=" + unitPrice + "]";
    }
}

