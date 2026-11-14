package ca.gbc.comp3074.echavarria_jorge;

import java.util.ArrayList;

public class OrderManager {

    public static class Order {

        public int orderId;
        public String customerName;
        public String phone;
        public String pickupTime;
        public String items;
        public double total;
        public String status;

        public Order(
                int orderId,
                String customerName,
                String phone,
                String pickupTime,
                String items,
                double total,
                String status
        ) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.phone = phone;
            this.pickupTime = pickupTime;
            this.items = items;
            this.total = total;
            this.status = status;
        }
    }

    private static final ArrayList<Order> orders =
            new ArrayList<>();

    private static int nextOrderId = 1;

    public static Order createOrder(
            String customerName,
            String phone,
            String pickupTime
    ) {

        StringBuilder itemSummary = new StringBuilder();

        for (CartManager.CartItem item :
                CartManager.getItems()) {

            itemSummary
                    .append(item.name)
                    .append(" x")
                    .append(item.quantity)
                    .append("\n");
        }

        Order order = new Order(
                nextOrderId++,
                customerName,
                phone,
                pickupTime,
                itemSummary.toString().trim(),
                CartManager.getTotal(),
                "Pending"
        );

        orders.add(order);

        return order;
    }

    public static ArrayList<Order> getOrders() {
        return orders;
    }
}