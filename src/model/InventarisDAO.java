package model;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventarisDAO {
    // Ambil seluruh data
    public List<Inventaris> getAllInventaris() throws SQLException {
        List<Inventaris> list = new ArrayList<>();
        String sql = "SELECT * FROM inventaris";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Inventaris inv = new Inventaris(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getInt("jumlah"),
                        rs.getInt("harga"),
                        rs.getString("ket")
                );
                list.add(inv);
            }
        }
        return list;
    }

    // Tambah data
    public void addInventaris(Inventaris inv) throws SQLException {
        String sql = "INSERT INTO inventaris (nama, jumlah, harga, ket) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, inv.getNama());
            pstmt.setInt(2, inv.getJumlah());
            pstmt.setInt(3, inv.getHarga());
            pstmt.setString(4, inv.getKet());
            pstmt.executeUpdate();
        }
    }

    // Update data
    public void updateInventaris(Inventaris inv) throws SQLException {
        String sql = "UPDATE inventaris SET nama = ?, jumlah = ?, harga = ?, ket = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, inv.getNama());
            pstmt.setInt(2, inv.getJumlah());
            pstmt.setInt(3, inv.getHarga());
            pstmt.setString(4, inv.getKet());
            pstmt.setInt(5, inv.getId());
            pstmt.executeUpdate();
        }
    }

    // Hapus data
    public void deleteInventaris(int id) throws SQLException {
        String sql = "DELETE FROM inventaris WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // Cari Inventaris
    public List<Inventaris> searchInventaris(String keyword) throws SQLException {
        List<Inventaris> list = new ArrayList<>();
        String sql = "SELECT * FROM inventaris WHERE nama LIKE ? OR ket LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Inventaris inv = new Inventaris(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getInt("jumlah"),
                        rs.getInt("harga"),
                        rs.getString("ket")
                );
                list.add(inv);
            }
        }
        return list;
    }

    // Cek duplikat nama barang
    public boolean isDuplicateNama(String nama, Integer excludeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM inventaris WHERE nama = ?" +
                (excludeId != null ? " AND id != ?" : "");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nama);

            if (excludeId != null) {
                pstmt.setInt(2, excludeId);
            }

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // jika sudah ada data
            }
        }
        return false;
    }
}
