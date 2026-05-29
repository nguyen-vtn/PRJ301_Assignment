package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.ChildMealHistory;

public class ParentMealHistoryDAO extends DBContext {

    public List<ChildMealHistory> getMealHistoryByParentID(int parentID) {
        List<ChildMealHistory> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         s.StudentID,
                         s.StudentName,
                         c.ClassName,
                         md.MenuDate,
                         mt.MealTypeName,
                         d.DishName,
                         a.Status AS AttendanceStatus,
                         ISNULL(a.IsCharged, 1) AS IsCharged,
                         a.Note
                     FROM Students s
                     JOIN Classes c ON s.ClassID = c.ClassID
                     JOIN Levels l ON c.LevelID = l.LevelID
                     JOIN Menus m ON m.LevelID = l.LevelID
                     JOIN MenuDetails md ON m.MenuID = md.MenuID
                     JOIN MealTypes mt ON md.MealTypeID = mt.MealTypeID
                     JOIN Dishes d ON md.DishID = d.DishID
                     LEFT JOIN Attendance a 
                         ON s.StudentID = a.StudentID
                         AND md.MenuDate = a.AttendanceDate
                     WHERE s.ParentID = ?
                     AND s.Status = 1
                     AND m.Status = 1
                     ORDER BY md.MenuDate DESC, s.StudentID, mt.MealTypeID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, parentID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String attendanceStatus = rs.getString("AttendanceStatus");

                    if (attendanceStatus == null) {
                        attendanceStatus = "Not Yet";
                    }

                    ChildMealHistory item = new ChildMealHistory(
                            rs.getInt("StudentID"),
                            rs.getString("StudentName"),
                            rs.getString("ClassName"),
                            rs.getDate("MenuDate"),
                            rs.getString("MealTypeName"),
                            rs.getString("DishName"),
                            attendanceStatus,
                            rs.getBoolean("IsCharged"),
                            rs.getString("Note")
                    );

                    list.add(item);
                }
            }

        } catch (Exception e) {
            System.out.println("Get parent meal history error: " + e.getMessage());
        }

        return list;
    }

    public List<ChildMealHistory> getMealHistoryByParentIDAndDate(int parentID, Date fromDate, Date toDate) {
        List<ChildMealHistory> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         s.StudentID,
                         s.StudentName,
                         c.ClassName,
                         md.MenuDate,
                         mt.MealTypeName,
                         d.DishName,
                         a.Status AS AttendanceStatus,
                         ISNULL(a.IsCharged, 1) AS IsCharged,
                         a.Note
                     FROM Students s
                     JOIN Classes c ON s.ClassID = c.ClassID
                     JOIN Levels l ON c.LevelID = l.LevelID
                     JOIN Menus m ON m.LevelID = l.LevelID
                     JOIN MenuDetails md ON m.MenuID = md.MenuID
                     JOIN MealTypes mt ON md.MealTypeID = mt.MealTypeID
                     JOIN Dishes d ON md.DishID = d.DishID
                     LEFT JOIN Attendance a 
                         ON s.StudentID = a.StudentID
                         AND md.MenuDate = a.AttendanceDate
                     WHERE s.ParentID = ?
                     AND md.MenuDate BETWEEN ? AND ?
                     AND s.Status = 1
                     AND m.Status = 1
                     ORDER BY md.MenuDate DESC, s.StudentID, mt.MealTypeID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, parentID);
            ps.setDate(2, fromDate);
            ps.setDate(3, toDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String attendanceStatus = rs.getString("AttendanceStatus");

                    if (attendanceStatus == null) {
                        attendanceStatus = "Not Yet";
                    }

                    ChildMealHistory item = new ChildMealHistory(
                            rs.getInt("StudentID"),
                            rs.getString("StudentName"),
                            rs.getString("ClassName"),
                            rs.getDate("MenuDate"),
                            rs.getString("MealTypeName"),
                            rs.getString("DishName"),
                            attendanceStatus,
                            rs.getBoolean("IsCharged"),
                            rs.getString("Note")
                    );

                    list.add(item);
                }
            }

        } catch (Exception e) {
            System.out.println("Get parent meal history by date error: " + e.getMessage());
        }

        return list;
    }
}
