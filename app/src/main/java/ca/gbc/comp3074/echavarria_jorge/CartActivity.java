package ca.gbc.comp3074.echavarria_jorge;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class CartActivity extends AppCompatActivity {

    private TextView textCartProduct;
    private TextView textCartQuantity;
    private TextView textCartPrice;
    private TextView textSubtotal;
    private TextView textTax;
    private TextView textTotal;

    private Button buttonCheckout;
    private Button buttonContinueShopping;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        textCartProduct =
                findViewById(R.id.textCartProduct);

        textCartQuantity =
                findViewById(R.id.textCartQuantity);

        textCartPrice =
                findViewById(R.id.textCartPrice);

        textSubtotal =
                findViewById(R.id.textSubtotal);

        textTax =
                findViewById(R.id.textTax);

        textTotal =
                findViewById(R.id.textTotal);

        buttonCheckout =
                findViewById(R.id.buttonCheckout);

        buttonContinueShopping =
                findViewById(R.id.buttonContinueShopping);

        displayCart();

        buttonContinueShopping.setOnClickListener(v ->
                finish()
        );
        buttonCheckout.setOnClickListener(v -> {

            if (CartManager.isEmpty()) {
                return;
            }

            Intent intent =
                    new Intent(
                            CartActivity.this,
                            CheckoutActivity.class
                    );

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayCart();
    }

    private void displayCart() {

        if (CartManager.isEmpty()) {

            textCartProduct.setText("Your cart is empty");
            textCartQuantity.setText("");
            textCartPrice.setText("");

            textSubtotal.setText("Subtotal: $0.00");
            textTax.setText("HST (13%): $0.00");
            textTotal.setText("Total: $0.00");

            return;
        }

        StringBuilder products = new StringBuilder();
        StringBuilder quantities = new StringBuilder();
        StringBuilder prices = new StringBuilder();

        for (CartManager.CartItem item :
                CartManager.getItems()) {

            products
                    .append(item.name)
                    .append("\n");

            quantities
                    .append("Quantity: ")
                    .append(item.quantity)
                    .append("\n");

            prices
                    .append(
                            String.format(
                                    "$%.2f each",
                                    item.price
                            )
                    )
                    .append("\n");
        }

        textCartProduct.setText(
                products.toString().trim()
        );

        textCartQuantity.setText(
                quantities.toString().trim()
        );

        textCartPrice.setText(
                prices.toString().trim()
        );

        textSubtotal.setText(
                String.format(
                        "Subtotal: $%.2f",
                        CartManager.getSubtotal()
                )
        );

        textTax.setText(
                String.format(
                        "HST (13%%): $%.2f",
                        CartManager.getTax()
                )
        );

        textTotal.setText(
                String.format(
                        "Total: $%.2f",
                        CartManager.getTotal()
                )
        );
    }
}