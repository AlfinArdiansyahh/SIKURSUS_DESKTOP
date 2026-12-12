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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
<<<<<<< HEAD
import java.util.regex.Pattern;
=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
import javax.swing.BorderFactory;
import javax.swing.JButton;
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
 * Master Data Instruktur: tampil, cari, tambah, ubah, hapus.
=======
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Master Data Instruktur: tampil, tambah, ubah, hapus.
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
 * Tabel: instruktur(id_instruktur, nama).
 */
public class FormInstruktur extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Instruktur"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
<<<<<<< HEAD
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final JTextField txtNama = new JTextField();
    private final JTextField txtCari = new JTextField(18);

    // null = belum ada baris dipilih
    private Integer idTerpilih = null;

    public FormInstruktur() {
        setTitle("Master Data Instruktur - SIKURSUS Desktop");
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        FormStyle.pasangIkon(this);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(FormStyle.buatHeader("Master Data Instruktur"), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelData(), BorderLayout.CENTER);
        root.add(isi, BorderLayout.CENTER);
        add(root);

=======
    private final JTextField txtNama = new JTextField(25);

    // null = mode tambah, selain itu = mode ubah data yang dipilih
    private Integer idTerpilih = null;

    public FormInstruktur() {
        setTitle("Master Data Instruktur");
        setSize(700, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("MASTER DATA INSTRUKTUR");
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setHorizontalAlignment(SwingConstants.CENTER);

        // ----- form input -----
        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelInput.add(new JLabel("Nama Instruktur:"));
        panelInput.add(txtNama);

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
        tabel.getColumnModel().getColumn(0).setMaxWidth(80);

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
        form.setBorder(BorderFactory.createTitledBorder("Form Instruktur"));

        FormStyle.tambahBaris(form, 0, "Nama Instruktur", txtNama);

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
        c.gridy = 1;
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
        data.setBorder(BorderFactory.createTitledBorder("Data Instruktur"));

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
        tabel.getColumnModel().getColumn(0).setMaxWidth(90);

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

        String sql = "SELECT id_instruktur, nama FROM instruktur "
                + "ORDER BY id_instruktur";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_instruktur"),
                    rs.getString("nama")
                });
            }

        } catch (SQLException e) {
            tampilError("Gagal memuat data instruktur", e);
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
        txtNama.setText(String.valueOf(model.getValueAt(baris, 1)));
    }

    private void bersihkan() {
        idTerpilih = null;
        txtNama.setText("");
        tabel.clearSelection();
        txtNama.requestFocus();
    }

<<<<<<< HEAD
    private String bacaNamaValid() {
        String nama = txtNama.getText().trim();
=======
    private void simpan() {
        String nama = txtNama.getText().trim();

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nama instruktur tidak boleh kosong.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
<<<<<<< HEAD
            return null;
        }
        return nama;
    }

    private void simpan() {
        String nama = bacaNamaValid();
        if (nama == null) {
            return;
        }

        String sql = "INSERT INTO instruktur (nama) VALUES (?)";
=======
            return;
        }

        String sql = (idTerpilih == null)
                ? "INSERT INTO instruktur (nama) VALUES (?)"
                : "UPDATE instruktur SET nama = ? WHERE id_instruktur = ?";

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
<<<<<<< HEAD
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data instruktur berhasil disimpan.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
=======
            if (idTerpilih != null) {
                ps.setInt(2, idTerpilih);
            }
            ps.executeUpdate();

>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal menyimpan data instruktur", e);
        }
    }

<<<<<<< HEAD
    private void ubah() {
        if (idTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data di tabel terlebih dahulu.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String nama = bacaNamaValid();
        if (nama == null) {
            return;
        }

        String sql = "UPDATE instruktur SET nama = ? WHERE id_instruktur = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.setInt(2, idTerpilih);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data instruktur berhasil diubah.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            bersihkan();
            muatData();

        } catch (SQLException e) {
            tampilError("Gagal mengubah data instruktur", e);
        }
    }

=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
    private void hapus() {
        if (idTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data di tabel terlebih dahulu.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus instruktur \"" + txtNama.getText() + "\"?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM instruktur WHERE id_instruktur = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTerpilih);
            ps.executeUpdate();

<<<<<<< HEAD
            JOptionPane.showMessageDialog(this,
                    "Data instruktur berhasil dihapus.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
=======
>>>>>>> 02b706e7c8743a4eced39091c2650578741f6c6d
            bersihkan();
            muatData();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this,
                    "Instruktur ini masih dipakai di data kelas, "
                    + "jadi tidak bisa dihapus.",
                    "Tidak bisa dihapus", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilError("Gagal menghapus data instruktur", e);
        }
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
