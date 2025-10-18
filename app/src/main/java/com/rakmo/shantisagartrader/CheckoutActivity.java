package com.rakmo.shantisagartrader;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log; // Import Log
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {
    private static final String TAG = "CheckoutActivity"; // Debugging Tag
    private ImageView productImage;
    private TextView productName, productPrice;
    private EditText shippingAddress;
    private Button confirmOrderButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Initialize UI components
        productImage = findViewById(R.id.checkoutProductImage);
        productName = findViewById(R.id.checkoutProductName);
        productPrice = findViewById(R.id.checkoutProductPrice);
        shippingAddress = findViewById(R.id.shippingAddress);
        confirmOrderButton = findViewById(R.id.confirmOrderButton);

        // Get product details from Intent
        Intent intent = getIntent();
        if (intent != null) {
            int imageResource = intent.getIntExtra("product_image", 0);
            String name = intent.getStringExtra("product_name");
            double price = intent.getDoubleExtra("product_price", 0.0);

            Log.d(TAG, "Product Name: " + name);
            Log.d(TAG, "Product Price: " + price);
            Log.d(TAG, "Product Image ID: " + imageResource);

            if (name == null || name.isEmpty()) {
                Toast.makeText(this, "Error: Missing product details!", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            // Set product details
            productImage.setImageResource(imageResource);
            productName.setText(name);
            productPrice.setText("₹" + price);
        } else {
            Toast.makeText(this, "Error: No product data found!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Handle Confirm Order Button (Cash on Delivery)
        confirmOrderButton.setOnClickListener(view -> {
            String address = shippingAddress.getText().toString().trim();

            if (address.isEmpty()) {
                Toast.makeText(CheckoutActivity.this, "Please enter your shipping address", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(CheckoutActivity.this, "Order placed successfully!\nPayment: Cash on Delivery", Toast.LENGTH_LONG).show();

            Intent homeIntent = new Intent(CheckoutActivity.this, MainActivity.class);
            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(homeIntent);
            finish();
        });
    }
}
