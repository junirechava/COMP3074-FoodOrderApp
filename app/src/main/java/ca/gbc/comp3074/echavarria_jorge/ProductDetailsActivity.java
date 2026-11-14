package ca.gbc.comp3074.echavarria_jorge;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {

    private TextView textProductName;
    private TextView textProductDescription;
    private TextView textProductPrice;

    private EditText editQuantity;

    private Button buttonAddToCart;
    private Button buttonBackMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        textProductName = findViewById(R.id.textProductName);
        textProductDescription =
                findViewById(R.id.textProductDescription);
        textProductPrice = findViewById(R.id.textProductPrice);

        editQuantity = findViewById(R.id.editQuantity);

        buttonAddToCart = findViewById(R.id.buttonAddToCart);
        buttonBackMenu = findViewById(R.id.buttonBackMenu);

        String name =
                getIntent().getStringExtra("productName");

        String description =
                getIntent().getStringExtra("productDescription");

        String price =
                getIntent().getStringExtra("productPrice");

        if (name != null) {
            textProductName.setText(name);
        }

        if (description != null) {
            textProductDescription.setText(description);
        }

        if (price != null) {
            textProductPrice.setText(price);
        }

        buttonAddToCart.setOnClickListener(v -> {

            String quantityText =
                    editQuantity.getText().toString().trim();

            if (quantityText.isEmpty()) {
                Toast.makeText(
                        this,
                        "Enter a valid quantity",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity <= 0) {
                Toast.makeText(
                        this,
                        "Enter a valid quantity",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String priceText =
                    textProductPrice.getText()
                            .toString()
                            .replace("$", "");

            double productPrice =
                    Double.parseDouble(priceText);

            CartManager.addItem(
                    name,
                    productPrice,
                    quantity
            );

            Toast.makeText(
                    this,
                    name + " added to cart",
                    Toast.LENGTH_SHORT
            ).show();
        });

        buttonBackMenu.setOnClickListener(v -> finish());
    }
}