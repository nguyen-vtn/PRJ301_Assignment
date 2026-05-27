package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Menu;

public class MenuDAO extends DBContext {

    public List<Menu> getAllMenus() {
        List<Menu> list = new ArrayList<>();

        String sql = """
                     SELECT m.MenuID, m.LevelID, l.LevelName,
                            m.WeekStartDate, m.WeekEndDate,
                            m.CreatedBy, u.FullName AS CreatedByName,
                            m.Status
                     FROM Menus m
                     JOIN Levels l ON m.LevelID = l.LevelID
                     JOIN Users u ON m.CreatedBy = u.UserID
                     ORDER BY m.WeekStartDate DESC, m.MenuID DESC
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Menu menu = new Menu(
                        rs.getInt("MenuID"),
                        rs.getInt("LevelID"),
                        rs.getString("LevelName"),
                        rs.getDate("WeekStartDate"),
                        rs.getDate("WeekEndDate"),
                        rs.getInt("CreatedBy"),
                        rs.getString("CreatedByName"),
                        rs.getBoolean("Status")
                );

                list.add(menu);
            }

        } catch (Exception e) {
            System.out.println("Get all menus error: " + e.getMessage());
        }

        return list;
    }

    public Menu getMenuByID(int menuID) {
        String sql = """
                     SELECT m.MenuID, m.LevelID, l.LevelName,
                            m.WeekStartDate, m.WeekEndDate,
                            m.CreatedBy, u.FullName AS CreatedByName,
                            m.Status
                     FROM Menus m
                     JOIN Levels l ON m.LevelID = l.LevelID
                     JOIN Users u ON m.CreatedBy = u.UserID
                     WHERE m.MenuID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menuID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Menu(
                            rs.getInt("MenuID"),
                            rs.getInt("LevelID"),
                            rs.getString("LevelName"),
                            rs.getDate("WeekStartDate"),
                            rs.getDate("WeekEndDate"),
                            rs.getInt("CreatedBy"),
                            rs.getString("CreatedByName"),
                            rs.getBoolean("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get menu by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean addMenu(int levelID, Date weekStartDate, Date weekEndDate,
            int createdBy, boolean status) {

        String sql = """
                     INSERT INTO Menus(LevelID, WeekStartDate, WeekEndDate, CreatedBy, Status)
                     VALUES (?, ?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, levelID);
            ps.setDate(2, weekStartDate);
            ps.setDate(3, weekEndDate);
            ps.setInt(4, createdBy);
            ps.setBoolean(5, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add menu error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateMenuStatus(int menuID, boolean status) {
        String sql = """
                     UPDATE Menus
                     SET Status = ?
                     WHERE MenuID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, status);
            ps.setInt(2, menuID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update menu status error: " + e.getMessage());
        }

        return false;
    }
}
