package com.example.mathapp.database.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.mathapp.database.DatabaseHelper;
import com.example.mathapp.model.Question;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {
    private DatabaseHelper dbHelper;

    public QuestionDAO(Context context) {
        dbHelper = DatabaseHelper.getInstance(context);
    }

    public long createQuestion(Question question) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("lesson_id", question.getLessonId());
        values.put("question_text", question.getQuestionText());
        values.put("option_a", question.getOptionA());
        values.put("option_b", question.getOptionB());
        values.put("option_c", question.getOptionC());
        values.put("option_d", question.getOptionD());
        values.put("correct_answer", question.getCorrectAnswer());
        values.put("points", question.getPoints());

        long id = db.insert("Questions", null, values);
        db.close();
        return id;
    }

    public List<Question> getQuestionsByLessonId(int lessonId) {
        List<Question> questions = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("Questions", null, "lesson_id = ?", new String[]{String.valueOf(lessonId)}, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Question question = new Question();
                question.setQuestionId(cursor.getInt(cursor.getColumnIndexOrThrow("question_id")));
                question.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
                question.setQuestionText(cursor.getString(cursor.getColumnIndexOrThrow("question_text")));
                question.setOptionA(cursor.getString(cursor.getColumnIndexOrThrow("option_a")));
                question.setOptionB(cursor.getString(cursor.getColumnIndexOrThrow("option_b")));
                question.setOptionC(cursor.getString(cursor.getColumnIndexOrThrow("option_c")));
                question.setOptionD(cursor.getString(cursor.getColumnIndexOrThrow("option_d")));
                question.setCorrectAnswer(cursor.getString(cursor.getColumnIndexOrThrow("correct_answer")));
                question.setPoints(cursor.getInt(cursor.getColumnIndexOrThrow("points")));
                questions.add(question);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return questions;
    }

    // --- بداية الدوال الجديدة ---

    /**
     * تقوم هذه الدالة بجلب جميع الأسئلة من قاعدة البيانات دون أي شروط.
     * @return قائمة بجميع كائنات Question.
     */
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("Questions", null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Question question = new Question();
                question.setQuestionId(cursor.getInt(cursor.getColumnIndexOrThrow("question_id")));
                question.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
                question.setQuestionText(cursor.getString(cursor.getColumnIndexOrThrow("question_text")));
                question.setOptionA(cursor.getString(cursor.getColumnIndexOrThrow("option_a")));
                question.setOptionB(cursor.getString(cursor.getColumnIndexOrThrow("option_b")));
                question.setOptionC(cursor.getString(cursor.getColumnIndexOrThrow("option_c")));
                question.setOptionD(cursor.getString(cursor.getColumnIndexOrThrow("option_d")));
                question.setCorrectAnswer(cursor.getString(cursor.getColumnIndexOrThrow("correct_answer")));
                question.setPoints(cursor.getInt(cursor.getColumnIndexOrThrow("points")));
                questions.add(question);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return questions;
    }

    /**
     * تقوم هذه الدالة بجلب سؤال واحد بناءً على معرفه الفريد.
     * @param questionId معرف السؤال المطلوب.
     * @return كائن Question إذا تم العثور عليه، أو null إذا لم يتم العثور عليه.
     */
    public Question getQuestionById(int questionId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("Questions", null, "question_id = ?", new String[]{String.valueOf(questionId)}, null, null, null);

        Question question = null;
        if (cursor != null && cursor.moveToFirst()) {
            question = new Question();
            question.setQuestionId(cursor.getInt(cursor.getColumnIndexOrThrow("question_id")));
            question.setLessonId(cursor.getInt(cursor.getColumnIndexOrThrow("lesson_id")));
            question.setQuestionText(cursor.getString(cursor.getColumnIndexOrThrow("question_text")));
            question.setOptionA(cursor.getString(cursor.getColumnIndexOrThrow("option_a")));
            question.setOptionB(cursor.getString(cursor.getColumnIndexOrThrow("option_b")));
            question.setOptionC(cursor.getString(cursor.getColumnIndexOrThrow("option_c")));
            question.setOptionD(cursor.getString(cursor.getColumnIndexOrThrow("option_d")));
            question.setCorrectAnswer(cursor.getString(cursor.getColumnIndexOrThrow("correct_answer")));
            question.setPoints(cursor.getInt(cursor.getColumnIndexOrThrow("points")));
            cursor.close();
        }
        db.close();
        return question;
    }

    // --- نهاية الدوال الجديدة ---


    // UPDATE
    public int updateQuestion(Question question) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("lesson_id", question.getLessonId());
        values.put("question_text", question.getQuestionText());
        values.put("option_a", question.getOptionA());
        values.put("option_b", question.getOptionB());
        values.put("option_c", question.getOptionC());
        values.put("option_d", question.getOptionD());
        values.put("correct_answer", question.getCorrectAnswer());
        values.put("points", question.getPoints());

        int rowsAffected = db.update("Questions", values, "question_id = ?", new String[]{String.valueOf(question.getQuestionId())});
        db.close();
        return rowsAffected;
    }

    // DELETE
    public void deleteQuestion(int questionId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("Questions", "question_id = ?", new String[]{String.valueOf(questionId)});
        db.close();
    }
}