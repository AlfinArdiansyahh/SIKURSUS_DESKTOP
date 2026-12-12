package dao;

import config.Database;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Kehadiran;

/**
 * DAO untuk transaksi kehadiran peserta pada setiap pertemuan kelas.
 */
public class KehadiranDAO {

    private static volatile boolean tableEnsured = false;

    /**
     * Opsi pendaftaran untuk combo box pada FormKehadiran.
     */
    public static class PendaftaranOption {
        private final int idPendaftaran;
        private final String label;

        public PendaftaranOption(int idPendaftaran, String label) {
            this.idPendaftaran = idPendaftaran;
            this.label = label;
        }

        public int getIdPendaftaran() {
            return idPendaftaran;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    /**
     * Memastikan tabel kehadiran tersedia di database agar modul siap pakai.
     */
    public void ensureTableExists() throws SQLException {
        if (tableEnsured) {
            return;
        }
        String sql = "CREATE TABLE IF NOT EXISTS kehadiran ("
                + "id_kehadiran int(11) NOT NULL AUTO_INCREMENT, "
                + "id_pendaftaran int(11) NOT NULL, "
                + "pertemuan int(11) NOT NULL, "
                + "tanggal date NOT NULL, "
                + "status varchar(20) NOT NULL DEFAULT 'Hadir', "
                + "keterangan varchar(255) DEFAULT NULL, "
                + "PRIMARY KEY (id_kehadiran), "
                + "KEY fk_kehadiran_pendaftaran (id_pendaftaran), "
                + "CONSTRAINT fk_kehadiran_pendaftaran FOREIGN KEY (id_pendaftaran) "
                + "REFERENCES pendaftaran (id_pendaftaran)"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement()) {
            st.execute(sql);
            tableEnsured = true;
        }
    }

    public List<PendaftaranOption> findPendaftaranOptions() throws SQLException {
        String sql = "SELECT p.id_pendaftaran, ps.nim, ps.nama, kl.nama_kelas, k.nama_kursus "
                + "FROM pendaftaran p "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                + "ORDER BY p.id_pendaftaran";

        List<PendaftaranOption> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id_pendaftaran");
                String label = "#" + id + " - "
                        + rs.getString("nim") + " - "
                        + rs.getString("nama") + " / "
                        + rs.getString("nama_kelas") + " ("
                        + rs.getString("nama_kursus") + ")";
                list.add(new PendaftaranOption(id, label));
            }
        }
        return list;
    }

    public List<Kehadiran> findAll() throws SQLException {
        ensureTableExists();

        String sql = "SELECT kh.id_kehadiran, kh.id_pendaftaran, kh.pertemuan, "
                + "kh.tanggal, kh.status, kh.keterangan, "
                + "ps.nim, ps.nama AS nama_peserta, kl.nama_kelas, k.nama_kursus "
                + "FROM kehadiran kh "
                + "JOIN pendaftaran p ON p.id_pendaftaran = kh.id_pendaftaran "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                + "ORDER BY kh.id_kehadiran";

        List<Kehadiran> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Date tgl = rs.getDate("tanggal");
                Kehadiran k = new Kehadiran(
                        rs.getInt("id_kehadiran"),
                        rs.getInt("id_pendaftaran"),
                        rs.getInt("pertemuan"),
                        tgl == null ? null : tgl.toLocalDate(),
                        rs.getString("status"),
                        rs.getString("keterangan")
                );
                k.setNim(rs.getString("nim"));
                k.setNamaPeserta(rs.getString("nama_peserta"));
                k.setNamaKelas(rs.getString("nama_kelas"));
                k.setNamaKursus(rs.getString("nama_kursus"));
                list.add(k);
            }
        }
        return list;
    }

    public boolean insert(Kehadiran k) throws SQLException {
        ensureTableExists();

        String sql = "INSERT INTO kehadiran "
                + "(id_pendaftaran, pertemuan, tanggal, status, keterangan) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, k.getIdPendaftaran());
            ps.setInt(2, k.getPertemuan());
            ps.setDate(3, Date.valueOf(k.getTanggal()));
            ps.setString(4, k.getStatus());
            ps.setString(5, k.getKeterangan());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean update(Kehadiran k) throws SQLException {
        ensureTableExists();

        String sql = "UPDATE kehadiran SET id_pendaftaran = ?, "
                + "pertemuan = ?, tanggal = ?, status = ?, keterangan = ? "
                + "WHERE id_kehadiran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, k.getIdPendaftaran());
            ps.setInt(2, k.getPertemuan());
            ps.setDate(3, Date.valueOf(k.getTanggal()));
            ps.setString(4, k.getStatus());
            ps.setString(5, k.getKeterangan());
            ps.setInt(6, k.getIdKehadiran());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int idKehadiran) throws SQLException {
        ensureTableExists();

        String sql = "DELETE FROM kehadiran WHERE id_kehadiran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKehadiran);
            return ps.executeUpdate() == 1;
        }
    }
}
