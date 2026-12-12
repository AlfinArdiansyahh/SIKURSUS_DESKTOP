package view;

import config.Database;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
<<<<<<< HEAD
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
=======
import java.awt.Font;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
<<<<<<< HEAD
import java.util.regex.Pattern;
=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
<<<<<<< HEAD
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import report.ReportService;
import util.FormStyle;

/**
 * Transaksi Pendaftaran: tampil, cari, tambah, ubah, hapus, cetak laporan.
 * Tabel: pendaftaran(id_pendaftaran, id_peserta, id_kelas,
 *                    tanggal_daftar, status).
=======
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Transaksi Pendaftaran: tampil, tambah, ubah, hapus.
 * Tabel: pendaftaran(id_pendaftaran, id_peserta, id_kelas,
 *                    tanggal_daftar, status).
 * Peserta dan kelas dipilih lewat combo box.
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
 */
public class FormPendaftaran extends JFrame {

    /** Item combo box: menyimpan id, menampilkan label. */
    private static class Item {
        final int id;
        final String label;

        Item(int id, String label) {
            this.id = id;
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    // Kolom 7 dan 8 (id_peserta, id_kelas) disimpan di model tapi
    // disembunyikan dari tampilan tabel.
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Tgl Daftar", "NIM", "Peserta", "Kelas",
                "Kursus", "Status", "id_peserta", "id_kelas"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
<<<<<<< HEAD
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final JComboBox<Item> cmbPeserta = new JComboBox<>();
    private final JComboBox<Item> cmbKelas = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField();
    private final JComboBox<String> cmbStatus = new JComboBox<>(
            new String[]{"Aktif", "Selesai", "Batal"});
    private final JTextField txtCari = new JTextField(18);

    // null = belum ada baris dipilih
    private Integer idTerpilih = null;

    public FormPendaftaran() {
        setTitle("Transaksi Pendaftaran - SIKURSUS Desktop");
        setSize(1100, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        FormStyle.pasangIkon(this);
=======

    private final JComboBox<Item> cmbPeserta = new JComboBox<>();
    private final JComboBox<Item> cmbKelas = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField(9);
    private final JComboBox<String> cmbStatus = new JComboBox<>(
            new String[]{"Aktif", "Selesai", "Batal"});

    // null = mode tambah, selain itu = mode ubah data yang dipilih
    private Integer idTerpilih = null;

    public FormPendaftaran() {
        setTitle("Pendaftaran");
        setSize(1000, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("PENDAFTARAN PESERTA");
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setHorizontalAlignment(SwingConstants.CENTER);
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d

        cmbStatus.setEditable(true);
        txtTanggal.setText(LocalDate.now().toString());

<<<<<<< HEAD
        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(FormStyle.buatHeader("Transaksi Pendaftaran Peserta"), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelData(), BorderLayout.CENTER);
        root.add(isi, BorderLayout.CENTER);
        add(root);

=======
        // ----- form input -----
        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelInput.add(new JLabel("Peserta:"));
        panelInput.add(cmbPeserta);
        panelInput.add(new JLabel("Kelas:"));
        panelInput.add(cmbKelas);
        panelInput.add(new JLabel("Tanggal (yyyy-MM-dd):"));
        panelInput.add(txtTanggal);
        panelInput.add(new JLabel("Status:"));
        panelInput.add(cmbStatus);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBaru = new JButton("Baru");
        JButton btnHapus = new JButton("Hapus");
        JButton btnTutup = new JButton("Tutup");

        panelInput.add(btnSimpan);
        panelInput.add(btnBaru);
        panelInput.add(btnHapus);
        panelInput.add(btnTutup);

        // ----- tabel -----
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.getColumnModel().getColumn(0).setMaxWidth(60);

        // Sembunyikan kolom dengan indeks lebih besar dulu.
        tabel.removeColumn(tabel.getColumnModel().getColumn(8));
        tabel.removeColumn(tabel.getColumnModel().getColumn(7));

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(judul, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panel.add(panelInput, BorderLayout.SOUTH);
        add(panel);

        // ----- event -----
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });
<<<<<<< HEAD
=======
        btnSimpan.addActionListener(e -> simpan());
        btnBaru.addActionListener(e -> bersihkan());
        btnHapus.addActionListener(e -> hapus());
        btnTutup.addActionListener(e -> dispose());
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d

        muatCombo();
        muatData();
    }

<<<<<<< HEAD
    private JPanel buatPanelForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Pendaftaran"));

        FormStyle.tambahBaris(form, 0, "Peserta", cmbPeserta);
        FormStyle.tambahBaris(form, 1, "Kelas", cmbKelas);
        FormStyle.tambahBaris(form, 2, "Tanggal Daftar (yyyy-MM-dd)", txtTanggal);
        FormStyle.tambahBaris(form, 3, "Status", cmbStatus);

        JButton btnSimpan = FormStyle.buatTombol("Simpan", FormStyle.BIRU_MUDA);
        JButton btnUbah = FormStyle.buatTombol("Ubah", FormStyle.BIRU);
        JButton btnHapus = FormStyle.buatTombol("Hapus", FormStyle.MERAH);
        JButton btnReset = FormStyle.buatTombol("Reset", FormStyle.ABU);
        JButton btnCetak = FormStyle.buatTombol("Cetak Laporan", FormStyle.HIJAU);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnReset);
        tombol.add(btnCetak);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(tombol, c);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> bersihkan());
        btnCetak.addActionListener(e -> ReportService.tampilkanLaporanPendaftaran());
        return form;
    }

