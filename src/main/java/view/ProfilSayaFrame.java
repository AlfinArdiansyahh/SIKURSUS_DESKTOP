package view;

import dao.UserDAO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import model.User;
import util.ProfileService;
import util.UserSession;

public class ProfilSayaFrame extends JFrame {

    private static final Color NAVY = new Color(20, 40, 75);
    private static final Color BLUE = new Color(42, 91, 160);
    private static final Color LIGHT = new Color(245, 247, 251);
    private static final Color BORDER = new Color(225, 230, 238);
    private static final Color MUTED = new Color(120, 130, 145);
    private static final Color GREEN = new Color(34, 150, 90);
    private static final Color RED = new Color(200, 60, 60);

    private final UserDAO dao = new UserDAO();
    private final ProfileService service = new ProfileService();

    private User user;
    private String fotoPath;

    private final AvatarPanel avatar = new AvatarPanel(104);
    private final JLabel lblNamaHeader = new JLabel(" ");
    private final JLabel lblUserHeader = new JLabel(" ");
    private final Badge badgeRole = new Badge();
    private final Badge badgeStatus = new Badge();

    private final JLabel lblUsername = valueLabel();
    private final JLabel lblRole = valueLabel();
    private final JLabel lblStatus = valueLabel();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtHp = new JTextField();
    private final JPasswordField txtLama = new JPasswordField();
    private final JPasswordField txtBaru = new JPasswordField();
    private final JPasswordField txtKonf = new JPasswordField();
    private final JCheckBox chkLihat = new JCheckBox("Tampilkan password");

    public ProfilSayaFrame() {
        setTitle("Profil Saya - SIKURSUS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        java.net.URL iconURL = getClass().getResource("/icons/icon_sikursus.png");
        if (iconURL != null) {
            setIconImage(new ImageIcon(iconURL).getImage());
        }

        initComponents();
        loadData();
        setSize(900, 640);
        setMinimumSize(new Dimension(820, 600));
        setLocationRelativeTo(null);
    }

    // =====================================
    // UI
    // =====================================

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBackground(LIGHT);
        root.setBorder(new EmptyBorder(0, 0, 22, 0));

        root.add(buatBanner(), BorderLayout.NORTH);

        JPanel isi = new JPanel(new GridLayout(1, 2, 20, 0));
        isi.setOpaque(false);
        isi.setBorder(new EmptyBorder(0, 28, 0, 28));
        isi.add(buatKartuProfil());
        isi.add(buatKartuPassword());
        root.add(isi, BorderLayout.CENTER);

        setContentPane(root);
    }

