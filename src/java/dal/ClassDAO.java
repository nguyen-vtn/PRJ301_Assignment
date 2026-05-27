/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.ClassRoom;

/**
 *
 * @author VuongNguyen
 */
public class ClassDAO extends DBContext {

    public List<ClassRoom> getAllClasses() {
        List<ClassRoom> list = new ArrayList<>();

        String sql = """
                     SELECT c.ClassID, c.ClassName, c.LevelID, l.LevelName,
                            c.TeacherID, u.FullName AS TeacherName, c.Status
                     FROM Classes c
                     JOIN Levels l ON c.LevelID = l.LevelID
                     LEFT JOIN Users u ON c.TeacherID = u.UserID
                     ORDER BY c.ClassID
                     """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ClassRoom c = new ClassRoom(
                        rs.getInt("ClassID"),
                        rs.getString("ClassName"),
                        rs.getInt("LevelID"),
                        rs.getString("LevelName"),
                        rs.getInt("TeacherID"),
                        rs.getString("TeacherName"),
                        rs.getBoolean("Status")
                );

                list.add(c);
            }

        } catch (Exception e) {
            System.out.println("Get all classes error: " + e.getMessage());
        }

        return list;
    }

    public List<ClassRoom> getActiveClasses() {
        List<ClassRoom> list = new ArrayList<>();

        String sql = """
                 SELECT c.ClassID, c.ClassName, c.LevelID, l.LevelName,
                        c.TeacherID, u.FullName AS TeacherName, c.Status
                 FROM Classes c
                 JOIN Levels l ON c.LevelID = l.LevelID
                 LEFT JOIN Users u ON c.TeacherID = u.UserID
                 WHERE c.Status = 1
                 ORDER BY c.ClassID
                 """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ClassRoom c = new ClassRoom(
                        rs.getInt("ClassID"),
                        rs.getString("ClassName"),
                        rs.getInt("LevelID"),
                        rs.getString("LevelName"),
                        rs.getInt("TeacherID"),
                        rs.getString("TeacherName"),
                        rs.getBoolean("Status")
                );

                list.add(c);
            }

        } catch (Exception e) {
            System.out.println("Get active classes error: " + e.getMessage());
        }

        return list;
    }
}