    private JPanel buatPanelData() {
        JPanel data = new JPanel(new BorderLayout(0, 8));
        data.setBorder(BorderFactory.createTitledBorder("Data Pendaftaran"));

        JButton btnCari = FormStyle.buatTombol("Cari", FormStyle.HIJAU);
        JButton btnRefresh = FormStyle.buatTombol("Muat Ulang", FormStyle.ABU);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JLabel lblCari = new JLabel("Cari");
        lblCari.setFont(FormStyle.FONT_LABEL);
        atas.add(lblCari);
        atas.add(txtCari);
        atas.add(btnCari);
        atas.add(btnRefresh);

        FormStyle.siapkanTabel(tabel, sorter);
        tabel.removeColumn(tabel.getColumnModel().getColumn(8));
        tabel.removeColumn(tabel.getColumnModel().getColumn(7));
        tabel.getColumnModel().getColumn(0).setPreferredWidth(50);

        data.add(atas, BorderLayout.NORTH);
        data.add(new JScrollPane(tabel), BorderLayout.CENTER);

        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());
        btnRefresh.addActionListener(e -> {
            txtCari.setText("");
            sorter.setRowFilter(null);
            muatCombo();
            muatData();
        });
        return data;
    }

=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    private void muatCombo() {
        cmbPeserta.removeAllItems();
        cmbKelas.removeAllItems();

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement()) {

            try (ResultSet rs = st.executeQuery(
                    "SELECT id_peserta, nim, nama FROM peserta "
                    + "ORDER BY nama")) {
                while (rs.next()) {
                    cmbPeserta.addItem(new Item(
                            rs.getInt("id_peserta"),
                            rs.getString("nim") + " - "
                            + rs.getString("nama")));
                }
            }

            try (ResultSet rs = st.executeQuery(
                    "SELECT kl.id_kelas, kl.nama_kelas, k.nama_kursus "
                    + "FROM kelas kl "
                    + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                    + "ORDER BY kl.nama_kelas")) {
                while (rs.next()) {
                    cmbKelas.addItem(new Item(
                            rs.getInt("id_kelas"),
                            rs.getString("nama_kelas") + " ("
                            + rs.getString("nama_kursus") + ")"));
                }
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat pilihan peserta/kelas", e);
        }
    }

    private void muatData() {
        model.setRowCount(0);

        String sql = "SELECT p.id_pendaftaran, p.tanggal_daftar, ps.nim, "
                + "ps.nama AS nama_peserta, kl.nama_kelas, k.nama_kursus, "
                + "p.status, p.id_peserta, p.id_kelas "
                + "FROM pendaftaran p "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                + "ORDER BY p.id_pendaftaran";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_pendaftaran"),
                    String.valueOf(rs.getDate("tanggal_daftar")),
                    rs.getString("nim"),
                    rs.getString("nama_peserta"),
                    rs.getString("nama_kelas"),
                    rs.getString("nama_kursus"),
                    rs.getString("status"),
                    rs.getInt("id_peserta"),
                    rs.getInt("id_kelas")
                });
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat data pendaftaran", e);
        }
    }

<<<<<<< HEAD
    private void cari() {
        String kata = txtCari.getText().trim();
        if (kata.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(kata)));
        }
    }

