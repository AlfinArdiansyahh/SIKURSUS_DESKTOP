package view;

import config.Database;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.regex.Pattern;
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
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import util.FormStyle;

/**
 * Master Data Kelas: tampil, cari, tambah, ubah, hapus.
 * Tabel: kelas(id_kelas, nama_kelas, id_kursus, id_instruktur).
 */
public class FormKelas extends JFrame {

    /** Item combo box: menyimpan id, menampilkan nama. */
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

    // Kolom 4 dan 5 (id_kursus, id_instruktur) disimpan di model tapi
    // disembunyikan dari tampilan tabel.
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Kelas", "Kursus", "Instruktur",
                "id_kursus", "id_instruktur"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final JTextField txtNama = new JTextField();
    private final JComboBox<Item> cmbKursus = new JComboBox<>();
    private final JComboBox<Item> cmbInstruktur = new JComboBox<>();
    private final JTextField txtCari = new JTextField(18);

    // null = belum ada baris dipilih
    private Integer idTerpilih = null;

    public FormKelas() {
        setTitle("Master Data Kelas - SIKURSUS Desktop");
        setSize(1100, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        FormStyle.pasangIkon(this);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(FormStyle.buatHeader("Master Data Kelas"), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelData(), BorderLayout.CENTER);
        root.add(isi, BorderLayout.CENTER);
        add(root);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });

        muatCombo();
        muatData();
    }

    private JPanel buatPanelForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Kelas"));

        FormStyle.tambahBaris(form, 0, "Nama Kelas", txtNama);
        FormStyle.tambahBaris(form, 1, "Kursus", cmbKursus);
        FormStyle.tambahBaris(form, 2, "Instruktur", cmbInstruktur);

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
        c.gridy = 3;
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
        data.setBorder(BorderFactory.createTitledBorder("Data Kelas"));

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
        tabel.removeColumn(tabel.getColumnModel().getColumn(5));
        tabel.removeColumn(tabel.getColumnModel().getColumn(4));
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

    private void muatCombo() {
        cmbKursus.removeAllItems();
        cmbInstruktur.removeAllItems();

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement()) {

            try (ResultSet rs = st.executeQuery(
                    "SELECT id_kursus, nama_kursus FROM kursus "
                    + "ORDER BY nama_kursus")) {
                while (rs.next()) {
                    cmbKursus.addItem(new Item(
                            rs.getInt("id_kursus"),
                            rs.getString("nama_kursus")));
                }
            }

            try (ResultSet rs = st.executeQuery(
                    "SELECT id_instruktur, nama FROM instruktur "
                    + "ORDER BY nama")) {
                while (rs.next()) {
                    cmbInstruktur.addItem(new Item(
                            rs.getInt("id_instruktur"),
                            rs.getString("nama")));
                }
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat pilihan kursus/instruktur", e);
        }
    }

    private void muatData() {
        model.setRowCount(0);

        String sql = "SELECT kl.id_kelas, kl.nama_kelas, "
                + "k.nama_kursus, i.nama AS nama_instruktur, "
                + "kl.id_kursus, kl.id_instruktur "
                + "FROM kelas kl "
                + "JOIN kursus k ON k.id_kursus = kl.id_kursus "
                + "JOIN instruktur i ON i.id_instruktur = kl.id_instruktur "
                + "ORDER BY kl.id_kelas";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_kelas"),
                    rs.getString("nama_kelas"),
                    rs.getString("nama_kursus"),
                    rs.getString("nama_instruktur"),
                    rs.getInt("id_kursus"),
                    rs.getInt("id_instruktur")
                });
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat data kelas", e);
        }
    }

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

        idTerpilih = (Integer) model.getValueAt(baris, 0);
        txtNama.setText(String.valueOf(model.getValueAt(baris, 1)));
        pilihItem(cmbKursus, (Integer) model.getValueAt(baris, 4));
        pilihItem(cmbInstruktur, (Integer) model.getValueAt(baris, 5));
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
        txtNama.setText("");
        if (cmbKursus.getItemCount() > 0) {
            cmbKursus.setSelectedIndex(0);
        }
        if (cmbInstruktur.getItemCount() > 0) {
            cmbInstruktur.setSelectedIndex(0);
        }
        tabel.clearSelection();
        txtNama.requestFocus();
    }

    private Object[] bacaFormValid() {
        String nama = txtNama.getText().trim();
        Item kursus = (Item) cmbKursus.getSelectedItem();
        Item instruktur = (Item) cmbInstruktur.getSelectedItem();

        if (nama.isEmpty()) {
            peringatan("Nama kelas tidak boleh kosong.");
            txtNama.requestFocus();
            return null;
        }

        if (kursus == null || instruktur == null) {
            peringatan("Data kursus dan instruktur harus diisi dulu "
                    + "sebelum membuat kelas.");
            return null;
        }
        return new Object[]{nama, kursus.id, instruktur.id};
    }

    private void simpan() {
        Object[] data = bacaFormValid();
        if (data == null) {
            return;
        }

        String sql = "INSERT INTO kelas (nama_kelas, id_kursus, id_instruktur) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, (String) data[0]);
            ps.setInt(2, (Integer) data[1]);
            ps.setInt(3, (Integer) data[2]);
            ps.executeUpdate();

            info("Data kelas berhasil disimpan.");
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menyimpan data kelas", e);
        }
    }

    private void ubah() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        Object[] data = bacaFormValid();
        if (data == null) {
            return;
        }

        String sql = "UPDATE kelas SET nama_kelas = ?, id_kursus = ?, "
                + "id_instruktur = ? WHERE id_kelas = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, (String) data[0]);
            ps.setInt(2, (Integer) data[1]);
            ps.setInt(3, (Integer) data[2]);
            ps.setInt(4, idTerpilih);
            ps.executeUpdate();

            info("Data kelas berhasil diubah.");
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal mengubah data kelas", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus kelas \"" + txtNama.getText() + "\"?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM kelas WHERE id_kelas = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTerpilih);
            ps.executeUpdate();

            info("Data kelas berhasil dihapus.");
            bersihkan();
            muatData();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this,
                    "Kelas ini sudah punya data pendaftaran, "
                    + "jadi tidak bisa dihapus.",
                    "Tidak bisa dihapus", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilError("Gagal menghapus data kelas", e);
        }
    }

    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan,
                "Informasi", JOptionPane.INFORMATION_MESSAGE);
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
