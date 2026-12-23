/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ASUS
 */
public class itemBelanja {
    private String namaItem;
    private double harga;
    private int qty;

    public itemBelanja(String namaItem, double harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }

    public String getNamaItem() { return namaItem; }
    public double getHarga()    { return harga; }
    public int getQty()         { return qty; }

    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public void setHarga(double harga)       { this.harga = harga; }
    public void setQty(int qty)              { this.qty = qty; }

    public double getSubtotal() {
        return harga * qty;
    }
}
