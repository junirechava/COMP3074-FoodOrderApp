package ca.gbc.comp3074.echavarria_jorge;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    private EditText editCustomerName;
    private EditText editPhone;
    private EditText editPickupTime;

    private TextView textCheckoutTotal;

    private Button buttonPlaceOrder;
    private Button buttonBackCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        editCustomerName =
                findViewById(R.id.editCustomerName);

        editPhone =
                findViewById(R.id.editPhone);

        editPickupTime =
                findViewById(R.id.editPickupTime);

        textCheckoutTotal =
                findViewById(R.id.textCheckoutTotal);

        buttonPlaceOrder =
                findViewById(R.id.buttonPlaceOrder);

        buttonBackCart =
                findViewById(R.id.buttonBackCart);

        textCheckoutTotal.setText(
                String.format(
                        "Order Total: $%.2f",
                        CartManager.getTotal()
                )
        );

        buttonPlaceOrder.setOnClickListener(v ->
                validateOrder()
        );

        buttonBackCart.setOnClickListener(v ->
                finish()
        );
    }

    private void validateOrder() {

        String customerName =
                editCustomerName.getText()
                        .toString().trim();

        String phone =
                editPhone.getText()
                        .toString().trim();

        String pickupTime =
                editPickupTime.getText()
                        .toString().trim();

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

        OrderManager.Order order =
                OrderManager.createOrder(
                        customerName,
                        phone,
                        pickupTime
                );

        CartManager.clearCart();

        android.content.Intent intent =
                new android.content.Intent(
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