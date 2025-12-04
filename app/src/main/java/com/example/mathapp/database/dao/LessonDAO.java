package com.example.mathapp.database.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.mathapp.database.DatabaseHelper;
import com.example.mathapp.model.Lesson;
import java.util.ArrayList;
import java.util.List;

public class LessonDAO {
    private DatabaseHelper dbHelper;

    public LessonDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    // CREATE
    public long createLesson(Lesson lesson) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", lesson.getTitle());
        values.put("content_text", lesson.getContentText());
        values.put("difficulty_level", lesson.getDifficultyLevel());

        long id = db.insert("Lessons", null, values);
        db.close();
        return id;
    }

    // READ (All)
    public List<Lesson> getAllLessons() {
        List<Lesson> lessons = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("Lessons", null, null, null, null, null, "title ASC");

        if (cursor.moveToFirst()) {
            do {
                Lesson lesson = new Lesson();
                lesson.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
                lesson.setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                lesson.setContentText(cursor.getString(cursor.getColumnIndexOrThrow("content_text")));
                lesson.setDifficultyLevel(cursor.getInt(cursor.getColumnIndexOrThrow("difficulty_level")));
                lessons.add(lesson);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lessons;
    }

    // READ (One)
    public Lesson getLessonById(int lessonId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("Lessons", null, "lesson_id = ?", new String[]{String.valueOf(lessonId)}, null, null, null);

        Lesson lesson = null;
        if (cursor != null && cursor.moveToFirst()) {
            lesson = new Lesson();
            lesson.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
            lesson.setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
            lesson.setContentText(cursor.getString(cursor.getColumnIndexOrThrow("content_text")));
            lesson.setDifficultyLevel(cursor.getInt(cursor.getColumnIndexOrThrow("difficulty_level")));
            cursor.close();
        }
        db.close();
        return lesson;
    }

    // ... (باقي الملف كما هو)

    // UPDATE
    public int updateLesson(Lesson lesson) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", lesson.getTitle());
        values.put("content_text", lesson.getContentText());
        values.put("difficulty_level", lesson.getDifficultyLevel());

        int rowsAffected = db.update("Lessons", values, "lesson_id = ?", new String[]{String.valueOf(lesson.getLessonId())});
        db.close();
        return rowsAffected;
    }

    // DELETE
    public void deleteLesson(int lessonId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // يجب حذف الأسئلة المرتبطة بالدرس أولاً
        db.delete("Questions", "lesson_id = ?", new String[]{String.valueOf(lessonId)});
        // ثم حذف الدرس نفسه
        db.delete("Lessons", "lesson_id = ?", new String[]{String.valueOf(lessonId)});
        db.close();
    }
}