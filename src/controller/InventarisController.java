package controller;
import model.Inventaris;
import model.InventarisDAO;
import java.sql.SQLException;
import java.util.List;

public class InventarisController {    
private InventarisDAO inventarisDAO;

     public InventarisController() {
        inventarisDAO = new InventarisDAO();
    }

    // Ambil semua data inventaris
    public List<Inventaris> getAllInventaris() throws SQLException {
        return inventarisDAO.getAllInventaris();
    }

    // Tambah data inventaris
    public void addInventaris(String nama, int jumlah, int harga, String ket) 
            throws SQLException {
        Inventaris inv = new Inventaris(0, nama, jumlah, harga, ket); // id auto increment
        inventarisDAO.addInventaris(inv);
    }

    // Update data inventaris
    public void updateInventaris(int id, String nama, int jumlah, int harga, String ket)
            throws SQLException {
        Inventaris inv = new Inventaris(id, nama, jumlah, harga, ket);
        inventarisDAO.updateInventaris(inv);
    }

    // Hapus data inventaris berdasarkan ID
    public void deleteInventaris(int id) throws SQLException {
        inventarisDAO.deleteInventaris(id);
    }

    // Cari data barang
    public List<Inventaris> searchInventaris(String keyword) throws SQLException {
        return inventarisDAO.searchInventaris(keyword);
    }
}
