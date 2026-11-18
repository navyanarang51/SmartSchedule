import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3306/timetable_db";

    private static final String USER = "root";

    private static final String PASSWORD = "NavyaSQL@51";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static void main(String[] args) {


        insertTestEntry();

        checkConflicts();

        try {
            Connection con = getConnection();

            System.out.println("Database Connected Successfully!");

            con.close();
            insertTestEntry();

        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }

    }

    public static void checkConflicts() {

        String query =
                "SELECT t1.subject, t2.subject, " +
                        "t1.teacher, t1.class_day " +
                        "FROM timetable_entries t1 " +
                        "JOIN timetable_entries t2 " +
                        "ON t1.id < t2.id " +
                        "AND t1.class_day = t2.class_day " +
                        "AND t1.start_time < t2.end_time " +
                        "AND t2.start_time < t1.end_time " +
                        "AND (t1.student_group = t2.student_group " +
                        "OR t1.teacher = t2.teacher " +
                        "OR t1.classroom = t2.classroom)";

        try (Connection con = getConnection();
             java.sql.PreparedStatement ps =
                     con.prepareStatement(query);
             java.sql.ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("CONFLICT DETECTED!");

                System.out.println(
                        "Subject 1: " + rs.getString(1));

                System.out.println(
                        "Subject 2: " + rs.getString(2));

                System.out.println(
                        "Teacher: " + rs.getString(3));

                System.out.println(
                        "Day: " + rs.getString(4));

                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No Conflicts Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertTestEntry() {

        String query = "INSERT INTO timetable_entries " +
                "(student_group, teacher, subject, classroom, " +
                "class_day, start_time, end_time) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             java.sql.PreparedStatement ps =
                     con.prepareStatement(query)) {

            ps.setString(1, "CSE-3A");
            ps.setString(2, "Mr Sharma");
            ps.setString(3, "Java");
            ps.setString(4, "Lab 101");
            ps.setString(5, "Monday");
            ps.setTime(6, java.sql.Time.valueOf("09:00:00"));
            ps.setTime(7, java.sql.Time.valueOf("10:00:00"));

            ps.setString(1, "CSE-3A");
            ps.setString(2, "Mr Sharma");
            ps.setString(3, "DBMS");
            ps.setString(4, "Lab 102");
            ps.setString(5, "Monday");
            ps.setTime(6, java.sql.Time.valueOf("09:30:00"));
            ps.setTime(7, java.sql.Time.valueOf("10:30:00"));

            ps.executeUpdate();

            System.out.println("Timetable Entry Inserted!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
