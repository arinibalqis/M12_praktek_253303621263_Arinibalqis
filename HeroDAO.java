import java.sql.*;

public class HeroDAO {

    Connection conn;

    public HeroDAO() {

        conn = DatabaseConfig.connect();

    }

    // ================= INSERT =================

    public void tambahHero(Hero hero) {

        String sql = "INSERT INTO hero(nama, level) VALUES (?, ?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, hero.getNama());
            ps.setInt(2, hero.getLevel());

            ps.executeUpdate();

            System.out.println("SUKSES: Hero " + hero.getNama() + " berhasil masuk DB!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    // ================= UPDATE =================

    public void updateLevel(int id_target, int level_baru) {

        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            // ? pertama = level baru hero
            ps.setInt(1, level_baru);

            // ? kedua = ID hero yang akan diupdate
            ps.setInt(2, id_target);

            ps.executeUpdate();

            System.out.println("SUKSES: Level hero berhasil diupdate!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    // ================= DELETE =================

    public void hapusHero(int id_target) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            // ? = ID hero yang akan dihapus
            ps.setInt(1, id_target);

            ps.executeUpdate();

            System.out.println("SUKSES: Hero berhasil dihapus!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    // ================= READ =================

    public void ambilSemuaHero() {

        String sql = "SELECT * FROM hero";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("[*] ID: "
                        + rs.getInt("id")
                        + " | Nama: "
                        + rs.getString("nama")
                        + " | Level: "
                        + rs.getInt("level"));

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

}