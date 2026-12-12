package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.Pembayaran;

/**
 * DAO untuk transaksi pembayaran dan data pendaftaran terkait.
 */
public class PembayaranDAO {

    /**
     * Opsi pendaftaran untuk combo box pada FormPembayaran.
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

    public List<PendaftaranOption> findPendaftaranOptions() throws SQLException {
        String sql = "SELECT p.id_pendaftaran, ps.nim, ps.nama, kl.nama_kelas "
                + "FROM pendaftaran p "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "ORDER BY p.id_pendaftaran";

        List<PendaftaranOption> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id_pendaftaran");
                String label = "#" + id + " - "
                        + rs.getString("nama") + " / "
                        + rs.getString("nama_kelas");
                list.add(new PendaftaranOption(id, label));
            }
        }
        return list;
    }

    public List<Pembayaran> findAll() throws SQLException {
        String sql = "SELECT b.id_pembayaran, b.tanggal_bayar, ps.nim, "
                + "ps.nama AS nama_peserta, kl.nama_kelas, k.nama_kursus, "
                + "b.nominal, b.metode, b.status, b.id_pendaftaran "
                + "FROM pembayaran b "
                + "JOIN pendaftaran p ON p.id_pendaftaran = b.id_pendaftaran "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                + "ORDER BY b.id_pembayaran";

        List<Pembayaran> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp waktu = rs.getTimestamp("tanggal_bayar");
                Pembayaran p = new Pembayaran(
                        rs.getInt("id_pembayaran"),
                        rs.getInt("id_pendaftaran"),
                        waktu == null ? null : waktu.toLocalDateTime(),
                        rs.getBigDecimal("nominal"),
                        rs.getString("metode"),
                        rs.getString("status")
                );
                p.setNim(rs.getString("nim"));
                p.setNamaPeserta(rs.getString("nama_peserta"));
                p.setNamaKelas(rs.getString("nama_kelas"));
                p.setNamaKursus(rs.getString("nama_kursus"));
                list.add(p);
            }
        }
        return list;
    }

    public boolean insert(Pembayaran p) throws SQLException {
        String sql = "INSERT INTO pembayaran "
                + "(id_pendaftaran, tanggal_bayar, nominal, metode, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdPendaftaran());
            ps.setTimestamp(2, Timestamp.valueOf(p.getTanggalBayar()));
            ps.setBigDecimal(3, p.getNominal());
            ps.setString(4, p.getMetode());
            ps.setString(5, p.getStatus());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean update(Pembayaran p) throws SQLException {
        String sql = "UPDATE pembayaran SET id_pendaftaran = ?, "
                + "tanggal_bayar = ?, nominal = ?, metode = ?, status = ? "
                + "WHERE id_pembayaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdPendaftaran());
            ps.setTimestamp(2, Timestamp.valueOf(p.getTanggalBayar()));
            ps.setBigDecimal(3, p.getNominal());
            ps.setString(4, p.getMetode());
            ps.setString(5, p.getStatus());
            ps.setInt(6, p.getIdPembayaran());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int idPembayaran) throws SQLException {
        String sql = "DELETE FROM pembayaran WHERE id_pembayaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPembayaran);
            return ps.executeUpdate() == 1;
        }
    }
}