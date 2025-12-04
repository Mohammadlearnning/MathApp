package com.example.mathapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.example.mathapp.auth.LoginActivity;
import com.example.mathapp.auth.SessionManager;
import com.example.mathapp.ui.LessonListActivity;
import com.example.mathapp.ui.ProfileActivity;
import com.example.mathapp.utils.DatabaseInitializer;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize the database with sample data if it's empty
        DatabaseInitializer.populateInitialData(this);

        // استخدام View.OnClickListener لمعالجة النقرات على البطاقات
        View lessonsButton = findViewById(R.id.btn_lessons);
        View profileButton = findViewById(R.id.btn_profile);
        View logoutButton = findViewById(R.id.btn_logout);

        lessonsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LessonListActivity.class);
            startActivity(intent);
        });

        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {
            SessionManager sessionManager = new SessionManager(this);
            sessionManager.logoutUser();

            Toast.makeText(this, "تم تسجيل الخروج بنجاح", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}