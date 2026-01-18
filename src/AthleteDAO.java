import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class AthleteDAO {

    // INSERT
    public static void addAthlete() {
        String sql = """
            INSERT INTO athlete
            (fullname, gender, sport, age, height, mass, experience_years)
            VALUES ('Aidos Zholmyrzayev', 'Man', 'Water Polo', 17, 176, 85, 10.5)
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("ATHLETE ADDED");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public static void getAthletes() {
        String sql = "SELECT * FROM athlete";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("fullname") + " | " +
                                rs.getFloat("experience_years")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateExperience() {
        String sql =
                "UPDATE athlete SET experience_years = 12 WHERE fullname = 'Aidos Zholmyrzayev'";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("UPDATED");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteAthlete() {
        String sql =
                "DELETE FROM athlete WHERE fullname = 'Aidos Zholmyrzayev'";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("DELETED");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
