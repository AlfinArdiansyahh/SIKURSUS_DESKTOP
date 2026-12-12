package view;

<<<<<<< HEAD
import dao.PembayaranDAO;
import dao.PembayaranDAO.PendaftaranOption;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
=======
import config.Database;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
import java.time.format.DateTimeParseException;
import java.util.Locale;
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
import javax.swing.ListSelectionModel;
<<<<<<< HEAD
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.Pembayaran;
import report.ReportService;

/**
 * Transaksi Pembayaran: tampil, cari, tambah, ubah, hapus,
 * cetak semua / per periode, dan cetak kuitansi.
 * Tabel: pembayaran(id_pembayaran, id_pendaftaran, tanggal_bayar,
 *                   nominal, metode, status).
 * Akses database dilakukan melalui {@link PembayaranDAO}.
 */
public class FormPembayaran extends JFrame {

    private static final Color BIRU_HEADER = new Color(0x0D, 0x5C, 0xFF);
    private static final Color BIRU_MUDA = new Color(0x3F, 0xA0, 0xFF);
    private static final Color BIRU = new Color(0x0A, 0x5C, 0xF5);
    private static final Color MERAH = new Color(0xFA, 0x70, 0x5E);
    private static final Color ABU = new Color(0x6C, 0x7F, 0xA0);
    private static final Color HIJAU = new Color(0x00, 0xB8, 0x94);

    private static final Font FONT_LABEL = new Font("Arial", Font.BOLD, 13);

