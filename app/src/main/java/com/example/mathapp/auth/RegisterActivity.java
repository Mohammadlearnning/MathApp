package com.example.mathapp.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mathapp.MainActivity;
import com.example.mathapp.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity implements RegisterViewModel.OnRegisterResultListener {

    private TextInputEditText editTextUsername, editTextPassword, editTextConfirmPassword;
    private MaterialButton registerButton;
    private TextView goToLoginTextView;
    private RegisterViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        registerButton = findViewById(R.id.btn_register);
        goToLoginTextView = findViewById(R.id.textViewGoToLogin);

        viewModel = new RegisterViewModel(this);
        viewModel.setOnRegisterResultListener(this);

        registerButton.setOnClickListener(v -> {
            String username = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();
            String confirmPassword = editTextConfirmPassword.getText().toString().trim();
            viewModel.registerUser(username, password, confirmPassword);
        });

        goToLoginTextView.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close RegisterActivity
        });
    }

    // هذه هي الدالة المحدثة التي تأخذ معرف المستخدم
    @Override
    public void onRegisterSuccess(long newUserId) {
        // عند نجاح التسجيل، نقوم بتسجيل دخول المستخدم الجديد مباشرة
        SessionManager sessionManager = new SessionManager(this);
        sessionManager.createLoginSession((int) newUserId);

        Toast.makeText(this, "تم إنشاء الحساب بنجاح!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onRegisterError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}