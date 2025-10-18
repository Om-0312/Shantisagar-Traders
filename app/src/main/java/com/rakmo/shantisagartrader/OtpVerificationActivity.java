package com.rakmo.shantisagartrader;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OtpVerificationActivity extends AppCompatActivity {

    private EditText etOtp;
    private Button btnVerifyOtp;
    private String username;
    private String email;
    private String password;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);

        etOtp = findViewById(R.id.etOtp);
        btnVerifyOtp = findViewById(R.id.btnVerifyOtp);
        sharedPreferences = getSharedPreferences("MyProfile", MODE_PRIVATE);

        // Get the username, email, and password from the intent
        username = getIntent().getStringExtra("username");
        email = getIntent().getStringExtra("email");
        password = getIntent().getStringExtra("password");

        btnVerifyOtp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String enteredOtp = etOtp.getText().toString();
                // Simulate OTP verification (replace with actual OTP verification)
                if (verifyOtp(enteredOtp)) {
                    // OTP is correct, navigate to SetPasswordActivity
                    Intent intent = new Intent(OtpVerificationActivity.this, SetPasswordActivity.class);
                    intent.putExtra("username", username);
                    intent.putExtra("email", email);
                    intent.putExtra("password", password);
                    startActivity(intent);
                    finish();
                } else {
                    // OTP is incorrect
                    Toast.makeText(OtpVerificationActivity.this, "Invalid OTP", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private boolean verifyOtp(String enteredOtp) {
        // Replace this with actual OTP verification logic
        // For this example, we'll just check if the entered OTP is "1234"
        return enteredOtp.equals("1234");
    }
}