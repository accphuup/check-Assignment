/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import model.User;
import dal.DBContext; 
import java.sql.*; 
import model.Role;

/**
 *
 * @author Admin
 */
public class UserDAO {
    // Hàm phụ trợ map ResultSet sang User
    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id")); u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password")); u.setFullname(rs.getString("fullname")); u.setEmail(rs.getString("email"));
        Role r = new Role(); r.setId(rs.getInt("role_id")); r.setName(rs.getString("role_name"));
        u.setRole(r); return u;
    }

    public User checkLogin(String user, String pass) {
        String sql = "SELECT u.*, r.name as role_name FROM Users u JOIN Roles r ON u.role_id = r.id WHERE u.username = ? AND u.password = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user); ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapUser(rs); }
        } catch (Exception e) { e.printStackTrace(); } return null;
    }

    public boolean register(User u) {
        String sql = "INSERT INTO Users (username, password, fullname, email, role_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getUsername()); ps.setString(2, u.getPassword()); ps.setString(3, u.getFullname()); ps.setString(4, u.getEmail()); ps.setInt(5, u.getRole().getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { return false; }
    }

    public User findByUsernameAndEmail(String user, String email) {
        String sql = "SELECT u.*, r.name as role_name FROM Users u JOIN Roles r ON u.role_id = r.id WHERE u.username = ? AND u.email = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user); ps.setString(2, email);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapUser(rs); }
        } catch (Exception e) { e.printStackTrace(); } return null;
    }

    public void updatePassword(int id, String newPass) {
        String sql = "UPDATE Users SET password = ? WHERE id = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPass); ps.setInt(2, id); ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateProfile(int id, String name, String email) {
        String sql = "UPDATE Users SET fullname = ?, email = ? WHERE id = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name); ps.setString(2, email); ps.setInt(3, id); ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
