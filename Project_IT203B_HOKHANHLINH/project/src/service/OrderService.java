package service;

import util.DBConnection;
import java.sql.*;

public class OrderService {

    public void checkout(int userId, int productId, int quantity) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // tạo order
            String orderSql = "INSERT INTO orders(user_id, total_price, status) VALUES(?,?,?)";
            PreparedStatement psOrder = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
            psOrder.setInt(1, userId);
            psOrder.setDouble(2, 1000);
            psOrder.setString(3, "PENDING");
            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            rs.next();
            int orderId = rs.getInt(1);

            // order detail
            String detailSql = "INSERT INTO order_details(order_id, product_id, quantity, price) VALUES(?,?,?,?)";
            PreparedStatement psDetail = conn.prepareStatement(detailSql);
            psDetail.setInt(1, orderId);
            psDetail.setInt(2, productId);
            psDetail.setInt(3, quantity);
            psDetail.setDouble(4, 1000);
            psDetail.executeUpdate();

            // trừ kho
            String updateStock = "UPDATE products SET stock = stock - ? WHERE id = ?";
            PreparedStatement psStock = conn.prepareStatement(updateStock);
            psStock.setInt(1, quantity);
            psStock.setInt(2, productId);
            psStock.executeUpdate();

            conn.commit();
            System.out.println("Đặt hàng thành công!");

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception ex) {}
            e.printStackTrace();
        }
    }
}