package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.model.Lesson;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddEditLessonActivity extends AppCompatActivity {

    private TextInputEditText editTextTitle, editTextContent;
    private Spinner spinnerDifficulty;
    private MaterialButton saveButton;
    private LessonDAO lessonDAO;
    private int lessonId = -1; // -1 for add, >=0 for edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_lesson);

        editTextTitle = findViewById(R.id.editTextTitle);
        editTextContent = findViewById(R.id.editTextContent);
        spinnerDifficulty = findViewById(R.id.spinnerDifficulty);
        saveButton = findViewById(R.id.btn_save_lesson);

        lessonDAO = new LessonDAO(this);

        // Setup difficulty spinner
        String[] difficulties = new String[]{"سهل", "متوسط", "صعب"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, difficulties);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDifficulty.setAdapter(adapter);

        // Check if it's edit mode
        lessonId = getIntent().getIntExtra("lesson_id", -1);
        if (lessonId != -1) {
            // Edit mode: load existing data
            Lesson lesson = lessonDAO.getLessonById(lessonId);
            if (lesson != null) {
                editTextTitle.setText(lesson.getTitle());
                editTextContent.setText(lesson.getContentText());
                spinnerDifficulty.setSelection(lesson.getDifficultyLevel() - 1); // -1 because array is 0-indexed
            }
        }

        saveButton.setOnClickListener(v -> saveLesson());
    }

    private void saveLesson() {
        String title = editTextTitle.getText().toString().trim();
        String content = editTextContent.getText().toString().trim();
        int difficulty = spinnerDifficulty.getSelectedItemPosition() + 1; // +1 to match DB values (1,2,3)

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "الرجاء ملء جميع الحقول", Toast.LENGTH_SHORT).show();
            return;
        }

        Lesson lesson = new Lesson(title, content, difficulty);

        if (lessonId == -1) {
            // Add new lesson
            long result = lessonDAO.createLesson(lesson);
            if (result != -1) {
                Toast.makeText(this, "تم إضافة الدرس بنجاح", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "فشل إضافة الدرس", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update existing lesson
            lesson.setLessonId(lessonId);
            int result = lessonDAO.updateLesson(lesson);
            if (result > 0) {
                Toast.makeText(this, "تم تحديث الدرس بنجاح", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "فشل تحديث الدرس", Toast.LENGTH_SHORT).show();
            }
        }
        finish(); // Close activity and go back to the list
    }
}