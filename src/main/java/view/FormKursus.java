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
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.text.NumberFormat;
import java.util.Locale;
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
import util.FormStyle;

/**
 * Master Data Kursus: tampil, cari, tambah, ubah, hapus.
=======
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Master Data Kursus: tampil, tambah, ubah, hapus.
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
 * Tabel: kursus(id_kursus, kode_kursus, nama_kursus, level, biaya).
 */
public class FormKursus extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Kode", "Nama Kursus", "Level", "Biaya"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
<<<<<<< HEAD
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JComboBox<String> cmbLevel = new JComboBox<>(
            new String[]{"Beginner", "Intermediate", "Advanced"});
    private final JTextField txtBiaya = new JTextField();
    private final JTextField txtCari = new JTextField(18);
=======

    private final JTextField txtKode = new JTextField(8);
    private final JTextField txtNama = new JTextField(18);
    private final JComboBox<String> cmbLevel = new JComboBox<>(
            new String[]{"Beginner", "Intermediate", "Advanced"});
    private final JTextField txtBiaya = new JTextField(10);
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d

    private final NumberFormat formatRupiah =
            NumberFormat.getIntegerInstance(new Locale("id", "ID"));

<<<<<<< HEAD
    // null = belum ada baris dipilih
    private Integer idTerpilih = null;

    public FormKursus() {
        setTitle("Master Data Kursus - SIKURSUS Desktop");
        setSize(1100, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        FormStyle.pasangIkon(this);

        cmbLevel.setEditable(true);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(FormStyle.buatHeader("Master Data Kursus"), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelData(), BorderLayout.CENTER);
        root.add(isi, BorderLayout.CENTER);
        add(root);

=======
    // null = mode tambah, selain itu = mode ubah data yang dipilih
    private Integer idTerpilih = null;

    public FormKursus() {
        setTitle("Master Data Kursus");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("MASTER DATA KURSUS");
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setHorizontalAlignment(SwingConstants.CENTER);

        cmbLevel.setEditable(true);

        // ----- form input -----
        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelInput.add(new JLabel("Kode:"));
        panelInput.add(txtKode);
        panelInput.add(new JLabel("Nama:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Level:"));
        panelInput.add(cmbLevel);
        panelInput.add(new JLabel("Biaya (Rp):"));
        panelInput.add(txtBiaya);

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

        muatData();
    }

<<<<<<< HEAD
    private JPanel buatPanelForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Kursus"));

        FormStyle.tambahBaris(form, 0, "Kode Kursus", txtKode);
        FormStyle.tambahBaris(form, 1, "Nama Kursus", txtNama);
        FormStyle.tambahBaris(form, 2, "Level", cmbLevel);
        FormStyle.tambahBaris(form, 3, "Biaya (Rp)", txtBiaya);

        JButton btnSimpan = FormStyle.buatTombol("Simpan", FormStyle.BIRU_MUDA);
        JButton btnUbah = FormStyle.buatTombol("Ubah", FormStyle.BIRU);
        JButton btnHapus = FormStyle.buatTombol("Hapus", FormStyle.MERAH);
        JButton btnReset = FormStyle.buatTombol("Reset", FormStyle.ABU);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnReset);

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
        return form;
    }

    private JPanel buatPanelData() {
        JPanel data = new JPanel(new BorderLayout(0, 8));
        data.setBorder(BorderFactory.createTitledBorder("Data Kursus"));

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
        tabel.getColumnModel().getColumn(0).setPreferredWidth(50);

        data.add(atas, BorderLayout.NORTH);
        data.add(new JScrollPane(tabel), BorderLayout.CENTER);

        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());
        btnRefresh.addActionListener(e -> {
            txtCari.setText("");
            sorter.setRowFilter(null);
            muatData();
        });
        return data;
    }

=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    private void muatData() {
        model.setRowCount(0);

        String sql = "SELECT id_kursus, kode_kursus, nama_kursus, level, biaya "
                + "FROM kursus ORDER BY id_kursus";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_kursus"),
                    rs.getString("kode_kursus"),
                    rs.getString("nama_kursus"),
                    rs.getString("level"),
                    formatRupiah.format(rs.getBigDecimal("biaya").longValue())
                });
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat data kursus", e);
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

    private void isiFormDariTabel() {
        int viewRow = tabel.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int baris = tabel.convertRowIndexToModel(viewRow);
=======
    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return;
        }
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        idTerpilih = (Integer) model.getValueAt(baris, 0);
        txtKode.setText(String.valueOf(model.getValueAt(baris, 1)));
        txtNama.setText(String.valueOf(model.getValueAt(baris, 2)));
        cmbLevel.setSelectedItem(String.valueOf(model.getValueAt(baris, 3)));

