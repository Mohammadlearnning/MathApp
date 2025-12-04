package com.example.mathapp.model;

public class QuizResult {
    private int resultId;
    private int userId;
    private int lessonId;
    private int score;
    private int totalQuestions;
    private long timeTakenSeconds;
    private String dateTaken;

    // Constructors
    public QuizResult() {}

    public QuizResult(int userId, int lessonId, int score, int totalQuestions, long timeTakenSeconds, String dateTaken) {
        this.userId = userId;
        this.lessonId = lessonId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.timeTakenSeconds = timeTakenSeconds;
        this.dateTaken = dateTaken;
    }

    // Getters and Setters
    public int getResultId() { return resultId; }
    public void setResultId(int resultId) { this.resultId = resultId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getLessonId() { return lessonId; }
    public void setLessonId(int lessonId) { this.lessonId = lessonId; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public long getTimeTakenSeconds() { return timeTakenSeconds; }
    public void setTimeTakenSeconds(long timeTakenSeconds) { this.timeTakenSeconds = timeTakenSeconds; }
    public String getDateTaken() { return dateTaken; }
    public void setDateTaken(String dateTaken) { this.dateTaken = dateTaken; }
}