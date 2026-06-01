/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.IngredientImport;

/**
 *
 * @author VuongNguyen
 */

public class ParentIngredientImportDAO extends DBContext {

    public List<IngredientImport> getImportsByDateRange(Date fromDate, Date toDate) {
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
                     WHERE ii.ImportDate BETWEEN ? AND ?
                     ORDER BY ii.ImportDate DESC, ii.ImportID DESC
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, fromDate);
            ps.setDate(2, toDate);

            try (ResultSet rs = ps.executeQuery()) {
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
            }

        } catch (Exception e) {
            System.out.println("Get parent ingredient imports error: " + e.getMessage());
        }

        return list;
    }
}
