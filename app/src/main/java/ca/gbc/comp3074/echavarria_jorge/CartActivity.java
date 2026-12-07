package ca.gbc.comp3074.echavarria_jorge;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity
        extends AppCompatActivity {

    private LinearLayout cartItemsContainer;

    private TextView textSubtotal;
    private TextView textTax;
    private TextView textTotal;

    @Override
    protected void onCreate(
            Bundle savedInstanceState
    ) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_cart
        );

        cartItemsContainer =
                findViewById(
                        R.id.cartItemsContainer
                );

        textSubtotal =
                findViewById(
                        R.id.textSubtotal
                );

        textTax =
                findViewById(
                        R.id.textTax
                );

        textTotal =
                findViewById(
                        R.id.textTotal
                );

        Button buttonCheckout =
                findViewById(
                        R.id.buttonCheckout
                );

        Button buttonContinueShopping =
                findViewById(
                        R.id.buttonContinueShopping
                );

        buttonContinueShopping
                .setOnClickListener(
                        v -> finish()
                );

        buttonCheckout
                .setOnClickListener(v -> {

                    if (CartManager.isEmpty()) {

                        Toast.makeText(
                                this,
                                "Your cart is empty",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    Intent intent =
                            new Intent(
                                    this,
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

        cartItemsContainer.removeAllViews();

        if (CartManager.isEmpty()) {

            TextView emptyText =
                    new TextView(this);

            emptyText.setText(
                    "Your cart is empty"
            );

            emptyText.setTextSize(18);

            emptyText.setPadding(
                    0,
                    dp(12),
                    0,
                    dp(12)
            );

            cartItemsContainer.addView(
                    emptyText
            );

        } else {

            for (
                    CartManager.CartItem item :
                    CartManager.getItems()
            ) {

                addCartItemView(item);
            }
        }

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

    private void addCartItemView(
            CartManager.CartItem item
    ) {

        LinearLayout card =
                new LinearLayout(this);

        card.setOrientation(
                LinearLayout.VERTICAL
        );

        card.setPadding(
                dp(14),
                dp(14),
                dp(14),
                dp(14)
        );

        card.setBackgroundColor(
                Color.WHITE
        );

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        cardParams.setMargins(
                0,
                0,
                0,
                dp(14)
        );

        card.setLayoutParams(
                cardParams
        );

        TextView name =
                new TextView(this);

        name.setText(item.name);
        name.setTextSize(20);

        name.setTextColor(
                Color.parseColor("#222222")
        );

        name.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );

        card.addView(name);


        TextView price =
                new TextView(this);

        price.setText(
                String.format(
                        "$%.2f each",
                        item.price
                )
        );

        price.setTextSize(16);

        price.setPadding(
                0,
                dp(5),
                0,
                dp(8)
        );

        card.addView(price);


        LinearLayout controls =
                new LinearLayout(this);

        controls.setOrientation(
                LinearLayout.HORIZONTAL
        );


        Button minus =
                new Button(this);

        minus.setText("-");


        TextView quantity =
                new TextView(this);

        quantity.setText(
                "Qty: " + item.quantity
        );

        quantity.setTextSize(17);

        quantity.setGravity(
                android.view.Gravity.CENTER
        );


        Button plus =
                new Button(this);

        plus.setText("+");


        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        0,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        1
                );


        LinearLayout.LayoutParams quantityParams =
                new LinearLayout.LayoutParams(
                        0,
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        2
                );


        controls.addView(
                minus,
                buttonParams
        );

        controls.addView(
                quantity,
                quantityParams
        );

        controls.addView(
                plus,
                buttonParams
        );


        card.addView(controls);


        Button remove =
                new Button(this);

        remove.setText("Remove");

        card.addView(remove);


        plus.setOnClickListener(v -> {

            CartManager
                    .increaseQuantity(item);

            displayCart();
        });


        minus.setOnClickListener(v -> {

            CartManager
                    .decreaseQuantity(item);

            displayCart();
        });


        remove.setOnClickListener(v -> {

            CartManager
                    .removeItem(item);

            displayCart();
        });


        cartItemsContainer.addView(
                card
        );
    }

    private int dp(int value) {

        float density =
                getResources()
                        .getDisplayMetrics()
                        .density;

        return (int) (
                value * density
        );
    }
}