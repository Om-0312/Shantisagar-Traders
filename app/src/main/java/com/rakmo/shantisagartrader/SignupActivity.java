package com.rakmo.shantisagartrader;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    private EditText etSignupUsername;
    private EditText etSignupEmail;
    private EditText etSignupPassword;
    private Button btnSignupSubmit;
    private SharedPreferences sharedPreferences;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etSignupUsername = findViewById(R.id.etSignupUsername);
        etSignupEmail = findViewById(R.id.etSignupEmail);
        etSignupPassword = findViewById(R.id.etSignupPassword);
        btnSignupSubmit = findViewById(R.id.btnSignupSubmit);
        sharedPreferences = getSharedPreferences("MyProfile", MODE_PRIVATE);

        btnSignupSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle signup logic here
                String username = etSignupUsername.getText().toString();
                String email = etSignupEmail.getText().toString();
                String password = etSignupPassword.getText().toString();

                // For now, just show a toast
                if (isValidCredentials(username, password)) {
                    // Save login state
                    saveCredentials(username, password);
                    navigateToLoginActivity();
                } else {
                    Toast.makeText(SignupActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private boolean isValidCredentials(String username, String password) {
        // Replace this with your actual authentication logic
        // For example, check against a database or a list of users
        // For this example, we'll just check for a specific username and password
        return !username.isEmpty() && !password.isEmpty();
    }
    private void saveCredentials(String username, String password) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("username", username);
        editor.putString("password", password);
        editor.apply();
    }
    private void navigateToLoginActivity() {
        Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
        startActivity(intent);
        finish(); // Close the login activity
    }
}