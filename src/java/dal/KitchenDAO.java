package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.IngredientNeed;
import model.MealCount;

public class KitchenDAO extends DBContext {

    public List<MealCount> getMealCountByDate(Date mealDate) {
        List<MealCount> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         l.LevelID,
                         l.LevelName,
                         COUNT(s.StudentID) AS TotalStudents,
                         SUM(CASE 
                                WHEN a.Status = 'Absent' AND a.IsCharged = 0 
                                THEN 1 ELSE 0 
                             END) AS AbsentNotCharged,
                         COUNT(s.StudentID) 
                         - SUM(CASE 
                                WHEN a.Status = 'Absent' AND a.IsCharged = 0 
                                THEN 1 ELSE 0 
                               END) AS MealCount
                     FROM Levels l
                     JOIN Classes c ON l.LevelID = c.LevelID
                     JOIN Students s ON c.ClassID = s.ClassID
                     LEFT JOIN Attendance a 
                         ON s.StudentID = a.StudentID 
                         AND a.AttendanceDate = ?
                     WHERE s.Status = 1
                     GROUP BY l.LevelID, l.LevelName
                     ORDER BY l.LevelID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, mealDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MealCount mc = new MealCount(
                            rs.getInt("LevelID"),
                            rs.getString("LevelName"),
                            rs.getInt("TotalStudents"),
                            rs.getInt("AbsentNotCharged"),
                            rs.getInt("MealCount")
                    );

                    list.add(mc);
                }
            }

        } catch (Exception e) {
            System.out.println("Get meal count by date error: " + e.getMessage());
        }

        return list;
    }

    public List<IngredientNeed> getIngredientNeedsByDate(Date needDate) {
        List<IngredientNeed> list = new ArrayList<>();

        String sql = """
                 WITH MealCounts AS (
                     SELECT 
                         l.LevelID,
                         COUNT(s.StudentID)
                         - SUM(CASE 
                                WHEN a.Status = 'Absent' AND a.IsCharged = 0 
                                THEN 1 ELSE 0 
                               END) AS MealCount
                     FROM Levels l
                     JOIN Classes c ON l.LevelID = c.LevelID
                     JOIN Students s ON c.ClassID = s.ClassID
                     LEFT JOIN Attendance a 
                         ON s.StudentID = a.StudentID 
                         AND a.AttendanceDate = ?
                     WHERE s.Status = 1
                     GROUP BY l.LevelID
                 ),
                 MenuDishes AS (
                     SELECT 
                         m.LevelID,
                         md.DishID
                     FROM Menus m
                     JOIN MenuDetails md ON m.MenuID = md.MenuID
                     WHERE md.MenuDate = ?
                     AND m.Status = 1
                 )
                 SELECT 
                     i.IngredientID,
                     i.IngredientName,
                     i.Unit,
                     i.QuantityInStock,
                     SUM(mc.MealCount * di.QuantityPerStudent) AS TotalNeeded,
                     i.QuantityInStock - SUM(mc.MealCount * di.QuantityPerStudent) AS Difference
                 FROM MenuDishes md
                 JOIN MealCounts mc ON md.LevelID = mc.LevelID
                 JOIN DishIngredients di ON md.DishID = di.DishID
                 JOIN Ingredients i ON di.IngredientID = i.IngredientID
                 WHERE i.Status = 1
                 GROUP BY i.IngredientID, i.IngredientName, i.Unit, i.QuantityInStock
                 ORDER BY i.IngredientName
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, needDate);
            ps.setDate(2, needDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    IngredientNeed item = new IngredientNeed(
                            rs.getInt("IngredientID"),
                            rs.getString("IngredientName"),
                            rs.getString("Unit"),
                            rs.getDouble("QuantityInStock"),
                            rs.getDouble("TotalNeeded"),
                            rs.getDouble("Difference")
                    );

                    list.add(item);
                }
            }

        } catch (Exception e) {
            System.out.println("Get ingredient needs by date error: " + e.getMessage());
        }

        return list;
    }
}
