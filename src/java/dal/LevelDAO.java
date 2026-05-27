package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Level;

public class LevelDAO extends DBContext {

    public List<Level> getAllLevels() {
        List<Level> list = new ArrayList<>();

        String sql = """
                     SELECT LevelID, LevelName, Description
                     FROM Levels
                     ORDER BY LevelID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Level level = new Level(
                        rs.getInt("LevelID"),
                        rs.getString("LevelName"),
                        rs.getString("Description")
                );

                list.add(level);
            }

        } catch (Exception e) {
            System.out.println("Get all levels error: " + e.getMessage());
        }

        return list;
    }
}
