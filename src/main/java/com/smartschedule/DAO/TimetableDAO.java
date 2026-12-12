
package com.smartschedule.DAO;
import java.time.DayOfWeek;
import com.smartschedule.model.*;
import com.smartschedule.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimetableDAO {

    // INSERT timetable entry
    public int insertEntry(TimetableEntry entry) throws SQLException {

        String sql = "INSERT INTO timetable_entries " +
                "(student_group, teacher, subject, classroom, class_day, " +
                "start_time, end_time, teacher_id, department, subject_code) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, entry.getClassGroup());
            ps.setString(2, entry.getTeacher().getName());
            ps.setString(3, entry.getSubject().getName());
            ps.setString(4, entry.getRoom());
            ps.setString(5, entry.getDay().name());
            ps.setTime(6, Time.valueOf(entry.getStart()));
            ps.setTime(7, Time.valueOf(entry.getEnd()));
            ps.setString(8, entry.getTeacher().getId());
            ps.setString(9, entry.getTeacher().getDepartment());
            ps.setString(10, entry.getSubject().getCode());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    entry.setId(generatedId);
                    return generatedId;
                }
            }
        }

        return -1;
    }

    // FETCH all timetable entries
    public List<TimetableEntry> getAllEntries() throws SQLException {

        List<TimetableEntry> entries = new ArrayList<>();

        String sql = "SELECT * FROM timetable_entries ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                entries.add(mapResultSet(rs));
            }
        }

        return entries;
    }

    // FETCH entry by ID
    public TimetableEntry getEntryById(int id) throws SQLException {

        String sql = "SELECT * FROM timetable_entries WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }
        }

        return null;
    }

    // UPDATE timetable entry
    public boolean updateEntry(TimetableEntry entry) throws SQLException {

        String sql = "UPDATE timetable_entries SET " +
                "student_group = ?, teacher = ?, subject = ?, classroom = ?, " +
                "class_day = ?, start_time = ?, end_time = ?, teacher_id = ?, " +
                "department = ?, subject_code = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entry.getClassGroup());
            ps.setString(2, entry.getTeacher().getName());
            ps.setString(3, entry.getSubject().getName());
            ps.setString(4, entry.getRoom());
            ps.setString(5, entry.getDay().name());
            ps.setTime(6, Time.valueOf(entry.getStart()));
            ps.setTime(7, Time.valueOf(entry.getEnd()));
            ps.setString(8, entry.getTeacher().getId());
            ps.setString(9, entry.getTeacher().getDepartment());
            ps.setString(10, entry.getSubject().getCode());
            ps.setInt(11, entry.getId());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE timetable entry
    public boolean deleteEntry(int id) throws SQLException {

        String sql = "DELETE FROM timetable_entries WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // CONVERT database record into Java object
    private TimetableEntry mapResultSet(ResultSet rs) throws SQLException {

        String dayValue = rs.getString("class_day");

        DayOfWeek day = DayOfWeek.valueOf(
                dayValue.trim().toUpperCase()
        );

        Teacher teacher = new Teacher(
                rs.getString("teacher"),
                rs.getString("teacher_id"),
                rs.getString("department")
        );

        Subject subject = new Subject(
                rs.getString("subject"),
                rs.getString("subject_code")
        );

        return new TimetableEntry(
                rs.getInt("id"),
                teacher,
                subject,
                rs.getString("student_group"),
                rs.getString("classroom"),
                day,
                rs.getTime("start_time").toLocalTime(),
                rs.getTime("end_time").toLocalTime()
        );
    }
}
