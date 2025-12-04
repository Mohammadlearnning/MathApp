package com.example.mathapp.viewmodel;

import android.content.Context;
import com.example.mathapp.auth.SessionManager;
import com.example.mathapp.database.dao.QuestionDAO;
import com.example.mathapp.database.dao.QuizResultDAO;
import com.example.mathapp.database.dao.UserDAO;
import com.example.mathapp.model.Question;
import com.example.mathapp.model.QuizResult;
import com.example.mathapp.model.User;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QuizViewModel {
    private final QuestionDAO questionDAO;
    private final QuizResultDAO quizResultDAO;
    private final UserDAO userDAO;
    private final SessionManager sessionManager; // <--- إضافة SessionManager

    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private long startTime;
    private int lessonId;
    private OnQuizStateChangedListener listener;

    public interface OnQuizStateChangedListener {
        void onQuestionLoaded(Question question, int questionNumber, int totalQuestions);
        void onQuizFinished(int finalScore, int totalQuestions, long timeTakenSeconds);
        void onError(String message);
    }

    public QuizViewModel(Context context) {
        this.questionDAO = new QuestionDAO(context);
        this.quizResultDAO = new QuizResultDAO(context);
        this.userDAO = new UserDAO(context);
        this.sessionManager = new SessionManager(context); // <--- تهيئة SessionManager
    }

    public void setOnQuizStateChangedListener(OnQuizStateChangedListener listener) {
        this.listener = listener;
    }

    public void startQuiz(int lessonId) {
        this.lessonId = lessonId;
        this.currentQuestionIndex = 0;
        this.score = 0;
        this.startTime = System.currentTimeMillis();

        try {
            this.questions = questionDAO.getQuestionsByLessonId(lessonId);
            if (questions == null || questions.isEmpty()) {
                if (listener != null) listener.onError("No questions found for this lesson.");
            } else {
                loadCurrentQuestion();
            }
        } catch (Exception e) {
            if (listener != null) listener.onError("Failed to start quiz: " + e.getMessage());
        }
    }

    public void submitAnswer(String selectedAnswer) {
        if (currentQuestionIndex >= questions.size()) return;

        Question currentQuestion = questions.get(currentQuestionIndex);
        if (selectedAnswer.equals(currentQuestion.getCorrectAnswer())) {
            score += currentQuestion.getPoints();
        }
    }

    public void moveToNextQuestion() {
        currentQuestionIndex++;
        if (currentQuestionIndex < questions.size()) {
            loadCurrentQuestion();
        } else {
            finishQuiz();
        }
    }

    private void loadCurrentQuestion() {
        if (listener != null) {
            Question currentQuestion = questions.get(currentQuestionIndex);
            listener.onQuestionLoaded(currentQuestion, currentQuestionIndex + 1, questions.size());
        }
    }

    private void finishQuiz() {
        long endTime = System.currentTimeMillis();
        long timeTakenSeconds = (endTime - startTime) / 1000;

        // Save result to database
        try {
            // الحصول على معرف المستخدم الحالي من SessionManager
            int currentUserId = sessionManager.getUserId();

            // التحقق مما إذا كان المستخدم قد سجل دخوله
            if (currentUserId != -1) {
                QuizResult result = new QuizResult(
                        currentUserId, // <--- استخدام معرف المستخدم الحالي
                        this.lessonId,
                        this.score,
                        this.questions.size(),
                        timeTakenSeconds,
                        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date())
                );
                quizResultDAO.createQuizResult(result);
            } else {
                // في حالة عدم تسجيل الدخول، لا يمكن حفظ النتيجة
                if (listener != null) {
                    listener.onError("لم يتم حفظ النتيجة لأنه لم يتم تسجيل الدخول.");
                }
                return;
            }
        } catch (Exception e) {
            // Log error but don't block the user from seeing their result
            e.printStackTrace();
        }

        if (listener != null) {
            listener.onQuizFinished(this.score, this.questions.size(), timeTakenSeconds);
        }
    }

    // Helper method to get the correct answer for a question
    public String getCorrectAnswerForCurrentQuestion() {
        if (questions != null && currentQuestionIndex < questions.size()) {
            return questions.get(currentQuestionIndex).getCorrectAnswer();
        }
        return null;
    }
}