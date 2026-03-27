package dao;

import util.DBConnection;
import java.sql.*;
import java.util.*;

public class CategoryDAO {

    public void insert(String name) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO categories(name) VALUES(?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.executeUpdate();

            System.out.println("Thêm danh mục thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getAll() {
        List<String> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM categories WHERE status = true";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }
    // UPDATE
    public void update(int id, String name) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE categories SET name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(" Cập nhật thành công!");
            } else {
                System.out.println("Không tìm thấy ID!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE (soft delete)
    public void delete(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE categories SET status=false WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Đã xóa (ẩn) category!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}