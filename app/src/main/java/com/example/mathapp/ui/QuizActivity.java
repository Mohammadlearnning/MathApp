package com.example.mathapp.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.model.Question;
import com.example.mathapp.viewmodel.QuizViewModel;

public class QuizActivity extends AppCompatActivity implements QuizViewModel.OnQuizStateChangedListener {

    private TextView questionNumberTextView, questionTextTextView;
    private RadioGroup optionsRadioGroup;
    private RadioButton optionA, optionB, optionC, optionD;
    private Button nextButton;

    private QuizViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionNumberTextView = findViewById(R.id.textViewQuestionNumber);
        questionTextTextView = findViewById(R.id.textViewQuestionText);
        optionsRadioGroup = findViewById(R.id.radioGroupOptions);
        optionA = findViewById(R.id.radioButtonA);
        optionB = findViewById(R.id.radioButtonB);
        optionC = findViewById(R.id.radioButtonC);
        optionD = findViewById(R.id.radioButtonD);
        nextButton = findViewById(R.id.btn_next_question);

        viewModel = new QuizViewModel(this);
        viewModel.setOnQuizStateChangedListener(this);

        int lessonId = getIntent().getIntExtra("lesson_id", -1);
        if (lessonId != -1) {
            viewModel.startQuiz(lessonId);
        } else {
            Toast.makeText(this, "خطأ: لم يتم تحديد درس", Toast.LENGTH_SHORT).show();
            finish();
        }

        nextButton.setOnClickListener(v -> {
            int selectedId = optionsRadioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "الرجاء اختيار إجابة", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            String selectedAnswer = selectedRadioButton.getText().toString().substring(0, 1); // Get 'A', 'B', 'C', or 'D'

            viewModel.submitAnswer(selectedAnswer);
            viewModel.moveToNextQuestion();
        });
    }

    @Override
    public void onQuestionLoaded(Question question, int questionNumber, int totalQuestions) {
        questionNumberTextView.setText(String.format("السؤال %d من %d", questionNumber, totalQuestions));
        questionTextTextView.setText(question.getQuestionText());
        optionA.setText("A. " + question.getOptionA());
        optionB.setText("B. " + question.getOptionB());
        optionC.setText("C. " + question.getOptionC());
        optionD.setText("D. " + question.getOptionD());
        optionsRadioGroup.clearCheck();
    }

    @Override
    public void onQuizFinished(int finalScore, int totalQuestions, long timeTakenSeconds) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("انتهى الاختبار!")
                .setMessage(String.format("نقاطك: %d / %d\nالوقت المستغرق: %d ثانية", finalScore, totalQuestions, timeTakenSeconds))
                .setCancelable(false)
                .setPositiveButton("العودة للدروس", (dialog, which) -> finish())
                .show();
    }

    @Override
    public void onError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        finish();
    }
}