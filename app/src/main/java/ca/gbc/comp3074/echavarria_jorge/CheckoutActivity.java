package ca.gbc.comp3074.echavarria_jorge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity
        extends AppCompatActivity {

    private EditText editCustomerName;
    private EditText editPhone;
    private EditText editPickupTime;

    @Override
    protected void onCreate(
            Bundle savedInstanceState
    ) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_checkout
        );

        editCustomerName =
                findViewById(
                        R.id.editCustomerName
                );

        editPhone =
                findViewById(
                        R.id.editPhone
                );

        editPickupTime =
                findViewById(
                        R.id.editPickupTime
                );

        TextView textCheckoutTotal =
                findViewById(
                        R.id.textCheckoutTotal
                );

        Button buttonPlaceOrder =
                findViewById(
                        R.id.buttonPlaceOrder
                );

        Button buttonBackCart =
                findViewById(
                        R.id.buttonBackCart
                );

        textCheckoutTotal.setText(
                String.format(
                        "Order Total: $%.2f",
                        CartManager.getTotal()
                )
        );

        buttonPlaceOrder.setOnClickListener(
                v -> validateOrder()
        );

        buttonBackCart.setOnClickListener(
                v -> finish()
        );
    }

    private void validateOrder() {

        String customerName =
                editCustomerName
                        .getText()
                        .toString()
                        .trim();

        String phone =
                editPhone
                        .getText()
                        .toString()
                        .trim();

        String pickupTime =
                editPickupTime
                        .getText()
                        .toString()
                        .trim();

        if (customerName.isEmpty()) {

            editCustomerName.setError(
                    "Enter customer name"
            );

            return;
        }

        if (phone.isEmpty()) {

            editPhone.setError(
                    "Enter phone number"
            );

            return;
        }

        if (pickupTime.isEmpty()) {

            editPickupTime.setError(
                    "Enter pickup time"
            );

            return;
        }

        if (CartManager.isEmpty()) {
            finish();
            return;
        }

        Order order =
                OrderManager.createOrder(
                        this,
                        customerName,
                        phone,
                        pickupTime
                );

        CartManager.clearCart();

        Intent intent =
                new Intent(
                        CheckoutActivity.this,
                        OrderConfirmationActivity.class
                );

        intent.putExtra(
                "orderId",
                order.orderId
        );

        intent.putExtra(
                "customerName",
                order.customerName
        );

        intent.putExtra(
                "pickupTime",
                order.pickupTime
        );

        intent.putExtra(
                "total",
                order.total
        );

        startActivity(intent);

        finish();
    }
}