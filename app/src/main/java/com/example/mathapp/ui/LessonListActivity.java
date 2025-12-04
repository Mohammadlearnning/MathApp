package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.ui.adapters.LessonAdapter;
import com.example.mathapp.viewmodel.LessonListViewModel;
import java.util.List;

public class LessonListActivity extends AppCompatActivity implements LessonListViewModel.OnDataReadyListener {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private LessonListViewModel viewModel;
    private LessonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_list);

        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerViewLessons);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // إظهار مؤشر التحميل قبل بدء تحميل البيانات
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        viewModel = new LessonListViewModel(this);
        viewModel.setOnDataReadyListener(this);

        viewModel.loadLessons();
    }

    @Override
    public void onDataLoaded(List<Lesson> lessons) {
        // إخفاء مؤشر التحميل وإظهار القائمة عند اكتمال التحميل
        progressBar.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);

        adapter = new LessonAdapter(this, lessons);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onError(String message) {
        progressBar.setVisibility(View.GONE);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}