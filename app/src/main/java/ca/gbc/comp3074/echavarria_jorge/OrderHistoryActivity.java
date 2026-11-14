package ca.gbc.comp3074.echavarria_jorge;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderHistoryActivity
        extends AppCompatActivity {

    private TextView textOrderHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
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

        displayOrders();

        buttonBack.setOnClickListener(v ->
                finish()
        );
    }

    private void displayOrders() {

        if (OrderManager.getOrders().isEmpty()) {

            textOrderHistory.setText(
                    "No orders yet."
            );

            return;
        }

        StringBuilder history =
                new StringBuilder();

        for (OrderManager.Order order :
                OrderManager.getOrders()) {

            history.append(
                    "Order #"
            );

            history.append(
                    order.orderId
            );

            history.append("\n");

            history.append(
                    "Customer: "
            );

            history.append(
                    order.customerName
            );

            history.append("\n");

            history.append(
                    order.items
            );

            history.append("\n");

            history.append(
                    "Pickup: "
            );

            history.append(
                    order.pickupTime
            );

            history.append("\n");

            history.append(
                    String.format(
                            "Total: $%.2f",
                            order.total
                    )
            );

            history.append("\n");

            history.append(
                    "Status: "
            );

            history.append(
                    order.status
            );

            history.append(
                    "\n\n--------------------\n\n"
            );
        }

        textOrderHistory.setText(
                history.toString()
        );
    }
}