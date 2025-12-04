package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.viewmodel.LessonDetailViewModel;

public class LessonDetailActivity extends AppCompatActivity implements LessonDetailViewModel.OnLessonDataReadyListener {

    private TextView titleTextView, contentTextView;
    private Button startQuizButton;
    private LessonDetailViewModel viewModel;
    private int currentLessonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_detail);

        titleTextView = findViewById(R.id.textViewLessonTitle);
        contentTextView = findViewById(R.id.textViewLessonContent);
        startQuizButton = findViewById(R.id.btn_start_quiz);

        viewModel = new LessonDetailViewModel(this);
        viewModel.setOnLessonDataReadyListener(this);

        currentLessonId = getIntent().getIntExtra("lesson_id", -1);
        if (currentLessonId != -1) {
            viewModel.loadLessonById(currentLessonId);
        } else {
            Toast.makeText(this, "خطأ: لم يتم تحديد درس", Toast.LENGTH_SHORT).show();
            finish();
        }

        startQuizButton.setOnClickListener(v -> {
            Intent intent = new Intent(LessonDetailActivity.this, QuizActivity.class);
            intent.putExtra("lesson_id", currentLessonId);
            startActivity(intent);
        });
    }

    @Override
    public void onLessonLoaded(Lesson lesson) {
        titleTextView.setText(lesson.getTitle());
        contentTextView.setText(lesson.getContentText());
    }

    @Override
    public void onError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        finish();
    }
}