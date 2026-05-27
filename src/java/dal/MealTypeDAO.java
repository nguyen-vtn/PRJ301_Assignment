package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.MealType;

public class MealTypeDAO extends DBContext {

    public List<MealType> getAllMealTypes() {
        List<MealType> list = new ArrayList<>();

        String sql = """
                     SELECT MealTypeID, MealTypeName
                     FROM MealTypes
                     ORDER BY MealTypeID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MealType mealType = new MealType(
                        rs.getInt("MealTypeID"),
                        rs.getString("MealTypeName")
                );

                list.add(mealType);
            }

        } catch (Exception e) {
            System.out.println("Get all meal types error: " + e.getMessage());
        }

        return list;
    }
}
