
package model;

public class Inventaris {
    private int id;
    private String nama;
    private int jumlah;
    private int harga;
    private String ket;
    public Inventaris(int id, String nama, int jumlah, int harga, String ket)
    {
    this.id = id;
    this.nama = nama;
    this.jumlah = jumlah;
    this.harga = harga;
    this.ket = ket;
    }
    // Getters dan setters
    public int getId() {
    return id;
    }
    public void setId(int id) {
    this.id = id;
    }
    public String getNama() {
    return nama;
    }
    public void setNama(String nama) {
    this.nama = nama;
    }
    public int getJumlah() {
    return jumlah;
    }
    public void setJumlah(int jumlah) {
    this.jumlah = jumlah;
    }
    public int getHarga() {
    return harga;
    }
    public void setHarga(int harga) {
    this.harga = harga;
    }
    public String getKet() {
    return ket;
    }
    public void setKet(String ket) {
    this.ket = ket;
    }
    
    @Override
    public String toString() {
        return id + ";" + nama + ";" + jumlah + ";" + harga + ";" + ket;
    }
}
