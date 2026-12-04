
package com.example.himalayanpinksalt;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

 private EditText emailInput, passwordInput;
 private Button loginButton;
 private TextView register, forgot;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  setContentView(R.layout.activity_login);

  emailInput = findViewById(R.id.email);
  passwordInput = findViewById(R.id.password);
  loginButton = findViewById(R.id.loginButton);
  register = findViewById(R.id.registerText);
  forgot = findViewById(R.id.forgotPasswordText);

  String savedEmail = getIntent().getStringExtra("email");

  if (savedEmail != null) {
   emailInput.setText(savedEmail);
  }

  loginButton.setOnClickListener(v -> loginUser());

  register.setOnClickListener(v -> {
   Intent intent = new Intent(
           LoginActivity.this,
           RegisterActivity.class
   );
   startActivity(intent);
  });

  forgot.setOnClickListener(v -> {
   Intent intent = new Intent(
           LoginActivity.this,
           ForgotPasswordActivity.class
   );
   startActivity(intent);
  });
 }

 private void loginUser() {

  String email = emailInput.getText().toString().trim();
  String password = passwordInput.getText().toString();

  if (email.isEmpty()) {
   emailInput.setError("Please enter your email");
   emailInput.requestFocus();
   return;
  }

  if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
   emailInput.setError("Please enter a valid email");
   emailInput.requestFocus();
   return;
  }

  if (password.isEmpty()) {
   passwordInput.setError("Please enter your password");
   passwordInput.requestFocus();
   return;
  }

  try {
   if (AuthStore.loginMatches(this, email, password)) {

    Toast.makeText(
            this,
            "Login successful!",
            Toast.LENGTH_SHORT
    ).show();

    Intent intent = new Intent(
            LoginActivity.this,
            DashboardActivity.class
    );

    intent.putExtra("userEmail", email);
    startActivity(intent);
    finish();

   } else {
    Toast.makeText(
            this,
            "Invalid email or password. Please register first or check your details.",
            Toast.LENGTH_LONG
    ).show();
   }

  } catch (Exception e) {
   Toast.makeText(
           this,
           "Login error: " + e.getMessage(),
           Toast.LENGTH_LONG
   ).show();
  }
 }
}
