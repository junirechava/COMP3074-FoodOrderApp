package ca.gbc.comp3074.echavarria_jorge;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class OrderHistoryActivity
        extends AppCompatActivity {

    private TextView textOrderHistory;

    @Override
    protected void onCreate(
            Bundle savedInstanceState
    ) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_order_history
        );

        textOrderHistory =
                findViewById(
                        R.id.textOrderHistory
                );

        Button buttonBack =
                findViewById(
                        R.id.buttonHistoryBack
                );

        buttonBack.setOnClickListener(
                v -> finish()
        );
    }

    @Override
    protected void onResume() {

        super.onResume();

        displayOrders();
    }

    private void displayOrders() {

        List<Order> orders =
                OrderManager.getOrders(this);

        if (orders.isEmpty()) {

            textOrderHistory.setText(
                    "No orders yet."
            );

            return;
        }

        StringBuilder history =
                new StringBuilder();

        for (Order order : orders) {

            history.append("Order #")
                    .append(order.orderId)
                    .append("\n");

            history.append("Customer: ")
                    .append(order.customerName)
                    .append("\n");

            history.append("Phone: ")
                    .append(order.phone)
                    .append("\n");

            history.append(order.items)
                    .append("\n");

            history.append("Pickup: ")
                    .append(order.pickupTime)
                    .append("\n");

            history.append(
                    String.format(
                            "Total: $%.2f",
                            order.total
                    )
            );

            history.append("\n");

            history.append("Status: ")
                    .append(order.status);

            history.append(
                    "\n\n--------------------\n\n"
            );
        }

        textOrderHistory.setText(
                history.toString().trim()
        );
    }
}