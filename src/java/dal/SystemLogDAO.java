package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SystemLogDAO extends DBContext {

    public boolean addLog(int userID, String action, String tableName,
            int recordID, String description) {

        String sql = """
                     INSERT INTO SystemLogs(UserID, Action, TableName, RecordID, Description)
                     VALUES (?, ?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userID);
            ps.setString(2, action);
            ps.setString(3, tableName);
            ps.setInt(4, recordID);
            ps.setString(5, description);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add system log error: " + e.getMessage());
        }

        return false;
    }
}
