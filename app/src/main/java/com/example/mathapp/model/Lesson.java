package com.example.mathapp.model;

public class Lesson {
    private int lessonId;
    private String title;
    private String contentText;
    private int difficultyLevel;

    // Constructors
    public Lesson() {}

    public Lesson(String title, String contentText, int difficultyLevel) {
        this.title = title;
        this.contentText = contentText;
        this.difficultyLevel = difficultyLevel;
    }

    // Getters and Setters
    public int getLessonId() { return lessonId; }
    public void setLessonId(int lessonId) { this.lessonId = lessonId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContentText() { return contentText; }
    public void setContentText(String contentText) { this.contentText = contentText; }
    public int getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(int difficultyLevel) { this.difficultyLevel = difficultyLevel; }
}