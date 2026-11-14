package ca.gbc.comp3074.echavarria_jorge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button buttonBurger;
    private Button buttonWrap;
    private Button buttonPizza;
    private Button buttonCart;
    private Button buttonHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonBurger = findViewById(R.id.buttonBurger);
        buttonWrap = findViewById(R.id.buttonWrap);
        buttonPizza = findViewById(R.id.buttonPizza);
        buttonCart = findViewById(R.id.buttonCart);
        buttonHistory = findViewById(R.id.buttonHistory);

        buttonBurger.setOnClickListener(v ->
                openProductDetails(
                        "Classic Burger",
                        "Beef patty, cheese, lettuce and tomato",
                        "$12.99"
                )
        );

        buttonWrap.setOnClickListener(v ->
                openProductDetails(
                        "Chicken Wrap",
                        "Grilled chicken, lettuce and house sauce",
                        "$10.49"
                )
        );

        buttonPizza.setOnClickListener(v ->
                openProductDetails(
                        "Pepperoni Pizza",
                        "Pepperoni, mozzarella and tomato sauce",
                        "$15.99"
                )
        );
        buttonCart.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            CartActivity.class
                    );

            startActivity(intent);
        });
        buttonHistory.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            OrderHistoryActivity.class
                    );

            startActivity(intent);
        });
    }

    private void openProductDetails(
            String name,
            String description,
            String price
    ) {

        Intent intent =
                new Intent(MainActivity.this, ProductDetailsActivity.class);

        intent.putExtra("productName", name);
        intent.putExtra("productDescription", description);
        intent.putExtra("productPrice", price);

        startActivity(intent);
    }
}