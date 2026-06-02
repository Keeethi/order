package com.tap.DAO;

import java.util.List;
import com.tap.model.order;

public interface orderDAO {

    void addOrder(order o);

    order getOrder(int orderId);

    void updateOrder(order o);

    void deleteOrder(int orderId);

    List<order> getAllOrders();
}