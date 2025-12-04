package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.database.dao.QuestionDAO;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.model.Question;
import com.example.mathapp.ui.adapters.ManageQuestionAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class ManageQuestionsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Spinner spinnerFilterLesson;
    private ManageQuestionAdapter adapter;
    private QuestionDAO questionDAO;
    private LessonDAO lessonDAO;
    private List<Lesson> allLessons;
    private List<Question> allQuestions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_questions);

        recyclerView = findViewById(R.id.recyclerViewManageQuestions);
        spinnerFilterLesson = findViewById(R.id.spinnerFilterLesson);
        FloatingActionButton fabAddQuestion = findViewById(R.id.fab_add_question);

        questionDAO = new QuestionDAO(this);
        lessonDAO = new LessonDAO(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadLessons();
        loadQuestions(-1); // Initially load all questions

        fabAddQuestion.setOnClickListener(v -> {
            Intent intent = new Intent(ManageQuestionsActivity.this, AddEditQuestionActivity.class);
            startActivity(intent);
        });

        spinnerFilterLesson.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { // "All Lessons" item
                    loadQuestions(-1);
                } else {
                    loadQuestions(allLessons.get(position - 1).getLessonId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadLessons() {
        allLessons = lessonDAO.getAllLessons();
        List<String> lessonNames = new ArrayList<>();
        lessonNames.add("جميع الدروس"); // Add "All" option
        for (Lesson lesson : allLessons) {
            lessonNames.add(lesson.getTitle());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, lessonNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilterLesson.setAdapter(adapter);
    }

    private void loadQuestions(int lessonId) {
        if (lessonId == -1) {
            allQuestions = questionDAO.getAllQuestions(); // You might need to add this method to QuestionDAO
        } else {
            allQuestions = questionDAO.getQuestionsByLessonId(lessonId);
        }
        adapter = new ManageQuestionAdapter(this, allQuestions);
        recyclerView.setAdapter(adapter);
    }

    public void deleteQuestion(int questionId) {
        questionDAO.deleteQuestion(questionId);
        // Refresh the list based on the current filter
        int selectedPosition = spinnerFilterLesson.getSelectedItemPosition();
        if (selectedPosition == 0) {
            loadQuestions(-1);
        } else {
            loadQuestions(allLessons.get(selectedPosition - 1).getLessonId());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list when coming back from add/edit screen
        int selectedPosition = spinnerFilterLesson.getSelectedItemPosition();
        if (selectedPosition == 0) {
            loadQuestions(-1);
        } else {
            loadQuestions(allLessons.get(selectedPosition - 1).getLessonId());
        }
    }
}