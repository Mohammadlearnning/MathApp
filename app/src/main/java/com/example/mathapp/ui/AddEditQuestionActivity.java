package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.database.dao.QuestionDAO;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.model.Question;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.List;

public class AddEditQuestionActivity extends AppCompatActivity {

    private TextInputEditText editTextQuestionText, editTextOptionA, editTextOptionB, editTextOptionC, editTextOptionD;
    private Spinner spinnerLesson;
    private RadioGroup radioGroupCorrectAnswer;
    private QuestionDAO questionDAO;
    private LessonDAO lessonDAO;
    private int questionId = -1; // -1 for add, >=0 for edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_question);

        editTextQuestionText = findViewById(R.id.editTextQuestionText);
        editTextOptionA = findViewById(R.id.editTextOptionA);
        editTextOptionB = findViewById(R.id.editTextOptionB);
        editTextOptionC = findViewById(R.id.editTextOptionC);
        editTextOptionD = findViewById(R.id.editTextOptionD);
        spinnerLesson = findViewById(R.id.spinnerLesson);
        radioGroupCorrectAnswer = findViewById(R.id.radioGroupCorrectAnswer);
        MaterialButton saveButton = findViewById(R.id.btn_save_question);

        questionDAO = new QuestionDAO(this);
        lessonDAO = new LessonDAO(this);

        loadLessons();

        questionId = getIntent().getIntExtra("question_id", -1);
        if (questionId != -1) {
            // Edit mode: load existing data
            Question question = questionDAO.getQuestionById(questionId); // You'll need to add getQuestionById to QuestionDAO
            if (question != null) {
                editTextQuestionText.setText(question.getQuestionText());
                editTextOptionA.setText(question.getOptionA());
                editTextOptionB.setText(question.getOptionB());
                editTextOptionC.setText(question.getOptionC());
                editTextOptionD.setText(question.getOptionD());

                // Set lesson spinner
                for (int i = 0; i < spinnerLesson.getCount(); i++) {
                    if (spinnerLesson.getItemIdAtPosition(i) == question.getLessonId()) {
                        spinnerLesson.setSelection(i);
                        break;
                    }
                }

                // Set correct answer radio button
                switch (question.getCorrectAnswer()) {
                    case "A": ((RadioButton) radioGroupCorrectAnswer.getChildAt(0)).setChecked(true); break;
                    case "B": ((RadioButton) radioGroupCorrectAnswer.getChildAt(1)).setChecked(true); break;
                    case "C": ((RadioButton) radioGroupCorrectAnswer.getChildAt(2)).setChecked(true); break;
                    case "D": ((RadioButton) radioGroupCorrectAnswer.getChildAt(3)).setChecked(true); break;
                }
            }
        }

        saveButton.setOnClickListener(v -> saveQuestion());
    }

    private void loadLessons() {
        List<Lesson> lessons = lessonDAO.getAllLessons();
        ArrayAdapter<Lesson> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, lessons);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLesson.setAdapter(adapter);
    }

    private void saveQuestion() {
        String questionText = editTextQuestionText.getText().toString().trim();
        String optionA = editTextOptionA.getText().toString().trim();
        String optionB = editTextOptionB.getText().toString().trim();
        String optionC = editTextOptionC.getText().toString().trim();
        String optionD = editTextOptionD.getText().toString().trim();

        int selectedRadioButtonId = radioGroupCorrectAnswer.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
        String correctAnswer = selectedRadioButton.getText().toString();

        int lessonId = (int) spinnerLesson.getSelectedItemId();

        if (questionText.isEmpty() || optionA.isEmpty() || optionB.isEmpty() || optionC.isEmpty() || optionD.isEmpty()) {
            Toast.makeText(this, "الرجاء ملء جميع الحقول", Toast.LENGTH_SHORT).show();
            return;
        }

        Question question = new Question(lessonId, questionText, optionA, optionB, optionC, optionD, correctAnswer, 10);

        if (questionId == -1) {
            // Add new question
            long result = questionDAO.createQuestion(question);
            if (result != -1) {
                Toast.makeText(this, "تم إضافة السؤال بنجاح", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "فشل إضافة السؤال", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update existing question
            question.setQuestionId(questionId);
            int result = questionDAO.updateQuestion(question);
            if (result > 0) {
                Toast.makeText(this, "تم تحديث السؤال بنجاح", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "فشل تحديث السؤال", Toast.LENGTH_SHORT).show();
            }
        }
        finish();
    }
}