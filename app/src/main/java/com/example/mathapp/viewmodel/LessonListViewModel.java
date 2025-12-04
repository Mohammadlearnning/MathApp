package com.example.mathapp.viewmodel;

import android.content.Context;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.model.Lesson;
import java.util.List;

public class LessonListViewModel {
    private final LessonDAO lessonDAO;
    private List<Lesson> lessons;
    private OnDataReadyListener listener;

    // Interface to communicate back to the View (Activity)
    public interface OnDataReadyListener {
        void onDataLoaded(List<Lesson> lessons);
        void onError(String message);
    }

    public LessonListViewModel(Context context) {
        this.lessonDAO = new LessonDAO(context);
    }

    public void setOnDataReadyListener(OnDataReadyListener listener) {
        this.listener = listener;
    }

    public void loadLessons() {
        try {
            lessons = lessonDAO.getAllLessons();
            if (listener != null) {
                listener.onDataLoaded(lessons);
            }
        } catch (Exception e) {
            if (listener != null) {
                listener.onError("Failed to load lessons: " + e.getMessage());
            }
        }
    }
}