    // Kolom: ID, Pendaftaran, Peserta, Kelas, Tanggal, Nominal, Metode, Status
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Pendaftaran", "Peserta", "Kelas",
                "Tanggal", "Nominal", "Metode", "Status", "jam"}, 0) {
=======
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Transaksi Pembayaran: tampil, tambah, ubah, hapus.
 * Tabel: pembayaran(id_pembayaran, id_pendaftaran, tanggal_bayar,
 *                   nominal, metode, status).
 * Pendaftaran dipilih lewat combo box.
 */
public class FormPembayaran extends JFrame {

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

    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Kolom 8 (id_pendaftaran) disimpan di model tapi disembunyikan.
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Tgl Bayar", "NIM", "Peserta", "Kelas",
                "Nominal", "Metode", "Status", "id_pendaftaran"}, 0) {
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
<<<<<<< HEAD
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final PembayaranDAO dao = new PembayaranDAO();

    private final JComboBox<PendaftaranOption> cmbPendaftaran = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField();
    private final JTextField txtNominal = new JTextField();
    private final JComboBox<String> cmbMetode = new JComboBox<>(
            new String[]{"TRANSFER", "QRIS", "TUNAI", "E-WALLET"});
    private final JComboBox<String> cmbStatus = new JComboBox<>(
            new String[]{"LUNAS", "BELUM LUNAS", "PENDING"});

    private final JTextField txtCari = new JTextField(14);
    private final JTextField txtAwal = new JTextField(8);
    private final JTextField txtAkhir = new JTextField(8);

    // null = belum ada baris dipilih
    private Integer idTerpilih = null;
    // jam asli data terpilih, dipertahankan saat Ubah
    private LocalTime jamTerpilih = null;

    public FormPembayaran() {
        setTitle("Transaksi Pembayaran - SIKURSUS Desktop");
        setSize(1100, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        cmbMetode.setEditable(true);
        cmbStatus.setEditable(true);
        txtTanggal.setText(LocalDate.now().toString());
        txtAwal.setText(LocalDate.now().toString());
        txtAkhir.setText(LocalDate.now().toString());

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(buatHeader(), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelData(), BorderLayout.CENTER);
        root.add(isi, BorderLayout.CENTER);
        add(root);

=======

    private final JComboBox<Item> cmbPendaftaran = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField(13);
    private final JTextField txtNominal = new JTextField(9);
    private final JComboBox<String> cmbMetode = new JComboBox<>(
            new String[]{"Transfer", "Tunai", "E-Wallet"});
    private final JComboBox<String> cmbStatus = new JComboBox<>(
            new String[]{"Lunas", "Belum Lunas", "Pending"});

    private final NumberFormat formatRupiah =
            NumberFormat.getIntegerInstance(new Locale("id", "ID"));

    // null = mode tambah, selain itu = mode ubah data yang dipilih
    private Integer idTerpilih = null;

    public FormPembayaran() {
        setTitle("Pembayaran");
        setSize(1050, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("PEMBAYARAN");
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setHorizontalAlignment(SwingConstants.CENTER);

        cmbMetode.setEditable(true);
        cmbStatus.setEditable(true);
        txtTanggal.setText(LocalDateTime.now().format(FORMAT_TANGGAL));

        // ----- form input -----
        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelInput.add(new JLabel("Pendaftaran:"));
        panelInput.add(cmbPendaftaran);
        panelInput.add(new JLabel("Tanggal (yyyy-MM-dd HH:mm):"));
        panelInput.add(txtTanggal);
        panelInput.add(new JLabel("Nominal (Rp):"));
        panelInput.add(txtNominal);
        panelInput.add(new JLabel("Metode:"));
        panelInput.add(cmbMetode);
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
        tabel.removeColumn(tabel.getColumnModel().getColumn(8));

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
    // ------------------------------------------------------------------
    // Susunan tampilan
    // ------------------------------------------------------------------

    private JPanel buatHeader() {
        JLabel judul = new JLabel("Transaksi Pembayaran", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setForeground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BIRU_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(22, 10, 22, 10));
        header.add(judul, BorderLayout.CENTER);
        return header;
    }

    private JPanel buatPanelForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Pembayaran"));

        tambahBaris(form, 0, "Pendaftar", cmbPendaftaran);
        tambahBaris(form, 1, "Tanggal Bayar (yyyy-MM-dd)", txtTanggal);
        tambahBaris(form, 2, "Nominal", txtNominal);
        tambahBaris(form, 3, "Metode", cmbMetode);
        tambahBaris(form, 4, "Status", cmbStatus);

        JButton btnSimpan = buatTombol("Simpan", BIRU_MUDA);
        JButton btnUbah = buatTombol("Ubah", BIRU);
        JButton btnHapus = buatTombol("Hapus", MERAH);
        JButton btnReset = buatTombol("Reset", ABU);
        JButton btnSemua = buatTombol("Cetak Semua", HIJAU);
        JButton btnKuitansi = buatTombol("Cetak Kuitansi", HIJAU);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnReset);
        tombol.add(btnSemua);
        tombol.add(btnKuitansi);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(tombol, c);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> bersihkan());
        btnSemua.addActionListener(e -> cetakSemua());
        btnKuitansi.addActionListener(e -> cetakKuitansi());
        return form;
    }

    private void tambahBaris(JPanel panel, int baris, String teks,
            java.awt.Component input) {
        JLabel label = new JLabel(teks);
        label.setFont(FONT_LABEL);

        GridBagConstraints kiri = new GridBagConstraints();
        kiri.gridx = 0;
        kiri.gridy = baris;
        kiri.anchor = GridBagConstraints.WEST;
        kiri.insets = new Insets(6, 8, 6, 20);
        panel.add(label, kiri);

        GridBagConstraints kanan = new GridBagConstraints();
        kanan.gridx = 1;
        kanan.gridy = baris;
        kanan.weightx = 1;
        kanan.fill = GridBagConstraints.HORIZONTAL;
        kanan.insets = new Insets(6, 0, 6, 8);
        input.setFont(FONT_LABEL);
        if (input instanceof JTextField) {
            input.setFont(new Font("Arial", Font.PLAIN, 13));
        }
        panel.add(input, kanan);
    }

    private JPanel buatPanelData() {
        JPanel data = new JPanel(new BorderLayout(0, 8));
        data.setBorder(BorderFactory.createTitledBorder("Data Pembayaran"));

        JButton btnCari = buatTombol("Cari", HIJAU);
        JButton btnPeriode = buatTombol("Cetak Periode", HIJAU);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        atas.add(labelTebal("Cari"));
        atas.add(txtCari);
        atas.add(btnCari);
        atas.add(labelTebal("Awal"));
        atas.add(txtAwal);
        atas.add(labelTebal("Akhir"));
        atas.add(txtAkhir);
        atas.add(btnPeriode);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(26);
        tabel.setRowSorter(sorter);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);
        tabel.removeColumn(tabel.getColumnModel().getColumn(8)); // kolom jam disembunyikan
        tabel.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(90);

        data.add(atas, BorderLayout.NORTH);
        data.add(new JScrollPane(tabel), BorderLayout.CENTER);

        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());
        btnPeriode.addActionListener(e -> cetakPeriode());
        return data;
    }

    private JLabel labelTebal(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(FONT_LABEL);
        return l;
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setBackground(warna);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(Math.max(115, teks.length() * 11 + 40), 42));
        return b;
    }

    // ------------------------------------------------------------------
    // Data
    // ------------------------------------------------------------------

    private void muatCombo() {
        cmbPendaftaran.removeAllItems();
        try {
            for (PendaftaranOption option : dao.findPendaftaranOptions()) {
                cmbPendaftaran.addItem(option);
            }
        } catch (SQLException e) {
            tampilError("Gagal memuat pilihan pendaftar", e);
=======
    private void muatCombo() {
        cmbPendaftaran.removeAllItems();

        String sql = "SELECT p.id_pendaftaran, ps.nim, ps.nama, kl.nama_kelas "
                + "FROM pendaftaran p "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "ORDER BY p.id_pendaftaran";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                cmbPendaftaran.addItem(new Item(
                        rs.getInt("id_pendaftaran"),
                        "#" + rs.getInt("id_pendaftaran") + " - "
                        + rs.getString("nim") + " - "
                        + rs.getString("nama") + " ("
                        + rs.getString("nama_kelas") + ")"));
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat pilihan pendaftaran", e);
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        }
    }

    private void muatData() {
        model.setRowCount(0);
<<<<<<< HEAD
        try {
            for (Pembayaran b : dao.findAll()) {
                LocalDateTime waktu = b.getTanggalBayar();
                model.addRow(new Object[]{
                    b.getIdPembayaran(),
                    b.getIdPendaftaran(),
                    b.getNamaPeserta(),
                    b.getNamaKelas(),
                    waktu == null ? "" : waktu.toLocalDate().toString(),
                    b.getNominal() == null ? "0.00"
                            : b.getNominal().setScale(2).toPlainString(),
                    b.getMetode() == null ? ""
                            : b.getMetode().toUpperCase(Locale.ROOT),
                    b.getStatus() == null ? ""
                            : b.getStatus().toUpperCase(Locale.ROOT),
                    waktu == null ? null : waktu.toLocalTime()
                });
            }
=======

        String sql = "SELECT b.id_pembayaran, b.tanggal_bayar, ps.nim, "
                + "ps.nama AS nama_peserta, kl.nama_kelas, b.nominal, "
                + "b.metode, b.status, b.id_pendaftaran "
                + "FROM pembayaran b "
                + "JOIN pendaftaran p ON p.id_pendaftaran = b.id_pendaftaran "
                + "JOIN peserta ps ON ps.id_peserta = p.id_peserta "
                + "JOIN kelas kl ON kl.id_kelas = p.id_kelas "
                + "ORDER BY b.id_pembayaran";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp waktu = rs.getTimestamp("tanggal_bayar");

                model.addRow(new Object[]{
                    rs.getInt("id_pembayaran"),
                    waktu == null ? "" : waktu.toLocalDateTime()
                            .format(FORMAT_TANGGAL),
                    rs.getString("nim"),
                    rs.getString("nama_peserta"),
                    rs.getString("nama_kelas"),
                    formatRupiah.format(rs.getBigDecimal("nominal").longValue()),
                    rs.getString("metode"),
                    rs.getString("status"),
                    rs.getInt("id_pendaftaran")
                });
            }

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        } catch (SQLException e) {
            tampilError("Gagal memuat data pembayaran", e);
        }
    }

