package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.PasswordUtil;

public class UserDAO {

    public User authenticate(String username, char[] password)
            throws SQLException {

        String sql = "SELECT id_user, username, password_hash, role, aktif "
                + "FROM users WHERE username=? AND aktif=1";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()
                        && PasswordUtil.verify(
                                password,
                                rs.getString("password_hash"))) {

                    return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif")
                    );
                }
            }
        }

        return null;
    }

    // =====================================
    // FITUR PROFIL SAYA
    // =====================================

    public User findById(int idUser) throws SQLException {

        String sql = "SELECT id_user, username, role, aktif, "
                + "nama_lengkap, email, no_hp, foto_profil "
                + "FROM users WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif"));
                    u.setNamaLengkap(rs.getString("nama_lengkap"));
                    u.setEmail(rs.getString("email"));
                    u.setNoHp(rs.getString("no_hp"));
                    u.setFotoProfil(rs.getString("foto_profil"));
                    return u;
                }
            }
        }
        return null;
    }

    public boolean updateProfil(User u) throws SQLException {

        String sql = "UPDATE users SET nama_lengkap=?, email=?, "
                + "no_hp=?, foto_profil=? WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getNamaLengkap());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getNoHp());
            ps.setString(4, u.getFotoProfil());
            ps.setInt(5, u.getIdUser());

            return ps.executeUpdate() == 1;
        }
    }

    public String getPasswordHash(int idUser) throws SQLException {

        String sql = "SELECT password_hash FROM users WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("password_hash") : null;
            }
        }
    }

    public boolean updatePassword(int idUser, String hash)
            throws SQLException {

        String sql = "UPDATE users SET password_hash=? WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, hash);
            ps.setInt(2, idUser);

            return ps.executeUpdate() == 1;
        }
    }
}