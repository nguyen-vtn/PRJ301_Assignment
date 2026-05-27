package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Attendance;

public class AttendanceDAO extends DBContext {

    public boolean hasAttendance(int studentID, Date attendanceDate) {
        String sql = """
                     SELECT COUNT(*) AS Total
                     FROM Attendance
                     WHERE StudentID = ?
                     AND AttendanceDate = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentID);
            ps.setDate(2, attendanceDate);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Total") > 0;
                }
            }

        } catch (Exception e) {
            System.out.println("Check attendance error: " + e.getMessage());
        }

        return false;
    }

    public int reportAbsence(int studentID, Date attendanceDate, int reportedBy,
            boolean isCharged, String note) {

        String sql = """
                     INSERT INTO Attendance
                     (StudentID, AttendanceDate, Status, ReportedBy, IsCharged, NotificationStatus, Note)
                     VALUES (?, ?, 'Absent', ?, ?, 'Pending', ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, studentID);
            ps.setDate(2, attendanceDate);
            ps.setInt(3, reportedBy);
            ps.setBoolean(4, isCharged);
            ps.setString(5, note);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Report absence error: " + e.getMessage());
        }

        return 0;
    }

    public boolean updateNotificationStatus(int attendanceID, String notificationStatus) {
        String sql = """
                     UPDATE Attendance
                     SET NotificationStatus = ?
                     WHERE AttendanceID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, notificationStatus);
            ps.setInt(2, attendanceID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update notification status error: " + e.getMessage());
        }

        return false;
    }

    public List<Attendance> getAttendanceByTeacherAndDate(int teacherID, Date attendanceDate) {
        List<Attendance> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         s.StudentID,
                         s.StudentName,
                         ISNULL(a.AttendanceID, 0) AS AttendanceID,
                         a.AttendanceDate,
                         a.Status,
                         ISNULL(a.ReportedBy, 0) AS ReportedBy,
                         u.FullName AS ReportedByName,
                         a.ReportedTime,
                         ISNULL(a.IsCharged, 1) AS IsCharged,
                         a.NotificationStatus,
                         a.Note
                     FROM Students s
                     JOIN Classes c ON s.ClassID = c.ClassID
                     LEFT JOIN Attendance a 
                         ON s.StudentID = a.StudentID 
                         AND a.AttendanceDate = ?
                     LEFT JOIN Users u ON a.ReportedBy = u.UserID
                     WHERE c.TeacherID = ?
                     AND s.Status = 1
                     ORDER BY s.StudentID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, attendanceDate);
            ps.setInt(2, teacherID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String status = rs.getString("Status");

                    Attendance attendance = new Attendance(
                            rs.getInt("AttendanceID"),
                            rs.getInt("StudentID"),
                            rs.getString("StudentName"),
                            attendanceDate,
                            status == null ? "Not Yet" : status,
                            rs.getInt("ReportedBy"),
                            rs.getString("ReportedByName"),
                            rs.getTimestamp("ReportedTime"),
                            rs.getBoolean("IsCharged"),
                            rs.getString("NotificationStatus"),
                            rs.getString("Note")
                    );

                    list.add(attendance);
                }
            }

        } catch (Exception e) {
            System.out.println("Get attendance by teacher and date error: " + e.getMessage());
        }

        return list;
    }

    public boolean saveTeacherAttendance(int studentID, Date attendanceDate,
            String status, int reportedBy, boolean isCharged, String note) {

        String checkSql = """
                          SELECT AttendanceID
                          FROM Attendance
                          WHERE StudentID = ?
                          AND AttendanceDate = ?
                          """;

        String insertSql = """
                           INSERT INTO Attendance
                           (StudentID, AttendanceDate, Status, ReportedBy, IsCharged, NotificationStatus, Note)
                           VALUES (?, ?, ?, ?, ?, 'TeacherUpdated', ?)
                           """;

        String updateSql = """
                           UPDATE Attendance
                           SET Status = ?,
                               ReportedBy = ?,
                               ReportedTime = GETDATE(),
                               IsCharged = ?,
                               NotificationStatus = 'TeacherUpdated',
                               Note = ?
                           WHERE StudentID = ?
                           AND AttendanceDate = ?
                           """;

        try (Connection conn = getConnection()) {
            int attendanceID = 0;

            try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
                ps.setInt(1, studentID);
                ps.setDate(2, attendanceDate);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        attendanceID = rs.getInt("AttendanceID");
                    }
                }
            }

            if (attendanceID > 0) {
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setString(1, status);
                    ps.setInt(2, reportedBy);
                    ps.setBoolean(3, isCharged);
                    ps.setString(4, note);
                    ps.setInt(5, studentID);
                    ps.setDate(6, attendanceDate);

                    return ps.executeUpdate() > 0;
                }
            } else {
                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    ps.setInt(1, studentID);
                    ps.setDate(2, attendanceDate);
                    ps.setString(3, status);
                    ps.setInt(4, reportedBy);
                    ps.setBoolean(5, isCharged);
                    ps.setString(6, note);

                    return ps.executeUpdate() > 0;
                }
            }

        } catch (Exception e) {
            System.out.println("Save teacher attendance error: " + e.getMessage());
        }

        return false;
    }
}
