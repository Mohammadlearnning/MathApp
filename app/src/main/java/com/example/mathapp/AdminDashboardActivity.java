package com.example.mathapp; // تأكد من أن الحزمة صحيحة

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mathapp.auth.LoginActivity;
import com.example.mathapp.auth.SessionManager;
import com.example.mathapp.R;
import com.example.mathapp.ui.ManageLessonsActivity;
import com.example.mathapp.ui.ManageQuestionsActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        View manageLessonsButton = findViewById(R.id.btn_manage_lessons);
        View manageQuestionsButton = findViewById(R.id.btn_manage_questions);
        View logoutButton = findViewById(R.id.btn_logout);

        manageLessonsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ManageLessonsActivity.class);
            startActivity(intent);
        });

        manageQuestionsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ManageQuestionsActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            SessionManager sessionManager = new SessionManager(this);
            sessionManager.logoutUser();

            Toast.makeText(this, "تم تسجيل الخروج بنجاح", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}