package com.example.mathapp.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mathapp.AdminDashboardActivity;
import com.example.mathapp.MainActivity;
import com.example.mathapp.R;
import com.example.mathapp.model.User;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity implements LoginViewModel.OnLoginResultListener {

    private TextInputEditText editTextUsername, editTextPassword;
    private MaterialButton loginButton;
    private TextView goToRegisterTextView;
    private LoginViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        loginButton = findViewById(R.id.btn_login);
        goToRegisterTextView = findViewById(R.id.textViewGoToRegister);

        viewModel = new LoginViewModel(this);
        viewModel.setOnLoginResultListener(this);

        loginButton.setOnClickListener(v -> {
            String username = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();
            viewModel.loginUser(username, password);
        });

        goToRegisterTextView.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onLoginSuccess(User user) {
        // Create a session for the logged-in user
        SessionManager sessionManager = new SessionManager(this);
        sessionManager.createLoginSession(user.getUserId());

        // Check if the user is an admin
        if (user.isAdmin()) {
            // Navigate to Admin Dashboard
            Intent intent = new Intent(LoginActivity.this, AdminDashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        } else {
            // Navigate to Main Screen (for regular users)
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
        finish(); // Close LoginActivity
    }

    @Override
    public void onLoginError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}