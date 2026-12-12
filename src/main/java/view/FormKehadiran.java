package view;

import dao.KehadiranDAO;
import dao.KehadiranDAO.PendaftaranOption;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.Kehadiran;
import report.ReportService;

/**
 * Modul Kehadiran: tampil, cari, tambah, ubah, hapus, dan cetak laporan.
 * Tabel: kehadiran(id_kehadiran, id_pendaftaran, pertemuan, tanggal,
 *                  status, keterangan).
 * Akses database dilakukan melalui {@link KehadiranDAO}.
 */
public class FormKehadiran extends JFrame {

    private static final Color BIRU_HEADER = new Color(0x0D, 0x5C, 0xFF);
    private static final Color BIRU_MUDA = new Color(0x3F, 0xA0, 0xFF);
    private static final Color BIRU = new Color(0x0A, 0x5C, 0xF5);
    private static final Color MERAH = new Color(0xFA, 0x70, 0x5E);
    private static final Color ABU = new Color(0x6C, 0x7F, 0xA0);
    private static final Color HIJAU = new Color(0x00, 0xB8, 0x94);

    private static final Font FONT_LABEL = new Font("Arial", Font.BOLD, 13);

    // Kolom: ID, ID Daftar, NIM, Peserta, Kelas, Kursus, Pertemuan, Tanggal, Status, Keterangan
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Pendaftaran", "NIM", "Peserta", "Kelas",
                "Kursus", "Pertemuan", "Tanggal", "Status", "Keterangan"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final KehadiranDAO dao = new KehadiranDAO();

    private final JComboBox<PendaftaranOption> cmbPendaftaran = new JComboBox<>();
    private final JSpinner spnPertemuan =
            new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JTextField txtTanggal = new JTextField();
    private final JComboBox<String> cmbStatus = new JComboBox<>(
            new String[]{"Hadir", "Izin", "Sakit", "Alpa"});
    private final JTextField txtKeterangan = new JTextField();

    private final JTextField txtCari = new JTextField(18);

    // null = belum ada baris dipilih
    private Integer idTerpilih = null;

    public FormKehadiran() {
        setTitle("Modul Kehadiran Peserta - SIKURSUS Desktop");
        setSize(1100, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        java.net.URL iconURL = getClass().getResource("/icons/icon_sikursus.png");
        if (iconURL != null) {
            setIconImage(new javax.swing.ImageIcon(iconURL).getImage());
        }

        cmbStatus.setEditable(true);
        txtTanggal.setText(LocalDate.now().toString());
        JTextField spinnerEditor =
                ((JSpinner.DefaultEditor) spnPertemuan.getEditor()).getTextField();
        spinnerEditor.setHorizontalAlignment(SwingConstants.LEFT);
        spinnerEditor.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(buatHeader(), BorderLayout.NORTH);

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

    // ------------------------------------------------------------------
    // Susunan tampilan
    // ------------------------------------------------------------------

    private JPanel buatHeader() {
        JLabel judul = new JLabel("Kehadiran Peserta Kursus", SwingConstants.CENTER);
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
        form.setBorder(BorderFactory.createTitledBorder("Form Kehadiran"));

        tambahBaris(form, 0, "Peserta / Pendaftaran", cmbPendaftaran);
        tambahBaris(form, 1, "Pertemuan Ke-", spnPertemuan);
        tambahBaris(form, 2, "Tanggal (yyyy-MM-dd)", txtTanggal);
        tambahBaris(form, 3, "Status", cmbStatus);
        tambahBaris(form, 4, "Keterangan", txtKeterangan);

        JButton btnSimpan = buatTombol("Simpan", BIRU_MUDA);
        JButton btnUbah = buatTombol("Ubah", BIRU);
        JButton btnHapus = buatTombol("Hapus", MERAH);
        JButton btnReset = buatTombol("Reset", ABU);
        JButton btnCetak = buatTombol("Cetak Laporan", HIJAU);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnReset);
        tombol.add(btnCetak);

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
        btnCetak.addActionListener(e -> cetakLaporan());
        return form;
    }

    private void tambahBaris(JPanel panel, int baris, String teks,
            Component input) {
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
        if (input instanceof JTextField) {
            input.setFont(new Font("Arial", Font.PLAIN, 13));
        } else {
            input.setFont(FONT_LABEL);
        }
        panel.add(input, kanan);
    }

    private JPanel buatPanelData() {
        JPanel data = new JPanel(new BorderLayout(0, 8));
        data.setBorder(BorderFactory.createTitledBorder("Data Kehadiran"));

        JButton btnCari = buatTombol("Cari", HIJAU);
        JButton btnRefresh = buatTombol("Muat Ulang", ABU);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JLabel lblCari = new JLabel("Cari");
        lblCari.setFont(FONT_LABEL);
        atas.add(lblCari);
        atas.add(txtCari);
        atas.add(btnCari);
        atas.add(btnRefresh);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(26);
        tabel.setRowSorter(sorter);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(80);
        tabel.getColumnModel().getColumn(6).setPreferredWidth(75);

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
            tampilError("Gagal memuat pilihan peserta/pendaftaran", e);
        }
    }

