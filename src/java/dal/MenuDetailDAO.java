package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.MenuDetail;

public class MenuDetailDAO extends DBContext {

    public List<MenuDetail> getMenuDetailsByMenuID(int menuID) {
        List<MenuDetail> list = new ArrayList<>();

        String sql = """
                     SELECT md.MenuDetailID, md.MenuID, md.MenuDate,
                            md.MealTypeID, mt.MealTypeName,
                            md.DishID, d.DishName
                     FROM MenuDetails md
                     JOIN MealTypes mt ON md.MealTypeID = mt.MealTypeID
                     JOIN Dishes d ON md.DishID = d.DishID
                     WHERE md.MenuID = ?
                     ORDER BY md.MenuDate, mt.MealTypeID, d.DishName
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menuID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MenuDetail detail = new MenuDetail(
                            rs.getInt("MenuDetailID"),
                            rs.getInt("MenuID"),
                            rs.getDate("MenuDate"),
                            rs.getInt("MealTypeID"),
                            rs.getString("MealTypeName"),
                            rs.getInt("DishID"),
                            rs.getString("DishName")
                    );

                    list.add(detail);
                }
            }

        } catch (Exception e) {
            System.out.println("Get menu details error: " + e.getMessage());
        }

        return list;
    }

    public MenuDetail getMenuDetailByID(int menuDetailID) {
        String sql = """
                     SELECT md.MenuDetailID, md.MenuID, md.MenuDate,
                            md.MealTypeID, mt.MealTypeName,
                            md.DishID, d.DishName
                     FROM MenuDetails md
                     JOIN MealTypes mt ON md.MealTypeID = mt.MealTypeID
                     JOIN Dishes d ON md.DishID = d.DishID
                     WHERE md.MenuDetailID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menuDetailID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new MenuDetail(
                            rs.getInt("MenuDetailID"),
                            rs.getInt("MenuID"),
                            rs.getDate("MenuDate"),
                            rs.getInt("MealTypeID"),
                            rs.getString("MealTypeName"),
                            rs.getInt("DishID"),
                            rs.getString("DishName")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get menu detail by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean addMenuDetail(int menuID, Date menuDate, int mealTypeID, int dishID) {
        String sql = """
                     INSERT INTO MenuDetails(MenuID, MenuDate, MealTypeID, DishID)
                     VALUES (?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menuID);
            ps.setDate(2, menuDate);
            ps.setInt(3, mealTypeID);
            ps.setInt(4, dishID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add menu detail error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateMenuDetail(int menuDetailID, Date menuDate, int mealTypeID, int dishID) {
        String sql = """
                     UPDATE MenuDetails
                     SET MenuDate = ?,
                         MealTypeID = ?,
                         DishID = ?
                     WHERE MenuDetailID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, menuDate);
            ps.setInt(2, mealTypeID);
            ps.setInt(3, dishID);
            ps.setInt(4, menuDetailID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update menu detail error: " + e.getMessage());
        }

        return false;
    }

    public boolean deleteMenuDetail(int menuDetailID) {
        String sql = "DELETE FROM MenuDetails WHERE MenuDetailID = ?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menuDetailID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete menu detail error: " + e.getMessage());
        }

        return false;
    }

    public List<MenuDetail> getMenuDetailsByStudentID(int studentID) {
        List<MenuDetail> list = new ArrayList<>();

        String sql = """
                 SELECT md.MenuDetailID, md.MenuID, md.MenuDate,
                        md.MealTypeID, mt.MealTypeName,
                        md.DishID, d.DishName
                 FROM Students s
                 JOIN Classes c ON s.ClassID = c.ClassID
                 JOIN Levels l ON c.LevelID = l.LevelID
                 JOIN Menus m ON l.LevelID = m.LevelID
                 JOIN MenuDetails md ON m.MenuID = md.MenuID
                 JOIN MealTypes mt ON md.MealTypeID = mt.MealTypeID
                 JOIN Dishes d ON md.DishID = d.DishID
                 WHERE s.StudentID = ?
                 AND m.Status = 1
                 ORDER BY md.MenuDate, mt.MealTypeID, d.DishName
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MenuDetail detail = new MenuDetail(
                            rs.getInt("MenuDetailID"),
                            rs.getInt("MenuID"),
                            rs.getDate("MenuDate"),
                            rs.getInt("MealTypeID"),
                            rs.getString("MealTypeName"),
                            rs.getInt("DishID"),
                            rs.getString("DishName")
                    );

                    list.add(detail);
                }
            }

        } catch (Exception e) {
            System.out.println("Get menu details by student ID error: " + e.getMessage());
        }

        return list;
    }
}
