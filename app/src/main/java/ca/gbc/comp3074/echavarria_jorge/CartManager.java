package ca.gbc.comp3074.echavarria_jorge;

import java.util.ArrayList;

public class CartManager {

    public static class CartItem {

        public String name;
        public double price;
        public int quantity;

        public CartItem(
                String name,
                double price,
                int quantity
        ) {

            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }
    }

    private static final ArrayList<CartItem> items =
            new ArrayList<>();

    public static void addItem(
            String name,
            double price,
            int qty
    ) {

        for (CartItem item : items) {

            if (item.name.equals(name)) {

                item.quantity += qty;

                return;
            }
        }

        items.add(
                new CartItem(
                        name,
                        price,
                        qty
                )
        );
    }

    public static ArrayList<CartItem> getItems() {
        return items;
    }

    // Add one
    public static void increaseQuantity(
            CartItem item
    ) {

        item.quantity++;
    }

    // Remove one
    public static void decreaseQuantity(
            CartItem item
    ) {

        if (item.quantity > 1) {

            item.quantity--;

        } else {

            items.remove(item);
        }
    }

    // Remove product
    public static void removeItem(
            CartItem item
    ) {

        items.remove(item);
    }

    public static double getSubtotal() {

        double subtotal = 0;

        for (CartItem item : items) {

            subtotal +=
                    item.getSubtotal();
        }

        return subtotal;
    }

    public static double getTax() {

        return getSubtotal() * 0.13;
    }

    public static double getTotal() {

        return getSubtotal()
                + getTax();
    }

    public static boolean isEmpty() {

        return items.isEmpty();
    }

    public static void clearCart() {

        items.clear();
    }
}