<<<<<<< HEAD
    private void cari() {
        String kata = txtCari.getText().trim();
        if (kata.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(kata)));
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
<<<<<<< HEAD
        txtTanggal.setText(String.valueOf(model.getValueAt(baris, 4)));
        txtNominal.setText(String.valueOf(model.getValueAt(baris, 5)));
        cmbMetode.setSelectedItem(String.valueOf(model.getValueAt(baris, 6)));
        cmbStatus.setSelectedItem(String.valueOf(model.getValueAt(baris, 7)));

        int idPendaftaran = (Integer) model.getValueAt(baris, 1);
        for (int i = 0; i < cmbPendaftaran.getItemCount(); i++) {
            if (cmbPendaftaran.getItemAt(i).getIdPendaftaran() == idPendaftaran) {
=======
        txtTanggal.setText(String.valueOf(model.getValueAt(baris, 1)));

        // "500.000" -> "500000" (aman untuk format angka apa pun)
        txtNominal.setText(String.valueOf(model.getValueAt(baris, 5))
                .replaceAll("[^0-9]", ""));

        cmbMetode.setSelectedItem(String.valueOf(model.getValueAt(baris, 6)));
        cmbStatus.setSelectedItem(String.valueOf(model.getValueAt(baris, 7)));

        int idPendaftaran = (Integer) model.getValueAt(baris, 8);
        for (int i = 0; i < cmbPendaftaran.getItemCount(); i++) {
            if (cmbPendaftaran.getItemAt(i).id == idPendaftaran) {
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
                cmbPendaftaran.setSelectedIndex(i);
                break;
            }
        }
    }

    private void bersihkan() {
        idTerpilih = null;
        if (cmbPendaftaran.getItemCount() > 0) {
            cmbPendaftaran.setSelectedIndex(0);
        }
        cmbMetode.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        txtNominal.setText("");
<<<<<<< HEAD
        txtTanggal.setText(LocalDate.now().toString());
        tabel.clearSelection();
    }

    // ------------------------------------------------------------------
    // Aksi
    // ------------------------------------------------------------------

    /** Simpan = tambah data baru. */
    private void simpan() {
        Pembayaran p = bacaForm(0, LocalTime.now().withNano(0));
        if (p == null) {
            return;
        }
        try {
            dao.insert(p);
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal menyimpan data pembayaran", e);
        }
    }

    /** Ubah = perbarui data yang dipilih di tabel. */
    private void ubah() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        int baris = tabel.convertRowIndexToModel(tabel.getSelectedRow());
        Object jam = model.getValueAt(baris, 8);
        LocalTime jamAsli = jam instanceof LocalTime
                ? (LocalTime) jam : LocalTime.now().withNano(0);

        Pembayaran p = bacaForm(idTerpilih, jamAsli);
        if (p == null) {
            return;
        }
        try {
            dao.update(p);
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal mengubah data pembayaran", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus pembayaran dengan ID " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.delete(idTerpilih);
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal menghapus data pembayaran", e);
        }
    }

    /** Validasi isian form; mengembalikan null jika ada yang tidak valid. */
    private Pembayaran bacaForm(int id, LocalTime jam) {
        PendaftaranOption pendaftaran =
                (PendaftaranOption) cmbPendaftaran.getSelectedItem();
        Object metodePilihan = cmbMetode.getSelectedItem();
        Object statusPilihan = cmbStatus.getSelectedItem();
        String metode = metodePilihan == null
                ? "" : metodePilihan.toString().trim();
        String status = statusPilihan == null
=======
        txtTanggal.setText(LocalDateTime.now().format(FORMAT_TANGGAL));
        tabel.clearSelection();
    }

    private void simpan() {
        Item pendaftaran = (Item) cmbPendaftaran.getSelectedItem();
        Object metodePilihan = cmbMetode.getSelectedItem();
        Object statusPilihan = cmbStatus.getSelectedItem();
        String metode = (metodePilihan == null)
                ? "" : metodePilihan.toString().trim();
        String status = (statusPilihan == null)
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
                ? "" : statusPilihan.toString().trim();

        if (pendaftaran == null) {
            peringatan("Belum ada data pendaftaran. "
                    + "Isi data pendaftaran terlebih dahulu.");
<<<<<<< HEAD
            return null;
        }
        if (metode.isEmpty() || status.isEmpty()) {
            peringatan("Metode dan status wajib diisi.");
            return null;
        }

        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(txtTanggal.getText().trim());
        } catch (DateTimeParseException e) {
            peringatan("Tanggal harus berformat yyyy-MM-dd, "
                    + "contoh: 2026-11-25.");
            txtTanggal.requestFocus();
            return null;
        }

        BigDecimal nominal;
        try {
            nominal = new BigDecimal(txtNominal.getText().trim());
        } catch (NumberFormatException e) {
            peringatan("Nominal harus berupa angka, contoh: 500000 atau 500000.00.");
            txtNominal.requestFocus();
            return null;
        }
        if (nominal.signum() <= 0) {
            peringatan("Nominal harus lebih besar dari 0.");
            txtNominal.requestFocus();
            return null;
        }

        return new Pembayaran(id, pendaftaran.getIdPendaftaran(),
                tanggal.atTime(jam), nominal, metode, status);
    }

    private void cetakSemua() {
        ReportService.tampilkanLaporanPembayaran(
                LocalDate.of(2000, 1, 1), LocalDate.of(2100, 12, 31));
    }

    private void cetakPeriode() {
        LocalDate awal;
        LocalDate akhir;
        try {
            awal = LocalDate.parse(txtAwal.getText().trim());
            akhir = LocalDate.parse(txtAkhir.getText().trim());
        } catch (DateTimeParseException e) {
            peringatan("Format tanggal Awal/Akhir harus yyyy-MM-dd, "
                    + "contoh: 2026-11-30.");
            return;
        }
        if (akhir.isBefore(awal)) {
            peringatan("Tanggal akhir tidak boleh sebelum tanggal awal.");
            return;
        }
        ReportService.tampilkanLaporanPembayaran(awal, akhir);
    }

    /** Cetak kuitansi hanya untuk pembayaran yang dipilih di tabel. */
    private void cetakKuitansi() {
        int viewRow = tabel.getSelectedRow();
        if (viewRow < 0) {
            info("Pilih satu pembayaran pada tabel terlebih dahulu.");
            return;
        }
        int baris = tabel.convertRowIndexToModel(viewRow);
        int idPembayaran = (Integer) model.getValueAt(baris, 0);
        ReportService.tampilkanKuitansi(idPembayaran);
    }

    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan,
                "Informasi", JOptionPane.INFORMATION_MESSAGE);
