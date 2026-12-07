package ca.gbc.comp3074.echavarria_jorge;

import android.content.Context;

import java.util.List;

public class OrderManager {

    public static Order createOrder(
            Context context,
            String customerName,
            String phone,
            String pickupTime
    ) {

        StringBuilder itemSummary =
                new StringBuilder();

        for (CartManager.CartItem item :
                CartManager.getItems()) {

            itemSummary
                    .append(item.name)
                    .append(" x")
                    .append(item.quantity)
                    .append("\n");
        }

        Order order = new Order();

        order.customerName = customerName;
        order.phone = phone;
        order.pickupTime = pickupTime;
        order.items =
                itemSummary.toString().trim();

        order.total =
                CartManager.getTotal();

        order.status = "Pending";

        long newId =
                AppDatabase
                        .getInstance(context)
                        .orderDao()
                        .insert(order);

        order.orderId = (int) newId;

        return order;
    }

    public static List<Order> getOrders(
            Context context
    ) {

        return AppDatabase
                .getInstance(context)
                .orderDao()
                .getAllOrders();
    }
}