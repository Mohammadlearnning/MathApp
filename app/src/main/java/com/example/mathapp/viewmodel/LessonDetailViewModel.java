package com.example.mathapp.viewmodel;

import android.content.Context;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.model.Lesson;

public class LessonDetailViewModel {
    private final LessonDAO lessonDAO;
    private Lesson lesson;
    private OnLessonDataReadyListener listener;

    public interface OnLessonDataReadyListener {
        void onLessonLoaded(Lesson lesson);
        void onError(String message);
    }

    public LessonDetailViewModel(Context context) {
        this.lessonDAO = new LessonDAO(context);
    }

    public void setOnLessonDataReadyListener(OnLessonDataReadyListener listener) {
        this.listener = listener;
    }

    public void loadLessonById(int lessonId) {
        try {
            lesson = lessonDAO.getLessonById(lessonId);
            if (listener != null) {
                if (lesson != null) {
                    listener.onLessonLoaded(lesson);
                } else {
                    listener.onError("Lesson not found");
                }
            }
        } catch (Exception e) {
            if (listener != null) {
                listener.onError("Failed to load lesson: " + e.getMessage());
            }
        }
    }
}