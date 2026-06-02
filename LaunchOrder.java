package com.tap.utility;

import java.util.Scanner;

import com.tap.DAOImpl.orderDAOImpl;
import com.tap.model.order;

public class LaunchOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ORDER INSERT =====");

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.print("Enter Restaurant ID: ");
        int restaurantId = sc.nextInt();

        System.out.print("Enter Total Amount: ");
        float totalAmount = sc.nextFloat();

        sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        order o = new order();

        o.setUserId(userId);
        o.setRestaurantId(restaurantId);
        o.setTotalAmount(totalAmount);
        o.setStatus(status);

        orderDAOImpl dao = new orderDAOImpl();
         dao.addOrder(o);

        System.out.println("Order Added Successfully");
        System.out.println(o);

        sc.close();
    }
}