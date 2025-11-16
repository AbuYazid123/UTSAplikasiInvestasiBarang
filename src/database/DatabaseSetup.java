
package database;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    public static void main(String[] args) {
        String sql = "CREATE TABLE IF NOT EXISTS inventaris ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nama TEXT NOT NULL,"
                + "jumlah INTEGER NOT NULL,"
                + "harga INTEGER,"
                + "ket TEXT"
                + ");";
        try (Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement()) {
        stmt.execute(sql);
        System.out.println("Tabel 'inventaris' berhasil dibuat atau sudah ada.");
        } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        }
    }
}
