package util;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.TableRowSorter;

/**
 * Helper tampilan agar seluruh form master dan transaksi seragam
 * dengan gaya FormPembayaran dan FormKehadiran.
 */
public final class FormStyle {

    public static final Color BIRU_HEADER = new Color(0x0D, 0x5C, 0xFF);
    public static final Color BIRU_MUDA = new Color(0x3F, 0xA0, 0xFF);
    public static final Color BIRU = new Color(0x0A, 0x5C, 0xF5);
    public static final Color MERAH = new Color(0xFA, 0x70, 0x5E);
    public static final Color ABU = new Color(0x6C, 0x7F, 0xA0);
    public static final Color HIJAU = new Color(0x00, 0xB8, 0x94);

    public static final Font FONT_LABEL = new Font("Arial", Font.BOLD, 13);
    public static final Font FONT_INPUT = new Font("Arial", Font.PLAIN, 13);

    private FormStyle() {
    }

    public static void pasangIkon(JFrame frame) {
        URL iconURL = frame.getClass().getResource("/icons/icon_sikursus.png");
        if (iconURL != null) {
            frame.setIconImage(new ImageIcon(iconURL).getImage());
        }
    }

    public static JPanel buatHeader(String judulTeks) {
        JLabel judul = new JLabel(judulTeks, SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setForeground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BIRU_HEADER);
        header.setBorder(BorderFactory.createEmptyBorder(22, 10, 22, 10));
        header.add(judul, BorderLayout.CENTER);
        return header;
    }

    public static void tambahBaris(JPanel panel, int baris, String teks,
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
            input.setFont(FONT_INPUT);
        } else {
            input.setFont(FONT_LABEL);
        }
        panel.add(input, kanan);
    }

    public static JButton buatTombol(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setBackground(warna);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_LABEL);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(Math.max(115, teks.length() * 11 + 40), 42));
        return b;
    }

    public static void siapkanTabel(JTable tabel, TableRowSorter<?> sorter) {
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(26);
        tabel.setRowSorter(sorter);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);
    }
}
