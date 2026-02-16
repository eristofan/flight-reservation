package com.airline.dao;

import com.airline.model.User;
import com.airline.utils.DBConnection;
import com.airline.utils.PasswordUtil;

import java.sql.*;

public class UserDAO {

    public boolean register(User user) {
        String sql = "INSERT INTO users(full_name, email, username, password, role) VALUES (?, ?, ?, ?, 'CUSTOMER')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getUsername());
            ps.setString(4, PasswordUtil.hashPassword(user.getPassword()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }

            String storedPassword = rs.getString("password");
            if (!PasswordUtil.verifyPassword(password, storedPassword)) {
                return null;
            }

            if (!storedPassword.contains(":")) {
                upgradeLegacyPassword(conn, rs.getInt("id"), password);
            }

            User u = new User();
            u.setId(rs.getInt("id"));
            u.setFullName(rs.getString("full_name"));
            u.setEmail(rs.getString("email"));
            u.setUsername(rs.getString("username"));
            u.setRole(rs.getString("role"));
            return u;
        } catch (SQLException | IllegalStateException e) {
            throw new IllegalStateException("Unable to authenticate due to database error", e);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void upgradeLegacyPassword(Connection conn, int userId, String rawPassword) {
        String sql = "UPDATE users SET password=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hashPassword(rawPassword));
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException ignored) {
            // Login already succeeded; skip upgrade on transient DB issues.
        }
    }
}