<<<<<<< HEAD
=======
        // "500.000" -> "500000" (aman untuk format angka apa pun)
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        String biaya = String.valueOf(model.getValueAt(baris, 4))
                .replaceAll("[^0-9]", "");
        txtBiaya.setText(biaya);
    }

    private void bersihkan() {
        idTerpilih = null;
        txtKode.setText("");
        txtNama.setText("");
        cmbLevel.setSelectedIndex(0);
        txtBiaya.setText("");
        tabel.clearSelection();
        txtKode.requestFocus();
    }

<<<<<<< HEAD
    private Object[] bacaFormValid() {
=======
    private void simpan() {
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        Object levelPilihan = cmbLevel.getSelectedItem();
        String level = (levelPilihan == null)
                ? "" : levelPilihan.toString().trim();
        String biayaTeks = txtBiaya.getText().trim()
                .replace(".", "").replace(",", "");

        if (kode.isEmpty() || nama.isEmpty() || level.isEmpty()) {
            peringatan("Kode, nama, dan level wajib diisi.");
<<<<<<< HEAD
            return null;
=======
            return;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        }

        BigDecimal biaya;
        try {
            biaya = new BigDecimal(biayaTeks);
        } catch (NumberFormatException e) {
            peringatan("Biaya harus berupa angka, contoh: 500000.");
            txtBiaya.requestFocus();
<<<<<<< HEAD
            return null;
=======
            return;
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        }

        if (biaya.signum() < 0) {
            peringatan("Biaya tidak boleh negatif.");
            txtBiaya.requestFocus();
<<<<<<< HEAD
            return null;
        }
        return new Object[]{kode, nama, level, biaya};
    }

    private void simpan() {
        Object[] data = bacaFormValid();
        if (data == null) {
            return;
        }

        String sql = "INSERT INTO kursus (kode_kursus, nama_kursus, level, biaya) "
                + "VALUES (?, ?, ?, ?)";
=======
            return;
        }

        String sql = (idTerpilih == null)
                ? "INSERT INTO kursus "
                + "(kode_kursus, nama_kursus, level, biaya) VALUES (?, ?, ?, ?)"
                : "UPDATE kursus SET kode_kursus = ?, nama_kursus = ?, "
                + "level = ?, biaya = ? WHERE id_kursus = ?";
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

<<<<<<< HEAD
            ps.setString(1, (String) data[0]);
            ps.setString(2, (String) data[1]);
            ps.setString(3, (String) data[2]);
            ps.setBigDecimal(4, (BigDecimal) data[3]);
            ps.executeUpdate();

            info("Data kursus berhasil disimpan.");
=======
            ps.setString(1, kode);
            ps.setString(2, nama);
            ps.setString(3, level);
            ps.setBigDecimal(4, biaya);
            if (idTerpilih != null) {
                ps.setInt(5, idTerpilih);
            }
            ps.executeUpdate();

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menyimpan data kursus", e);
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

        String sql = "UPDATE kursus SET kode_kursus = ?, nama_kursus = ?, "
                + "level = ?, biaya = ? WHERE id_kursus = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, (String) data[0]);
            ps.setString(2, (String) data[1]);
            ps.setString(3, (String) data[2]);
            ps.setBigDecimal(4, (BigDecimal) data[3]);
            ps.setInt(5, idTerpilih);
            ps.executeUpdate();

            info("Data kursus berhasil diubah.");
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal mengubah data kursus", e);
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
                "Hapus kursus \"" + txtNama.getText() + "\"?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM kursus WHERE id_kursus = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTerpilih);
            ps.executeUpdate();

<<<<<<< HEAD
            info("Data kursus berhasil dihapus.");
=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this,
                    "Kursus ini masih dipakai di data kelas, "
                    + "jadi tidak bisa dihapus.",
                    "Tidak bisa dihapus", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilError("Gagal menghapus data kursus", e);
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