=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    private void isiFormDariTabel() {
        int viewRow = tabel.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int baris = tabel.convertRowIndexToModel(viewRow);

        idTerpilih = (Integer) model.getValueAt(baris, 0);
        txtTanggal.setText(String.valueOf(model.getValueAt(baris, 1)));
        cmbStatus.setSelectedItem(String.valueOf(model.getValueAt(baris, 6)));
        pilihItem(cmbPeserta, (Integer) model.getValueAt(baris, 7));
        pilihItem(cmbKelas, (Integer) model.getValueAt(baris, 8));
    }

    private void pilihItem(JComboBox<Item> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).id == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void bersihkan() {
        idTerpilih = null;
        if (cmbPeserta.getItemCount() > 0) {
            cmbPeserta.setSelectedIndex(0);
        }
        if (cmbKelas.getItemCount() > 0) {
            cmbKelas.setSelectedIndex(0);
        }
        cmbStatus.setSelectedIndex(0);
        txtTanggal.setText(LocalDate.now().toString());
        tabel.clearSelection();
    }

<<<<<<< HEAD
    private Object[] bacaFormValid() {
=======
    private void simpan() {
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        Item peserta = (Item) cmbPeserta.getSelectedItem();
        Item kelas = (Item) cmbKelas.getSelectedItem();
        Object statusPilihan = cmbStatus.getSelectedItem();
        String status = (statusPilihan == null)
                ? "" : statusPilihan.toString().trim();

        if (peserta == null || kelas == null) {
            peringatan("Data peserta dan kelas harus tersedia dulu.");
<<<<<<< HEAD
            return null;
=======
            return;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        }

        if (status.isEmpty()) {
            peringatan("Status tidak boleh kosong.");
<<<<<<< HEAD
            return null;
=======
            return;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        }

        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(txtTanggal.getText().trim());
        } catch (DateTimeParseException e) {
            peringatan("Tanggal harus berformat yyyy-MM-dd, "
                    + "contoh: 2026-11-25.");
            txtTanggal.requestFocus();
<<<<<<< HEAD
            return null;
        }
        return new Object[]{peserta.id, kelas.id, tanggal, status};
    }

    private void simpan() {
        Object[] data = bacaFormValid();
        if (data == null) {
            return;
        }

        String sql = "INSERT INTO pendaftaran "
                + "(id_peserta, id_kelas, tanggal_daftar, status) "
                + "VALUES (?, ?, ?, ?)";
=======
            return;
        }

        String sql = (idTerpilih == null)
                ? "INSERT INTO pendaftaran "
                + "(id_peserta, id_kelas, tanggal_daftar, status) "
                + "VALUES (?, ?, ?, ?)"
                : "UPDATE pendaftaran SET id_peserta = ?, id_kelas = ?, "
                + "tanggal_daftar = ?, status = ? WHERE id_pendaftaran = ?";
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

<<<<<<< HEAD
            ps.setInt(1, (Integer) data[0]);
            ps.setInt(2, (Integer) data[1]);
            ps.setDate(3, Date.valueOf((LocalDate) data[2]));
            ps.setString(4, (String) data[3]);
            ps.executeUpdate();

            info("Data pendaftaran berhasil disimpan.");
=======
            ps.setInt(1, peserta.id);
            ps.setInt(2, kelas.id);
            ps.setDate(3, Date.valueOf(tanggal));
            ps.setString(4, status);
            if (idTerpilih != null) {
                ps.setInt(5, idTerpilih);
            }
            ps.executeUpdate();

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menyimpan data pendaftaran", e);
        }
    }

<<<<<<< HEAD
    private void ubah() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        Object[] data = bacaFormValid();
        if (data == null) {
            return;
        }

        String sql = "UPDATE pendaftaran SET id_peserta = ?, id_kelas = ?, "
                + "tanggal_daftar = ?, status = ? WHERE id_pendaftaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, (Integer) data[0]);
            ps.setInt(2, (Integer) data[1]);
            ps.setDate(3, Date.valueOf((LocalDate) data[2]));
            ps.setString(4, (String) data[3]);
            ps.setInt(5, idTerpilih);
            ps.executeUpdate();

            info("Data pendaftaran berhasil diubah.");
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal mengubah data pendaftaran", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
=======
    private void hapus() {
        if (idTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data di tabel terlebih dahulu.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus pendaftaran dengan ID " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM pendaftaran WHERE id_pendaftaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTerpilih);
            ps.executeUpdate();

<<<<<<< HEAD
            info("Data pendaftaran berhasil dihapus.");
=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this,
<<<<<<< HEAD
                    "Pendaftaran ini sudah punya data pembayaran/kehadiran, "
=======
                    "Pendaftaran ini sudah punya data pembayaran, "
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
                    + "jadi tidak bisa dihapus.",
                    "Tidak bisa dihapus", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilError("Gagal menghapus data pendaftaran", e);
        }
    }

<<<<<<< HEAD
    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan,
                "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan,
                "Validasi", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilError(String pesan, SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this,
                pesan + ":\n" + e.getMessage(),
                "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
