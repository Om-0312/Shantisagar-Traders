package com.rakmo.shantisagartrader;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {
    private ImageView productImage;
    private TextView productName, productDescription, productPrice;
    private Button buyNowButton, addToCartButton;
    private Product currentProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        // Initialize UI components
        productImage = findViewById(R.id.productDetailImageView);
        productName = findViewById(R.id.productDetailNameTextView);
        productDescription = findViewById(R.id.productDetailDescriptionTextView);
        productPrice = findViewById(R.id.productDetailPriceTextView);
        buyNowButton = findViewById(R.id.buyNowButton);
        addToCartButton = findViewById(R.id.addToCartButton);

        // Get product data from Intent
        Intent intent = getIntent();
        if (intent != null) {
            int imageResource = intent.getIntExtra("product_image", 0);
            String name = intent.getStringExtra("product_name");
            String description = intent.getStringExtra("product_description");
            double price = intent.getDoubleExtra("product_price", 0.0);

            // Create a product object
            currentProduct = new Product(0, name, description, price, imageResource);

            // Set values in UI
            productImage.setImageResource(imageResource);
            productName.setText(name);
            productDescription.setText(description);
            productPrice.setText("₹" + price);

            // Buy Now Click
            buyNowButton.setOnClickListener(view -> {
                Intent checkoutIntent = new Intent(ProductDetailsActivity.this, CheckoutActivity.class);
                checkoutIntent.putExtra("product_name", name);
                checkoutIntent.putExtra("product_price", price);
                checkoutIntent.putExtra("product_image", imageResource);
                startActivity(checkoutIntent);
            });

            // Add to Cart Click
            addToCartButton.setOnClickListener(view -> {
                Cart.getInstance().addToCart(currentProduct);
                Toast.makeText(ProductDetailsActivity.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            });
        } else {
            Toast.makeText(this, "Error loading product details", Toast.LENGTH_SHORT).show();
        }
    }
}
