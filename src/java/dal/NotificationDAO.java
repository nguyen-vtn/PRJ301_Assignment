package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Notification;

public class NotificationDAO extends DBContext {

    public int createNotification(String title, String message, String notificationType,
            int relatedID, int createdBy) {

        String sql = """
                     INSERT INTO Notifications
                     (Title, Message, NotificationType, RelatedID, CreatedBy)
                     VALUES (?, ?, ?, ?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, title);
            ps.setString(2, message);
            ps.setString(3, notificationType);
            ps.setInt(4, relatedID);
            ps.setInt(5, createdBy);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Create notification error: " + e.getMessage());
        }

        return 0;
    }

    public boolean sendNotificationToUser(int notificationID, int userID) {
        String sql = """
                     INSERT INTO UserNotifications(NotificationID, UserID)
                     VALUES (?, ?)
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, notificationID);
            ps.setInt(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Send notification to user error: " + e.getMessage());
        }

        return false;
    }

    public void sendAbsenceNotificationToRelatedUsers(int notificationID, int studentID) {
        sendToTeacher(notificationID, studentID);
        sendToUsersByRole(notificationID, "Manager");
        sendToUsersByRole(notificationID, "KitchenStaff");
    }

    private void sendToTeacher(int notificationID, int studentID) {
        String sql = """
                     SELECT c.TeacherID
                     FROM Students s
                     JOIN Classes c ON s.ClassID = c.ClassID
                     WHERE s.StudentID = ?
                     AND c.TeacherID IS NOT NULL
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int teacherID = rs.getInt("TeacherID");
                    sendNotificationToUser(notificationID, teacherID);
                }
            }

        } catch (Exception e) {
            System.out.println("Send notification to teacher error: " + e.getMessage());
        }
    }

    private void sendToUsersByRole(int notificationID, String roleName) {
        String sql = """
                     SELECT u.UserID
                     FROM Users u
                     JOIN Roles r ON u.RoleID = r.RoleID
                     WHERE r.RoleName = ?
                     AND u.Status = 1
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roleName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    sendNotificationToUser(notificationID, rs.getInt("UserID"));
                }
            }

        } catch (Exception e) {
            System.out.println("Send notification by role error: " + e.getMessage());
        }
    }

    public List<Notification> getNotificationsByUserID(int userID) {
        List<Notification> list = new ArrayList<>();

        String sql = """
             SELECT un.UserNotificationID,
                    n.NotificationID,
                    n.Title,
                    n.Message,
                    n.NotificationType,
                    n.RelatedID,
                    n.CreatedAt AS CreatedAt,
                    un.IsRead,
                    un.ReadAt AS ReadAt
             FROM UserNotifications un
             JOIN Notifications n ON un.NotificationID = n.NotificationID
             WHERE un.UserID = ?
             AND n.Status = 1
             ORDER BY n.CreatedAt DESC
             """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Notification notification = new Notification(
                            rs.getInt("UserNotificationID"),
                            rs.getInt("NotificationID"),
                            rs.getString("Title"),
                            rs.getString("Message"),
                            rs.getString("NotificationType"),
                            rs.getInt("RelatedID"),
                            rs.getTimestamp("CreatedAt"),
                            rs.getBoolean("IsRead"),
                            rs.getTimestamp("ReadAt")
                    );

                    list.add(notification);
                }
            }

        } catch (Exception e) {
            System.out.println("Get notifications by user ID error: " + e.getMessage());
        }

        return list;
    }

    public boolean markAsRead(int userNotificationID, int userID) {
        String sql = """
                     UPDATE UserNotifications
                     SET IsRead = 1,
                         ReadAt = GETDATE()
                     WHERE UserNotificationID = ?
                     AND UserID = ?
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userNotificationID);
            ps.setInt(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Mark notification as read error: " + e.getMessage());
        }

        return false;
    }

    public int countUnreadNotifications(int userID) {
        String sql = """
                     SELECT COUNT(*) AS Total
                     FROM UserNotifications un
                     JOIN Notifications n ON un.NotificationID = n.NotificationID
                     WHERE un.UserID = ?
                     AND un.IsRead = 0
                     AND n.Status = 1
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Total");
                }
            }

        } catch (Exception e) {
            System.out.println("Count unread notifications error: " + e.getMessage());
        }

        return 0;
    }

    public boolean deleteNotificationForUser(int userNotificationID, int userID) {
        String sql = """
                 DELETE FROM UserNotifications
                 WHERE UserNotificationID = ?
                 AND UserID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userNotificationID);
            ps.setInt(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete notification for user error: " + e.getMessage());
        }

        return false;
    }
}
