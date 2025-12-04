package com.example.mathapp.database.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.mathapp.database.DatabaseHelper;
import com.example.mathapp.model.QuizResult;
import java.util.ArrayList;
import java.util.List;

public class QuizResultDAO {
    private DatabaseHelper dbHelper;

    public QuizResultDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long createQuizResult(QuizResult result) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", result.getUserId());
        values.put("lesson_id", result.getLessonId());
        values.put("score", result.getScore());
        values.put("total_questions", result.getTotalQuestions());
        values.put("time_taken_seconds", result.getTimeTakenSeconds());
        values.put("date_taken", result.getDateTaken());

        long id = db.insert("QuizResults", null, values);
        db.close();
        return id;
    }

    public List<QuizResult> getResultsByUserId(int userId) {
        List<QuizResult> results = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT qr.*, l.title FROM QuizResults qr " +
                "INNER JOIN Lessons l ON qr.lesson_id = l.lesson_id " +
                "WHERE qr.user_id = ? ORDER BY qr.date_taken DESC";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                QuizResult result = new QuizResult();
                result.setResultId(cursor.getInt(cursor.getColumnIndexOrThrow("result_id")));
                result.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));
                result.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
                result.setScore(cursor.getInt(cursor.getColumnIndexOrThrow("score")));
                result.setTotalQuestions(cursor.getInt(cursor.getColumnIndexOrThrow("total_questions")));
                result.setTimeTakenSeconds(cursor.getLong(cursor.getColumnIndexOrThrow("time_taken_seconds")));
                result.setDateTaken(cursor.getString(cursor.getColumnIndexOrThrow("date_taken")));

                // نستخدم حقل مؤقت لتخزين عنوان الدرس
                // هذا تعديل بسيط، في تطبيق حقيقي قد تفضل إنشاء نموذج جديد
                result.setDateTaken(cursor.getString(cursor.getColumnIndexOrThrow("title")) + "\n" + result.getDateTaken());

                results.add(result);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return results;
    }
}