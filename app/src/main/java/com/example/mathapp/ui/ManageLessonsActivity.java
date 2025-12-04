package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.content.Intent;
import com.example.mathapp.R;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.ui.adapters.ManageLessonAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class ManageLessonsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ManageLessonAdapter adapter;
    private LessonDAO lessonDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_lessons);

        recyclerView = findViewById(R.id.recyclerViewManageLessons);
        FloatingActionButton fabAddLesson = findViewById(R.id.fab_add_lesson);

        lessonDAO = new LessonDAO(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadLessons();

        fabAddLesson.setOnClickListener(v -> {
            Intent intent = new Intent(ManageLessonsActivity.this, AddEditLessonActivity.class);
            startActivity(intent);
        });
    }

    private void loadLessons() {
        List<Lesson> lessons = lessonDAO.getAllLessons();
        adapter = new ManageLessonAdapter(this, lessons);
        recyclerView.setAdapter(adapter);
    }

    public void deleteLesson(int lessonId) {
        lessonDAO.deleteLesson(lessonId);
        loadLessons(); // Refresh the list
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLessons(); // Refresh list when coming back from add/edit screen
    }
}