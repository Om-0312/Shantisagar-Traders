package com.rakmo.shantisagartrader;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderConfirmationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        TextView confirmationMessage = findViewById(R.id.orderConfirmationMessage);
        confirmationMessage.setText("Your order has been placed successfully!\nPayment: Cash on Delivery");
    }
}
