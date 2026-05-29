package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Ingredient;
import model.IngredientImport;

public class IngredientImportDAO extends DBContext {

    public List<IngredientImport> getAllImports() {
        List<IngredientImport> list = new ArrayList<>();

        String sql = """
                     SELECT 
                         ii.ImportID,
                         ii.ImportDate,
                         ii.IngredientID,
                         i.IngredientName,
                         i.Unit,
                         ii.Quantity,
                         ii.UnitPrice,
                         ii.TotalPrice,
                         ii.SupplierName,
                         ii.Note,
                         ii.CreatedBy,
                         u.FullName AS CreatedByName
                     FROM IngredientImports ii
                     JOIN Ingredients i ON ii.IngredientID = i.IngredientID
                     LEFT JOIN Users u ON ii.CreatedBy = u.UserID
                     ORDER BY ii.ImportID DESC
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                IngredientImport item = new IngredientImport(
                        rs.getInt("ImportID"),
                        rs.getDate("ImportDate"),
                        rs.getInt("IngredientID"),
                        rs.getString("IngredientName"),
                        rs.getString("Unit"),
                        rs.getDouble("Quantity"),
                        rs.getDouble("UnitPrice"),
                        rs.getDouble("TotalPrice"),
                        rs.getString("SupplierName"),
                        rs.getString("Note"),
                        rs.getInt("CreatedBy"),
                        rs.getString("CreatedByName"),
                        null
                );

                list.add(item);
            }

        } catch (Exception e) {
            System.out.println("Get all ingredient imports error: " + e.getMessage());
        }

        return list;
    }

    public List<Ingredient> getActiveIngredients() {
        List<Ingredient> list = new ArrayList<>();

        String sql = """
                     SELECT IngredientID, IngredientName, Unit, QuantityInStock, Status
                     FROM Ingredients
                     WHERE Status = 1
                     ORDER BY IngredientName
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

    public boolean addImport(Date importDate, int ingredientID, double quantity,
            double unitPrice, String supplierName, String note, int createdBy) {

        Connection conn = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            boolean totalPriceComputed = isTotalPriceComputed(conn);

            String insertSql;

            if (totalPriceComputed) {
                insertSql = """
                            INSERT INTO IngredientImports
                            (IngredientID, Quantity, UnitPrice, ImportDate, SupplierName, CreatedBy, Note)
                            VALUES (?, ?, ?, ?, ?, ?, ?)
                            """;
            } else {
                insertSql = """
                            INSERT INTO IngredientImports
                            (IngredientID, Quantity, UnitPrice, TotalPrice, ImportDate, SupplierName, CreatedBy, Note)
                            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                            """;
            }

            int insertedRows;

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, ingredientID);
                ps.setDouble(2, quantity);
                ps.setDouble(3, unitPrice);

                if (totalPriceComputed) {
                    ps.setDate(4, importDate);
                    ps.setString(5, supplierName);
                    ps.setInt(6, createdBy);
                    ps.setString(7, note);
                } else {
                    double totalPrice = quantity * unitPrice;

                    ps.setDouble(4, totalPrice);
                    ps.setDate(5, importDate);
                    ps.setString(6, supplierName);
                    ps.setInt(7, createdBy);
                    ps.setString(8, note);
                }

                insertedRows = ps.executeUpdate();
            }

            if (insertedRows <= 0) {
                conn.rollback();
                return false;
            }

            String updateStockSql = """
                                    UPDATE Ingredients
                                    SET QuantityInStock = QuantityInStock + ?
                                    WHERE IngredientID = ?
                                    """;

            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setDouble(1, quantity);
                ps.setInt(2, ingredientID);
                ps.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Add ingredient import error: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Rollback ingredient import error: " + ex.getMessage());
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

        return false;
    }

    private boolean isTotalPriceComputed(Connection conn) {
        String sql = """
                     SELECT COLUMNPROPERTY(
                         OBJECT_ID('dbo.IngredientImports'),
                         'TotalPrice',
                         'IsComputed'
                     ) AS IsComputed
                     """;

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("IsComputed") == 1;
            }

        } catch (Exception e) {
            System.out.println("Check TotalPrice computed error: " + e.getMessage());
        }

        return false;
    }
}
