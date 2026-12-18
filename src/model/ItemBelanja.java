package model;

/**
 * Atribut: namaItem, harga, qty. Method: getSubtotal().
 */
public class ItemBelanja {

    private String namaItem;
    private int harga;
    private int qty;

    public ItemBelanja(String namaItem, int harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public void setNamaItem(String namaItem) {
        this.namaItem = namaItem;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    /**
     * Subtotal = harga x qty (long agar aman dari overflow).
     */
    public long getSubtotal() {
        return (long) harga * qty;
    }
}
