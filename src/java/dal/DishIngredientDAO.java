package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.DishIngredient;

public class DishIngredientDAO extends DBContext {

    public List<DishIngredient> getAllDishIngredients() {
        List<DishIngredient> list = new ArrayList<>();

        String sql = """
                     SELECT di.DishIngredientID,
                            di.DishID,
                            d.DishName,
                            di.IngredientID,
                            i.IngredientName,
                            i.Unit,
                            di.QuantityPerStudent
                     FROM DishIngredients di
                     JOIN Dishes d ON di.DishID = d.DishID
                     JOIN Ingredients i ON di.IngredientID = i.IngredientID
                     ORDER BY d.DishName, i.IngredientName
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DishIngredient di = new DishIngredient(
                        rs.getInt("DishIngredientID"),
                        rs.getInt("DishID"),
                        rs.getString("DishName"),
                        rs.getInt("IngredientID"),
                        rs.getString("IngredientName"),
                        rs.getString("Unit"),
                        rs.getDouble("QuantityPerStudent")
                );

                list.add(di);
            }

        } catch (Exception e) {
            System.out.println("Get all dish ingredients error: " + e.getMessage());
        }

        return list;
    }

    public DishIngredient getDishIngredientByID(int dishIngredientID) {
        String sql = """
                     SELECT di.DishIngredientID,
                            di.DishID,
                            d.DishName,
                            di.IngredientID,
                            i.IngredientName,
                            i.Unit,
                            di.QuantityPerStudent
                     FROM DishIngredients di
                     JOIN Dishes d ON di.DishID = d.DishID
                     JOIN Ingredients i ON di.IngredientID = i.IngredientID
                     WHERE di.DishIngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dishIngredientID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new DishIngredient(
                            rs.getInt("DishIngredientID"),
                            rs.getInt("DishID"),
                            rs.getString("DishName"),
                            rs.getInt("IngredientID"),
                            rs.getString("IngredientName"),
                            rs.getString("Unit"),
                            rs.getDouble("QuantityPerStudent")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get dish ingredient by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean addDishIngredient(int dishID, int ingredientID, double quantityPerStudent) {
        String sql = """
                     INSERT INTO DishIngredients(DishID, IngredientID, QuantityPerStudent)
                     VALUES (?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dishID);
            ps.setInt(2, ingredientID);
            ps.setDouble(3, quantityPerStudent);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add dish ingredient error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateDishIngredient(int dishIngredientID, int dishID,
            int ingredientID, double quantityPerStudent) {

        String sql = """
                     UPDATE DishIngredients
                     SET DishID = ?,
                         IngredientID = ?,
                         QuantityPerStudent = ?
                     WHERE DishIngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dishID);
            ps.setInt(2, ingredientID);
            ps.setDouble(3, quantityPerStudent);
            ps.setInt(4, dishIngredientID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update dish ingredient error: " + e.getMessage());
        }

        return false;
    }

    public boolean deleteDishIngredient(int dishIngredientID) {
        String sql = "DELETE FROM DishIngredients WHERE DishIngredientID = ?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dishIngredientID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete dish ingredient error: " + e.getMessage());
        }

        return false;
    }
}