    private void muatData() {
        model.setRowCount(0);
        try {
            for (Kehadiran k : dao.findAll()) {
                model.addRow(new Object[]{
                    k.getIdKehadiran(),
                    k.getIdPendaftaran(),
                    k.getNim(),
                    k.getNamaPeserta(),
                    k.getNamaKelas(),
                    k.getNamaKursus(),
                    k.getPertemuan(),
                    k.getTanggal() == null ? "" : k.getTanggal().toString(),
                    k.getStatus() == null ? "" : k.getStatus(),
                    k.getKeterangan() == null ? "" : k.getKeterangan()
                });
            }
        } catch (SQLException e) {
            tampilError("Gagal memuat data kehadiran", e);
        }
    }

    private void cari() {
        String kata = txtCari.getText().trim();
        if (kata.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(kata)));
        }
    }

    private void isiFormDariTabel() {
        int viewRow = tabel.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int baris = tabel.convertRowIndexToModel(viewRow);

        idTerpilih = (Integer) model.getValueAt(baris, 0);
        int idPendaftaran = (Integer) model.getValueAt(baris, 1);
        for (int i = 0; i < cmbPendaftaran.getItemCount(); i++) {
            if (cmbPendaftaran.getItemAt(i).getIdPendaftaran() == idPendaftaran) {
                cmbPendaftaran.setSelectedIndex(i);
                break;
            }
        }

        spnPertemuan.setValue((Integer) model.getValueAt(baris, 6));
        txtTanggal.setText(String.valueOf(model.getValueAt(baris, 7)));
        cmbStatus.setSelectedItem(String.valueOf(model.getValueAt(baris, 8)));
        txtKeterangan.setText(String.valueOf(model.getValueAt(baris, 9)));
    }

    private void bersihkan() {
        idTerpilih = null;
        if (cmbPendaftaran.getItemCount() > 0) {
            cmbPendaftaran.setSelectedIndex(0);
        }
        spnPertemuan.setValue(1);
        txtTanggal.setText(LocalDate.now().toString());
        cmbStatus.setSelectedIndex(0);
        txtKeterangan.setText("");
        tabel.clearSelection();
    }

    // ------------------------------------------------------------------
    // Aksi
    // ------------------------------------------------------------------

    /** Simpan = tambah data kehadiran baru. */
    private void simpan() {
        Kehadiran k = bacaForm(0);
        if (k == null) {
            return;
        }
        try {
            dao.insert(k);
            info("Data kehadiran berhasil disimpan.");
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal menyimpan data kehadiran", e);
        }
    }

    /** Ubah = perbarui data kehadiran yang dipilih di tabel. */
    private void ubah() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        Kehadiran k = bacaForm(idTerpilih);
        if (k == null) {
            return;
        }
        try {
            dao.update(k);
            info("Data kehadiran berhasil diubah.");
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal mengubah data kehadiran", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus data kehadiran dengan ID " + idTerpilih + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.delete(idTerpilih);
            info("Data kehadiran berhasil dihapus.");
            bersihkan();
            muatData();
        } catch (SQLException e) {
            tampilError("Gagal menghapus data kehadiran", e);
        }
    }

    /** Validasi isian form; mengembalikan null jika ada yang tidak valid. */
    private Kehadiran bacaForm(int id) {
        PendaftaranOption pendaftaran =
                (PendaftaranOption) cmbPendaftaran.getSelectedItem();
        if (pendaftaran == null) {
            peringatan("Belum ada data pendaftaran. "
                    + "Isi data pendaftaran terlebih dahulu.");
            return null;
        }

        try {
            spnPertemuan.commitEdit();
        } catch (ParseException e) {
            peringatan("Pertemuan harus berupa angka bulat minimal 1.");
            spnPertemuan.requestFocus();
            return null;
        }
        int pertemuan = ((Number) spnPertemuan.getValue()).intValue();
        if (pertemuan < 1) {
            peringatan("Pertemuan harus minimal 1.");
            spnPertemuan.requestFocus();
            return null;
        }

        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(txtTanggal.getText().trim());
        } catch (DateTimeParseException e) {
            peringatan("Tanggal harus berformat yyyy-MM-dd, "
                    + "contoh: 2026-12-12.");
            txtTanggal.requestFocus();
            return null;
        }

        Object statusPilihan = cmbStatus.getSelectedItem();
        String status = statusPilihan == null
                ? "" : statusPilihan.toString().trim();
        if (status.isEmpty()) {
            peringatan("Status kehadiran wajib diisi.");
            cmbStatus.requestFocus();
            return null;
        }

        String keterangan = txtKeterangan.getText().trim();

        return new Kehadiran(id, pendaftaran.getIdPendaftaran(),
                pertemuan, tanggal, status, keterangan);
    }

    private void cetakLaporan() {
        ReportService.tampilkanLaporanKehadiran();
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
