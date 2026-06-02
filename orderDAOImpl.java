package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.orderDAO;
import com.tap.model.order;
import com.tap.utility.DBConnection;

public class orderDAOImpl implements orderDAO {

    Connection con = DBConnection.getConnection();

    @Override
    public void addOrder(order o) {

        String query =
                "INSERT INTO orders(userId,restaurantId,totalAmount,status) VALUES(?,?,?,?)";

        try {

            PreparedStatement stmt = con.prepareStatement(query);

            stmt.setInt(1, o.getUserId());
            stmt.setInt(2, o.getRestaurantId());
            stmt.setFloat(3, o.getTotalAmount());
            stmt.setString(4, o.getStatus());

            int i = stmt.executeUpdate();

            System.out.println(i + " Order Inserted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public order getOrder(int orderId) {
        return null;
    }

    @Override
    public void updateOrder(order o) {

    }

    @Override
    public void deleteOrder(int orderId) {

    }

    @Override
    public List<order> getAllOrders() {
        return new ArrayList<>();
    }
}