=======
            return;
        }

        if (metode.isEmpty() || status.isEmpty()) {
            peringatan("Metode dan status wajib diisi.");
            return;
        }

        LocalDateTime waktu;
        try {
            waktu = LocalDateTime.parse(
                    txtTanggal.getText().trim(), FORMAT_TANGGAL);
        } catch (DateTimeParseException e) {
            peringatan("Tanggal harus berformat yyyy-MM-dd HH:mm, "
                    + "contoh: 2026-11-25 14:30.");
            txtTanggal.requestFocus();
            return;
        }

        String nominalTeks = txtNominal.getText().trim()
                .replace(".", "").replace(",", "");
        BigDecimal nominal;
        try {
            nominal = new BigDecimal(nominalTeks);
        } catch (NumberFormatException e) {
            peringatan("Nominal harus berupa angka, contoh: 500000.");
            txtNominal.requestFocus();
            return;
        }

        if (nominal.signum() <= 0) {
            peringatan("Nominal harus lebih besar dari 0.");
            txtNominal.requestFocus();
            return;
        }

        String sql = (idTerpilih == null)
                ? "INSERT INTO pembayaran "
                + "(id_pendaftaran, tanggal_bayar, nominal, metode, status) "
                + "VALUES (?, ?, ?, ?, ?)"
                : "UPDATE pembayaran SET id_pendaftaran = ?, "
                + "tanggal_bayar = ?, nominal = ?, metode = ?, status = ? "
                + "WHERE id_pembayaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pendaftaran.id);
            ps.setTimestamp(2, Timestamp.valueOf(waktu));
            ps.setBigDecimal(3, nominal);
            ps.setString(4, metode);
            ps.setString(5, status);
            if (idTerpilih != null) {
                ps.setInt(6, idTerpilih);
            }
            ps.executeUpdate();

            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menyimpan data pembayaran", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data di tabel terlebih dahulu.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus pembayaran dengan ID " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM pembayaran WHERE id_pembayaran = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTerpilih);
            ps.executeUpdate();

            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menghapus data pembayaran", e);
        }
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    }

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
}