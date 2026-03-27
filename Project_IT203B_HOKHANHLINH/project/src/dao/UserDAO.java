package dao;

import model.User;
import util.DBConnection;

import java.sql.*;

public class UserDAO {

    public void insert(User user) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO users(name, email, password, phone, address, role) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setString(6, "CUSTOMER");

            ps.executeUpdate();
            System.out.println("Đăng ký thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User findByEmail(String email) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                return u;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}