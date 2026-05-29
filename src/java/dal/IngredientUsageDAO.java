package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.IngredientUsage;

public class IngredientUsageDAO extends DBContext {

    public List<IngredientUsage> getAllUsages() {
        List<IngredientUsage> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         iu.UsageID,
                         iu.UsageDate,
                         iu.IngredientID,
                         i.IngredientName,
                         i.Unit,
                         iu.QuantityUsed,
                         iu.Note,
                         iu.UpdatedBy,
                         u.FullName AS UpdatedByName
                     FROM IngredientUsages iu
                     JOIN Ingredients i ON iu.IngredientID = i.IngredientID
                     LEFT JOIN Users u ON iu.UpdatedBy = u.UserID
                     ORDER BY iu.UsageID DESC
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                IngredientUsage item = new IngredientUsage(
                        rs.getInt("UsageID"),
                        rs.getDate("UsageDate"),
                        rs.getInt("IngredientID"),
                        rs.getString("IngredientName"),
                        rs.getString("Unit"),
                        rs.getDouble("QuantityUsed"),
                        rs.getString("Note"),
                        rs.getInt("UpdatedBy"),
                        rs.getString("UpdatedByName")
                );

                list.add(item);
            }

        } catch (Exception e) {
            System.out.println("Get all ingredient usages error: " + e.getMessage());
        }

        return list;
    }

    public double getCurrentStock(int ingredientID) {
        String sql = """
                     SELECT QuantityInStock
                     FROM Ingredients
                     WHERE IngredientID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ingredientID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("QuantityInStock");
                }
            }

        } catch (Exception e) {
            System.out.println("Get current stock error: " + e.getMessage());
        }

        return -1;
    }

    public int addUsage(Date usageDate, int ingredientID, double quantityUsed,
            String note, int updatedBy) {

        if (quantityUsed <= 0) {
            return -3;
        }

        double currentStock = getCurrentStock(ingredientID);

        if (currentStock < 0) {
            return -2;
        }

        if (currentStock < quantityUsed) {
            return -1;
        }

        String insertSql = """
                           INSERT INTO IngredientUsages
                           (IngredientID, QuantityUsed, UsageDate, UpdatedBy, Note)
                           VALUES (?, ?, ?, ?, ?)
                           """;

        String updateStockSql = """
                                UPDATE Ingredients
                                SET QuantityInStock = QuantityInStock - ?
                                WHERE IngredientID = ?
                                """;

        Connection conn = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, ingredientID);
                ps.setDouble(2, quantityUsed);
                ps.setDate(3, usageDate);
                ps.setInt(4, updatedBy);
                ps.setString(5, note);

                int insertedRows = ps.executeUpdate();

                if (insertedRows <= 0) {
                    conn.rollback();
                    return 0;
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setDouble(1, quantityUsed);
                ps.setInt(2, ingredientID);

                int updatedRows = ps.executeUpdate();

                if (updatedRows <= 0) {
                    conn.rollback();
                    return 0;
                }
            }

            conn.commit();
            return 1;

        } catch (Exception e) {
            System.out.println("Add ingredient usage error: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Rollback ingredient usage error: " + ex.getMessage());
            }

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Close connection error: " + e.getMessage());
            }
        }

        return 0;
    }
}
