/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author VuongNguyen
 */
public class UserDAO extends DBContext {

    public User login(String username, String password) {
        String sql = """
                 SELECT u.UserID, u.Username, u.Password, u.FullName,
                        u.Email, u.Phone, u.RoleID, r.RoleName, u.Status
                 FROM Users u
                 JOIN Roles r ON u.RoleID = r.RoleID
                 WHERE u.Username = ?
                 AND u.Password = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("UserID"),
                            rs.getString("Username"),
                            rs.getString("Password"),
                            rs.getString("FullName"),
                            rs.getString("Email"),
                            rs.getString("Phone"),
                            rs.getInt("RoleID"),
                            rs.getString("RoleName"),
                            rs.getInt("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return null;
    }

    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();

        String sql = """
                 SELECT u.UserID, u.Username, u.Password, u.FullName,
                        u.Email, u.Phone, u.RoleID, r.RoleName, u.Status
                 FROM Users u
                 JOIN Roles r ON u.RoleID = r.RoleID
                 ORDER BY u.UserID
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User(
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("Password"),
                        rs.getString("FullName"),
                        rs.getString("Email"),
                        rs.getString("Phone"),
                        rs.getInt("RoleID"),
                        rs.getString("RoleName"),
                        rs.getInt("Status")
                );

                list.add(user);
            }

        } catch (Exception e) {
            System.out.println("Get all users error: " + e.getMessage());
        }

        return list;
    }

    public boolean addUser(String username, String password, String fullName,
            String email, String phone, int roleID, int status) {

        String sql = """
                 INSERT INTO Users(Username, Password, FullName, Email, Phone, RoleID, Status)
                 VALUES (?, ?, ?, ?, ?, ?, ?)
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, fullName);
            ps.setString(4, email);
            ps.setString(5, phone);
            ps.setInt(6, roleID);
            ps.setInt(7, status);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add user error: " + e.getMessage());
        }

        return false;
    }

    public User getUserByID(int userID) {
        String sql = """
                 SELECT u.UserID, u.Username, u.Password, u.FullName,
                        u.Email, u.Phone, u.RoleID, r.RoleName, u.Status
                 FROM Users u
                 JOIN Roles r ON u.RoleID = r.RoleID
                 WHERE u.UserID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("UserID"),
                            rs.getString("Username"),
                            rs.getString("Password"),
                            rs.getString("FullName"),
                            rs.getString("Email"),
                            rs.getString("Phone"),
                            rs.getInt("RoleID"),
                            rs.getString("RoleName"),
                            rs.getInt("Status")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Get user by ID error: " + e.getMessage());
        }

        return null;
    }

    public boolean updateUser(int userID, String password, String fullName,
            String email, String phone, int roleID, int status) {

        String sql = """
                 UPDATE Users
                 SET Password = ?,
                     FullName = ?,
                     Email = ?,
                     Phone = ?,
                     RoleID = ?,
                     Status = ?
                 WHERE UserID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, password);
            ps.setString(2, fullName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setInt(5, roleID);
            ps.setInt(6, status);
            ps.setInt(7, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update user error: " + e.getMessage());
        }

        return false;
    }

    public boolean updateUserStatus(int userID, int status) {
        String sql = """
                 UPDATE Users
                 SET Status = ?
                 WHERE UserID = ?
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, status);
            ps.setInt(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update user status error: " + e.getMessage());
        }

        return false;
    }

    public List<User> getUsersByRole(String roleName) {
        List<User> list = new ArrayList<>();

        String sql = """
                 SELECT u.UserID, u.Username, u.Password, u.FullName,
                        u.Email, u.Phone, u.RoleID, r.RoleName, u.Status
                 FROM Users u
                 JOIN Roles r ON u.RoleID = r.RoleID
                 WHERE r.RoleName = ?
                 AND u.Status = 1
                 ORDER BY u.UserID
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roleName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User user = new User(
                            rs.getInt("UserID"),
                            rs.getString("Username"),
                            rs.getString("Password"),
                            rs.getString("FullName"),
                            rs.getString("Email"),
                            rs.getString("Phone"),
                            rs.getInt("RoleID"),
                            rs.getString("RoleName"),
                            rs.getInt("Status")
                    );

                    list.add(user);
                }
            }

        } catch (Exception e) {
            System.out.println("Get users by role error: " + e.getMessage());
        }

        return list;
    }

    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        User user = dao.login("admin", "123456");

        if (user != null) {
            System.out.println("Login success!");
            System.out.println("Full name: " + user.getFullName());
            System.out.println("Role: " + user.getRoleName());
        } else {
            System.out.println("Login failed!");
        }
    }
}
