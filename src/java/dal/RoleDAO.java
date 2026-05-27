package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Role;

public class RoleDAO extends DBContext {

    public List<Role> getAllRoles() {
        List<Role> list = new ArrayList<>();

        String sql = "SELECT RoleID, RoleName FROM Roles ORDER BY RoleID";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Role role = new Role(
                        rs.getInt("RoleID"),
                        rs.getString("RoleName")
                );

                list.add(role);
            }

        } catch (Exception e) {
            System.out.println("Get all roles error: " + e.getMessage());
        }

        return list;
    }
}
