package view;

import dao.PesertaDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.Peserta;
import report.ReportService;
import util.FormStyle;

/**
 * Master Data Peserta: tampil, cari, tambah, ubah, hapus, dan cetak laporan.
 * Akses database dilakukan melalui {@link PesertaDAO}.
 */
public class FormPeserta extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "NIM", "Nama", "JK", "Prodi", "No. HP", "Email"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabel = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    private final PesertaDAO dao = new PesertaDAO();

    private final JTextField txtNim = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JRadioButton rbLaki = new JRadioButton("Laki-laki");
    private final JRadioButton rbPerempuan = new JRadioButton("Perempuan");
    private final ButtonGroup bgJk = new ButtonGroup();
    private final JTextField txtProdi = new JTextField();
    private final JTextField txtNoHp = new JTextField();
    private final JTextField txtEmail = new JTextField();

    private final JTextField txtCari = new JTextField(18);

    private Integer idTerpilih = null;

    public FormPeserta() {
        setTitle("Master Peserta - SIKURSUS Desktop");
        setSize(1100, 740);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        FormStyle.pasangIkon(this);

        bgJk.add(rbLaki);
        bgJk.add(rbPerempuan);
        rbLaki.setFont(FormStyle.FONT_INPUT);
        rbPerempuan.setFont(FormStyle.FONT_INPUT);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.add(FormStyle.buatHeader("Master Data Peserta"), BorderLayout.NORTH);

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

        muatData();
        bersihkan();
    }

    private JPanel buatPanelForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Form Peserta"));

        JPanel panelJk = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        panelJk.add(rbLaki);
        panelJk.add(rbPerempuan);

        FormStyle.tambahBaris(form, 0, "NIM", txtNim);
        FormStyle.tambahBaris(form, 1, "Nama Peserta", txtNama);
        FormStyle.tambahBaris(form, 2, "Jenis Kelamin", panelJk);
        FormStyle.tambahBaris(form, 3, "Program Studi", txtProdi);
        FormStyle.tambahBaris(form, 4, "Nomor HP", txtNoHp);
        FormStyle.tambahBaris(form, 5, "Email", txtEmail);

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
        c.gridy = 6;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(tombol, c);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> {
            txtCari.setText("");
            muatData();
            bersihkan();
        });
        btnCetak.addActionListener(e -> ReportService.tampilkanLaporanPeserta());
        return form;
    }

    private JPanel buatPanelData() {
        JPanel data = new JPanel(new BorderLayout(0, 8));
        data.setBorder(BorderFactory.createTitledBorder("Data Peserta"));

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
        tabel.getColumnModel().getColumn(3).setPreferredWidth(45);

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

    private void muatData() {
        try {
            isiTabel(dao.findAll());
        } catch (SQLException e) {
            tampilError("Gagal memuat data peserta", e);
        }
    }

    private void isiTabel(List<Peserta> list) {
        model.setRowCount(0);
        for (Peserta p : list) {
            model.addRow(new Object[]{
                p.getId(),
                p.getNim(),
                p.getNama(),
                p.getJenisKelamin(),
                p.getProdi(),
                p.getNoHp(),
                p.getEmail()
            });
        }
    }

    private void cari() {
        String keyword = txtCari.getText().trim();
        try {
            if (keyword.isEmpty()) {
                muatData();
            } else {
                isiTabel(dao.search(keyword));
            }
        } catch (SQLException e) {
            tampilError("Gagal melakukan pencarian peserta", e);
        }
    }

    private void isiFormDariTabel() {
        int viewRow = tabel.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int baris = tabel.convertRowIndexToModel(viewRow);

        idTerpilih = Integer.parseInt(model.getValueAt(baris, 0).toString());
        txtNim.setText(nilai(baris, 1));
        txtNama.setText(nilai(baris, 2));

        String jk = nilai(baris, 3);
        rbLaki.setSelected("L".equals(jk));
        rbPerempuan.setSelected("P".equals(jk));

        txtProdi.setText(nilai(baris, 4));
        txtNoHp.setText(nilai(baris, 5));
        txtEmail.setText(nilai(baris, 6));
    }

    private String nilai(int baris, int kolom) {
        Object val = model.getValueAt(baris, kolom);
        return val == null ? "" : val.toString();
    }

    private String getJenisKelamin() {
        if (rbLaki.isSelected()) {
            return "L";
        }
        if (rbPerempuan.isSelected()) {
            return "P";
        }
        return null;
    }

    private boolean validasiForm() {
        if (txtNim.getText().trim().isEmpty()) {
            peringatan("NIM wajib diisi.");
            txtNim.requestFocus();
            return false;
        }
        if (txtNama.getText().trim().isEmpty()) {
            peringatan("Nama wajib diisi.");
            txtNama.requestFocus();
            return false;
        }
        if (getJenisKelamin() == null) {
            peringatan("Jenis kelamin wajib dipilih.");
            return false;
        }
        if (txtProdi.getText().trim().isEmpty()) {
            peringatan("Program studi wajib diisi.");
            txtProdi.requestFocus();
            return false;
        }
        return true;
    }

    private Peserta bacaForm(int id) {
        return new Peserta(
                id,
                txtNama.getText().trim(),
                txtNoHp.getText().trim(),
                txtNim.getText().trim(),
                txtProdi.getText().trim(),
                getJenisKelamin(),
                txtEmail.getText().trim()
        );
    }

    private void bersihkan() {
        idTerpilih = null;
        txtNim.setText("");
        txtNama.setText("");
        bgJk.clearSelection();
        txtProdi.setText("");
        txtNoHp.setText("");
        txtEmail.setText("");
        tabel.clearSelection();
        txtNim.requestFocus();
    }

    private void simpan() {
        if (!validasiForm()) {
            return;
        }
        try {
            if (dao.insert(bacaForm(0))) {
                info("Data peserta berhasil disimpan.");
                txtCari.setText("");
                muatData();
                bersihkan();
            }
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage());
        } catch (SQLException e) {
            tampilError("Gagal menyimpan data peserta", e);
        }
    }

    private void ubah() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        if (!validasiForm()) {
            return;
        }
        try {
            if (dao.update(bacaForm(idTerpilih))) {
                info("Data peserta berhasil diubah.");
                txtCari.setText("");
                muatData();
                bersihkan();
            }
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage());
        } catch (SQLException e) {
            tampilError("Gagal mengubah data peserta", e);
        }
    }

    private void hapus() {
        if (idTerpilih == null) {
            info("Pilih data di tabel terlebih dahulu.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data peserta ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (dao.delete(idTerpilih)) {
                info("Data peserta berhasil dihapus.");
                txtCari.setText("");
                muatData();
                bersihkan();
            }
        } catch (SQLException e) {
            tampilError("Gagal menghapus data peserta", e);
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

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormPeserta().setVisible(true));
    }
}
