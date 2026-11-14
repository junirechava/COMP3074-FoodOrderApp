package ca.gbc.comp3074.echavarria_jorge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderConfirmationActivity
        extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_order_confirmation
        );

        TextView textOrder =
                findViewById(
                        R.id.textConfirmationOrder
                );

        TextView textName =
                findViewById(
                        R.id.textConfirmationName
                );

        TextView textPickup =
                findViewById(
                        R.id.textConfirmationPickup
                );

        TextView textTotal =
                findViewById(
                        R.id.textConfirmationTotal
                );

        TextView textStatus =
                findViewById(
                        R.id.textConfirmationStatus
                );

        Button buttonReturnMenu =
                findViewById(
                        R.id.buttonReturnMenu
                );

        int orderId =
                getIntent().getIntExtra(
                        "orderId",
                        0
                );

        String customerName =
                getIntent().getStringExtra(
                        "customerName"
                );

        String pickupTime =
                getIntent().getStringExtra(
                        "pickupTime"
                );

        double total =
                getIntent().getDoubleExtra(
                        "total",
                        0
                );

        textOrder.setText(
                "Order #" + orderId
        );

        textName.setText(
                "Thank you, " + customerName
        );

        textPickup.setText(
                "Pickup Time: " + pickupTime
        );

        textTotal.setText(
                String.format(
                        "Total: $%.2f",
                        total
                )
        );

        textStatus.setText(
                "Status: Pending"
        );

        buttonReturnMenu.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            this,
                            MainActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
            finish();
        });
    }
}