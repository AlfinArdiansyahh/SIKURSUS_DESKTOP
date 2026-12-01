package util;

import dao.UserDAO;
import java.sql.SQLException;
import java.util.Arrays;

public class ProfileService {

    private final UserDAO dao = new UserDAO();

    /** Mengembalikan null jika sukses, atau pesan error jika gagal. */
    public String gantiPassword(int idUser, char[] lama,
                                char[] baru, char[] konfirmasi) {
        try {
            if (lama.length == 0) {
                return "Password lama wajib diisi.";
            }

            String hashLama = dao.getPasswordHash(idUser);

            if (!PasswordUtil.verify(lama, hashLama)) {
                return "Password lama salah.";
            }
            if (baru.length == 0) {
                return "Password baru tidak boleh kosong.";
            }
            if (!Arrays.equals(baru, konfirmasi)) {
                return "Konfirmasi password baru tidak sama.";
            }
            if (Arrays.equals(baru, lama)) {
                return "Password baru tidak boleh sama dengan password lama.";
            }

            String hashBaru = PasswordUtil.hash(baru);

            return dao.updatePassword(idUser, hashBaru)
                    ? null : "Gagal memperbarui password.";

        } catch (SQLException ex) {
            return "Kesalahan database: " + ex.getMessage();
        } finally {
            Arrays.fill(lama, '\0');
            Arrays.fill(baru, '\0');
            Arrays.fill(konfirmasi, '\0');
        }
    }
}