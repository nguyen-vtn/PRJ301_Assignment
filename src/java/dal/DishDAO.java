package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Dish;

public class DishDAO extends DBContext {

    public List<Dish> getAllDishes() {
        List<Dish> list = new ArrayList<>();

        String sql = """
                     SELECT DishID, DishName, Description, Status
                     FROM Dishes
                     ORDER BY DishID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Dish dish = new Dish(
                        rs.getInt("DishID"),
                        rs.getString("DishName"),
                        rs.getString("Description"),
                        rs.getBoolean("Status")
                );

                list.add(dish);
            }

        } catch (Exception e) {
            System.out.println("Get all dishes error: " + e.getMessage());
        }

        return list;

    }

    public Dish getDishByID(int dishID) {
        String sql = """
                     SELECT DishID, DishName, Description, Status
                     FROM Dishes
                     WHERE DishID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dishID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Dish(
                            rs.getInt("DishID"),
                            rs.getString("DishName"),
                            rs.getString("Description"),
                            rs.getBoolean("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get dish by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean addDish(String dishName, String description, boolean status) {
        String sql = """
                     INSERT INTO Dishes(DishName, Description, Status)
                     VALUES (?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dishName);
            ps.setString(2, description);
            ps.setBoolean(3, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add dish error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateDish(int dishID, String dishName, String description, boolean status) {
        String sql = """
                     UPDATE Dishes
                     SET DishName = ?,
                         Description = ?,
                         Status = ?
                     WHERE DishID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dishName);
            ps.setString(2, description);
            ps.setBoolean(3, status);
            ps.setInt(4, dishID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update dish error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateDishStatus(int dishID, boolean status) {
        String sql = """
                     UPDATE Dishes
                     SET Status = ?
                     WHERE DishID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, status);
            ps.setInt(2, dishID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update dish status error: " + e.getMessage());
        }

        return false;
    }

    public List<Dish> getActiveDishes() {
        List<Dish> list = new ArrayList<>();

        String sql = """
                 SELECT DishID, DishName, Description, Status
                 FROM Dishes
                 WHERE Status = 1
                 ORDER BY DishID
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Dish dish = new Dish(
                        rs.getInt("DishID"),
                        rs.getString("DishName"),
                        rs.getString("Description"),
                        rs.getBoolean("Status")
                );

                list.add(dish);
            }

        } catch (Exception e) {
            System.out.println("Get active dishes error: " + e.getMessage());
        }

        return list;
    }

}
