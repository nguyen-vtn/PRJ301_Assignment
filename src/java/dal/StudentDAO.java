package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAO extends DBContext {

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        String sql = """
                     SELECT s.StudentID, s.StudentCode, s.StudentName, s.DateOfBirth,
                            s.Gender, s.ClassID, c.ClassName,
                            s.ParentID, u.FullName AS ParentName, s.Status
                     FROM Students s
                     JOIN Classes c ON s.ClassID = c.ClassID
                     LEFT JOIN Users u ON s.ParentID = u.UserID
                     ORDER BY s.StudentID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("StudentID"),
                        rs.getString("StudentCode"),
                        rs.getString("StudentName"),
                        rs.getDate("DateOfBirth"),
                        rs.getBoolean("Gender"),
                        rs.getInt("ClassID"),
                        rs.getString("ClassName"),
                        rs.getInt("ParentID"),
                        rs.getString("ParentName"),
                        rs.getBoolean("Status")
                );

                list.add(s);
            }

        } catch (Exception e) {
            System.out.println("Get all students error: " + e.getMessage());
        }

        return list;
    }

    public boolean addStudent(String studentCode, String studentName, Date dateOfBirth,
            boolean gender, int classID, int parentID, boolean status) {

        String sql = """
                     INSERT INTO Students(StudentCode, StudentName, DateOfBirth, Gender, ClassID, ParentID, Status)
                     VALUES (?, ?, ?, ?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentCode);
            ps.setString(2, studentName);
            ps.setDate(3, dateOfBirth);
            ps.setBoolean(4, gender);
            ps.setInt(5, classID);
            ps.setInt(6, parentID);
            ps.setBoolean(7, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add student error: " + e.getMessage());
        }

        return false;
    }

    public Student getStudentByID(int studentID) {
        String sql = """
                 SELECT s.StudentID, s.StudentCode, s.StudentName, s.DateOfBirth,
                        s.Gender, s.ClassID, c.ClassName,
                        s.ParentID, u.FullName AS ParentName, s.Status
                 FROM Students s
                 JOIN Classes c ON s.ClassID = c.ClassID
                 LEFT JOIN Users u ON s.ParentID = u.UserID
                 WHERE s.StudentID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("StudentID"),
                            rs.getString("StudentCode"),
                            rs.getString("StudentName"),
                            rs.getDate("DateOfBirth"),
                            rs.getBoolean("Gender"),
                            rs.getInt("ClassID"),
                            rs.getString("ClassName"),
                            rs.getInt("ParentID"),
                            rs.getString("ParentName"),
                            rs.getBoolean("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get student by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean updateStudent(int studentID, String studentCode, String studentName,
            Date dateOfBirth, boolean gender, int classID, int parentID, boolean status) {

        String sql = """
                 UPDATE Students
                 SET StudentCode = ?,
                     StudentName = ?,
                     DateOfBirth = ?,
                     Gender = ?,
                     ClassID = ?,
                     ParentID = ?,
                     Status = ?
                 WHERE StudentID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentCode);
            ps.setString(2, studentName);
            ps.setDate(3, dateOfBirth);
            ps.setBoolean(4, gender);
            ps.setInt(5, classID);
            ps.setInt(6, parentID);
            ps.setBoolean(7, status);
            ps.setInt(8, studentID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update student error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateStudentStatus(int studentID, boolean status) {
        String sql = """
                 UPDATE Students
                 SET Status = ?
                 WHERE StudentID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, status);
            ps.setInt(2, studentID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update student status error: " + e.getMessage());
        }

        return false;
    }

    public List<Student> getStudentsByParentID(int parentID) {
        List<Student> list = new ArrayList<>();

        String sql = """
                 SELECT s.StudentID, s.StudentCode, s.StudentName, s.DateOfBirth,
                        s.Gender, s.ClassID, c.ClassName,
                        s.ParentID, u.FullName AS ParentName, s.Status
                 FROM Students s
                 JOIN Classes c ON s.ClassID = c.ClassID
                 LEFT JOIN Users u ON s.ParentID = u.UserID
                 WHERE s.ParentID = ?
                 AND s.Status = 1
                 ORDER BY s.StudentID
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, parentID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student student = new Student(
                            rs.getInt("StudentID"),
                            rs.getString("StudentCode"),
                            rs.getString("StudentName"),
                            rs.getDate("DateOfBirth"),
                            rs.getBoolean("Gender"),
                            rs.getInt("ClassID"),
                            rs.getString("ClassName"),
                            rs.getInt("ParentID"),
                            rs.getString("ParentName"),
                            rs.getBoolean("Status")
                    );

                    list.add(student);
                }
            }

        } catch (Exception e) {
            System.out.println("Get students by parent ID error: " + e.getMessage());
        }

        return list;
    }

    public boolean isChildOfParent(int studentID, int parentID) {
        String sql = """
                 SELECT COUNT(*) AS Total
                 FROM Students
                 WHERE StudentID = ?
                 AND ParentID = ?
                 AND Status = 1
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentID);
            ps.setInt(2, parentID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Total") > 0;
                }
            }

        } catch (Exception e) {
            System.out.println("Check child of parent error: " + e.getMessage());
        }

        return false;
    }
}
