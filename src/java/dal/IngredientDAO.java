package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Ingredient;

public class IngredientDAO extends DBContext {

    public List<Ingredient> getAllIngredients() {
        List<Ingredient> list = new ArrayList<>();

        String sql = """
                     SELECT IngredientID, IngredientName, Unit, QuantityInStock, Status
                     FROM Ingredients
                     ORDER BY IngredientID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ingredient ingredient = new Ingredient(
                        rs.getInt("IngredientID"),
                        rs.getString("IngredientName"),
                        rs.getString("Unit"),
                        rs.getDouble("QuantityInStock"),
                        rs.getBoolean("Status")
                );

                list.add(ingredient);
            }

        } catch (Exception e) {
            System.out.println("Get all ingredients error: " + e.getMessage());
        }

        return list;
    }

    public Ingredient getIngredientByID(int ingredientID) {
        String sql = """
                     SELECT IngredientID, IngredientName, Unit, QuantityInStock, Status
                     FROM Ingredients
                     WHERE IngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ingredientID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Ingredient(
                            rs.getInt("IngredientID"),
                            rs.getString("IngredientName"),
                            rs.getString("Unit"),
                            rs.getDouble("QuantityInStock"),
                            rs.getBoolean("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get ingredient by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean addIngredient(String ingredientName, String unit,
            double quantityInStock, boolean status) {

        String sql = """
                     INSERT INTO Ingredients(IngredientName, Unit, QuantityInStock, Status)
                     VALUES (?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ingredientName);
            ps.setString(2, unit);
            ps.setDouble(3, quantityInStock);
            ps.setBoolean(4, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add ingredient error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateIngredient(int ingredientID, String ingredientName,
            String unit, double quantityInStock, boolean status) {

        String sql = """
                     UPDATE Ingredients
                     SET IngredientName = ?,
                         Unit = ?,
                         QuantityInStock = ?,
                         Status = ?
                     WHERE IngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ingredientName);
            ps.setString(2, unit);
            ps.setDouble(3, quantityInStock);
            ps.setBoolean(4, status);
            ps.setInt(5, ingredientID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update ingredient error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateIngredientStatus(int ingredientID, boolean status) {
        String sql = """
                     UPDATE Ingredients
                     SET Status = ?
                     WHERE IngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, status);
            ps.setInt(2, ingredientID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update ingredient status error: " + e.getMessage());
        }

        return false;
    }

    public List<Ingredient> getActiveIngredients() {
        List<Ingredient> list = new ArrayList<>();

        String sql = """
                     SELECT IngredientID, IngredientName, Unit, QuantityInStock, Status
                     FROM Ingredients
                     WHERE Status = 1
                     ORDER BY IngredientID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ingredient ingredient = new Ingredient(
                        rs.getInt("IngredientID"),
                        rs.getString("IngredientName"),
                        rs.getString("Unit"),
                        rs.getDouble("QuantityInStock"),
                        rs.getBoolean("Status")
                );

                list.add(ingredient);
            }

        } catch (Exception e) {
            System.out.println("Get active ingredients error: " + e.getMessage());
        }

        return list;
    }
}