    private JPanel buatBanner() {
        JPanel banner = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, NAVY, getWidth(), 0, BLUE));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        banner.setOpaque(false);
        banner.setBorder(new EmptyBorder(26, 28, 26, 28));

        JPanel teks = new JPanel();
        teks.setOpaque(false);
        teks.setLayout(new BoxLayout(teks, BoxLayout.Y_AXIS));
        teks.setBorder(new EmptyBorder(6, 22, 0, 0));

        lblNamaHeader.setFont(new Font("Arial", Font.BOLD, 26));
        lblNamaHeader.setForeground(Color.WHITE);
        lblUserHeader.setFont(new Font("Arial", Font.PLAIN, 14));
        lblUserHeader.setForeground(new Color(200, 215, 240));

        JPanel lencana = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        lencana.setOpaque(false);
        lencana.add(badgeRole);
        lencana.add(Box.createHorizontalStrut(8));
        lencana.add(badgeStatus);
        lencana.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblNamaHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblUserHeader.setAlignmentX(Component.LEFT_ALIGNMENT);

        teks.add(lblNamaHeader);
        teks.add(Box.createVerticalStrut(4));
        teks.add(lblUserHeader);
        teks.add(Box.createVerticalStrut(14));
        teks.add(lencana);

        banner.add(avatar);
        banner.add(teks);
        return banner;
    }

    private JPanel kartu(String judul, String subjudul) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(20, 22, 20, 22)));

        JPanel head = new JPanel();
        head.setOpaque(false);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        JLabel l = new JLabel(judul);
        l.setFont(new Font("Arial", Font.BOLD, 17));
        l.setForeground(NAVY);
        JLabel sub = new JLabel(subjudul);
        sub.setFont(new Font("Arial", Font.PLAIN, 12));
        sub.setForeground(MUTED);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        head.add(l);
        head.add(Box.createVerticalStrut(3));
        head.add(sub);

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(0, 0, 14, 0);
        p.add(head, g);
        return p;
    }

    /** Menambah satu baris "label di atas, isian di bawah". */
    private int baris(JPanel p, int r, String label, JComponent c) {
        JLabel l = new JLabel(label);
        l.setFont(new Font("Arial", Font.BOLD, 12));
        l.setForeground(new Color(70, 80, 95));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        g.gridy = r;
        g.insets = new Insets(6, 0, 3, 0);
        p.add(l, g);

        if (c instanceof JTextField) {
            gayaIsian((JTextField) c);
        }
        g.gridy = r + 1;
        g.insets = new Insets(0, 0, 4, 0);
        p.add(c, g);
        return r + 2;
    }

    private static JLabel valueLabel() {
        JLabel l = new JLabel(" ");
        l.setFont(new Font("Arial", Font.PLAIN, 14));
        l.setForeground(NAVY);
        return l;
    }

    private void gayaIsian(JTextField t) {
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setPreferredSize(new Dimension(200, 36));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 212, 224)),
                new EmptyBorder(4, 10, 4, 10)));
    }

    private JButton tombol(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setBackground(warna);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        return b;
    }

    private JPanel infoAkun() {
        JPanel p = new JPanel(new GridLayout(1, 3, 10, 0));
        p.setOpaque(false);
        p.add(infoKotak("Username", lblUsername));
        p.add(infoKotak("Role", lblRole));
        p.add(infoKotak("Status Akun", lblStatus));
        return p;
    }

    private JPanel infoKotak(String judul, JLabel nilai) {
        JPanel k = new JPanel();
        k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));
        k.setBackground(LIGHT);
        k.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 12, 8, 12)));
        JLabel l = new JLabel(judul);
        l.setFont(new Font("Arial", Font.PLAIN, 11));
        l.setForeground(MUTED);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        nilai.setAlignmentX(Component.LEFT_ALIGNMENT);
        k.add(l);
        k.add(Box.createVerticalStrut(2));
        k.add(nilai);
        return k;
    }

    private JPanel buatKartuProfil() {
        JPanel p = kartu("Data Profil", "Ubah informasi pribadi akun Anda.");
        int r = 1;

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r++;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(0, 0, 8, 0);
        p.add(infoAkun(), g);

        r = baris(p, r, "Nama Lengkap", txtNama);
        r = baris(p, r, "Email", txtEmail);
        r = baris(p, r, "No. HP", txtHp);

        JButton btnFoto = tombol("Pilih Foto", new Color(110, 120, 140));
        btnFoto.addActionListener(e -> pilihFoto());
        JButton btnSimpan = tombol("Simpan Perubahan", BLUE);
        btnSimpan.addActionListener(e -> simpanProfil());

        JPanel aksi = new JPanel(new BorderLayout(10, 0));
        aksi.setOpaque(false);
        aksi.add(btnFoto, BorderLayout.WEST);
        aksi.add(btnSimpan, BorderLayout.CENTER);

        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r++;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(14, 0, 0, 0);
        p.add(aksi, g);

        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r; g.weighty = 1;
        p.add(Box.createVerticalGlue(), g);
        return p;
    }

    private JPanel buatKartuPassword() {
        JPanel p = kartu("Ganti Password",
                "Gunakan password yang kuat dan tidak mudah ditebak.");
        int r = 1;
        r = baris(p, r, "Password Lama", txtLama);
        r = baris(p, r, "Password Baru", txtBaru);
        r = baris(p, r, "Konfirmasi Password Baru", txtKonf);

        for (JPasswordField f : new JPasswordField[]{txtLama, txtBaru, txtKonf}) {
            gayaIsian(f);
        }

        chkLihat.setOpaque(false);
        chkLihat.setFont(new Font("Arial", Font.PLAIN, 12));
        chkLihat.addActionListener(e -> {
            char c = chkLihat.isSelected() ? (char) 0 : '\u2022';
            txtLama.setEchoChar(c);
            txtBaru.setEchoChar(c);
            txtKonf.setEchoChar(c);
        });
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r++;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(4, 0, 8, 0);
        p.add(chkLihat, g);

        JLabel tips = new JLabel("<html>Password baru tidak boleh kosong, harus sama "
                + "dengan konfirmasi, dan tidak boleh sama dengan password lama.</html>");
        tips.setFont(new Font("Arial", Font.PLAIN, 11));
        tips.setForeground(MUTED);
        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r++;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        p.add(tips, g);

        JButton btnGanti = tombol("Ganti Password", NAVY);
        btnGanti.addActionListener(e -> gantiPassword());
        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r++;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(14, 0, 0, 0);
        p.add(btnGanti, g);

        g = new GridBagConstraints();
        g.gridx = 0; g.gridy = r; g.weighty = 1;
        p.add(Box.createVerticalGlue(), g);
        return p;
    }

    /** Memperbarui banner (nama, lencana, foto) dari data user. */
    private void segarkanBanner() {
        String nama = (user.getNamaLengkap() == null
                || user.getNamaLengkap().trim().isEmpty())
                ? user.getUsername() : user.getNamaLengkap();
        lblNamaHeader.setText(nama);
        lblUserHeader.setText("@" + user.getUsername());
        badgeRole.set(user.getRole(), BLUE);
        badgeStatus.set(user.isAktif() ? "Aktif" : "Nonaktif",
                user.isAktif() ? GREEN : RED);
        avatar.setInisial(nama);
    }

    // ---------- DATA ----------

    /** Data diambil dari session user yang sedang login. */
    private void loadData() {
        User sesi = UserSession.getCurrentUser();
        if (sesi == null) {
            JOptionPane.showMessageDialog(this,
                    "Session tidak ditemukan. Silakan login ulang.");
            dispose();
            return;
        }
        try {
            user = dao.findById(sesi.getIdUser());
            if (user == null) {
                throw new SQLException("User tidak ditemukan di database.");
            }
            lblUsername.setText(user.getUsername());
            lblRole.setText(user.getRole());
            lblStatus.setText(user.isAktif() ? "Aktif" : "Nonaktif");
            txtNama.setText(nz(user.getNamaLengkap()));
            txtEmail.setText(nz(user.getEmail()));
            txtHp.setText(nz(user.getNoHp()));
            fotoPath = user.getFotoProfil();
            tampilFoto(fotoPath);
            segarkanBanner();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat profil:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private void tampilFoto(String path) {
        if (path != null && !path.isEmpty() && new File(path).exists()) {
            avatar.setFoto(new ImageIcon(path).getImage());
        } else {
            avatar.setFoto(null);
        }
    }

    private void pilihFoto() {
        if (user == null) return;
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter(
                "Gambar (jpg, jpeg, png)", "jpg", "jpeg", "png"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        try {
            File src = fc.getSelectedFile();
            String nama = src.getName();
            String ext = nama.substring(nama.lastIndexOf('.'));
            File dir = new File("uploads/profile");
            dir.mkdirs();
            File dest = new File(dir, "user_" + user.getIdUser() + ext.toLowerCase());
            Files.copy(src.toPath(), dest.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
            fotoPath = dest.getPath();
            tampilFoto(fotoPath);
        } catch (IOException | StringIndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memilih foto: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanProfil() {
        if (user == null) return;

        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String hp = txtHp.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama lengkap wajib diisi.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.isEmpty()
                && !email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            JOptionPane.showMessageDialog(this, "Format email tidak valid.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!hp.isEmpty() && !hp.matches("[0-9+\\-() ]{8,20}")) {
            JOptionPane.showMessageDialog(this, "Format nomor HP tidak valid.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        user.setNamaLengkap(nama);
        user.setEmail(email.isEmpty() ? null : email);
        user.setNoHp(hp.isEmpty() ? null : hp);
        user.setFotoProfil(fotoPath);

        try {
            if (dao.updateProfil(user)) {
                user = dao.findById(user.getIdUser());
                UserSession.setCurrentUser(user);
                segarkanBanner();
                JOptionPane.showMessageDialog(this,
                        "Profil berhasil diperbarui.");
            } else {
                JOptionPane.showMessageDialog(this, "Profil tidak berubah.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan profil:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void gantiPassword() {
        if (user == null) return;

        String err = service.gantiPassword(user.getIdUser(),
                txtLama.getPassword(),
                txtBaru.getPassword(),
                txtKonf.getPassword());

        if (err != null) {
            JOptionPane.showMessageDialog(this, err, "Gagal",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        txtLama.setText("");
        txtBaru.setText("");
        txtKonf.setText("");
        JOptionPane.showMessageDialog(this,
                "Password berhasil diganti.\nSilakan logout, lalu login "
                + "dengan password baru.");
    }

    // =====================================
    // KOMPONEN KECIL
    // =====================================

    /** Foto profil bulat; jika belum ada foto, tampil inisial nama. */
    private static class AvatarPanel extends JPanel {
        private final int ukuran;
        private Image foto;
        private String inisial = "?";

        AvatarPanel(int ukuran) {
            this.ukuran = ukuran;
            setOpaque(false);
            setPreferredSize(new Dimension(ukuran + 8, ukuran + 8));
        }

        void setFoto(Image img) {
            this.foto = img;
            repaint();
        }

        void setInisial(String nama) {
            String n = nama == null ? "" : nama.trim();
            inisial = n.isEmpty() ? "?" : n.substring(0, 1).toUpperCase();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int x = 4, y = 4;
            g2.setColor(Color.WHITE);
            g2.fill(new Ellipse2D.Double(0, 0, ukuran + 8, ukuran + 8));

            Shape bulat = new Ellipse2D.Double(x, y, ukuran, ukuran);
            if (foto != null) {
                g2.setClip(bulat);
                int w = foto.getWidth(null), h = foto.getHeight(null);
                if (w > 0 && h > 0) {
                    double skala = Math.max((double) ukuran / w, (double) ukuran / h);
                    int dw = (int) (w * skala), dh = (int) (h * skala);
                    g2.drawImage(foto, x + (ukuran - dw) / 2,
                            y + (ukuran - dh) / 2, dw, dh, null);
                }
            } else {
                g2.setColor(new Color(214, 226, 245));
                g2.fill(bulat);
                g2.setColor(BLUE);
                g2.setFont(new Font("Arial", Font.BOLD, ukuran / 2));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(inisial,
                        x + (ukuran - fm.stringWidth(inisial)) / 2,
                        y + (ukuran + fm.getAscent() - fm.getDescent()) / 2);
            }
            g2.dispose();
        }
    }

    /** Lencana kecil berbentuk pil (untuk role dan status). */
    private static class Badge extends JLabel {
        private Color warna = BLUE;

        Badge() {
            setFont(new Font("Arial", Font.BOLD, 11));
            setForeground(Color.WHITE);
            setBorder(new EmptyBorder(4, 12, 4, 12));
            setOpaque(false);
        }

        void set(String teks, Color warna) {
            this.warna = warna;
            setText(teks);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(warna);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(),
                    getHeight(), getHeight()));
            g2.dispose();
            super.paintComponent(g);
        }
    }
}