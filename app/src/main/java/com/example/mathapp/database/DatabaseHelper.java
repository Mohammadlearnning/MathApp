package com.example.mathapp.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    // Database Info
    private static final String DATABASE_NAME = "math_app_db";
    private static final int DATABASE_VERSION = 3;

    // Table Names
    private static final String TABLE_USERS = "Users";
    private static final String TABLE_LESSONS = "Lessons";
    private static final String TABLE_QUESTIONS = "Questions";
    private static final String TABLE_QUIZ_RESULTS = "QuizResults";

    // Common column names
    private static final String KEY_ID = "id";

    // Users Table Columns
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_NAME = "username";
    private static final String KEY_USER_PASSWORD = "password";
    private static final String KEY_USER_TOTAL_SCORE = "total_score";
    private static final String KEY_USER_CREATED_AT = "created_at";
    private static final String KEY_USER_IS_ADMIN = "is_admin";

    // Lessons Table Columns
    private static final String KEY_LESSON_ID = "lesson_id";
    private static final String KEY_LESSON_TITLE = "title";
    private static final String KEY_LESSON_CONTENT = "content_text";
    private static final String KEY_LESSON_DIFFICULTY = "difficulty_level";

    // Questions Table Columns
    private static final String KEY_QUESTION_ID = "question_id";
    private static final String KEY_QUESTION_LESSON_ID = "lesson_id";
    private static final String KEY_QUESTION_TEXT = "question_text";
    private static final String KEY_QUESTION_OPTION_A = "option_a";
    private static final String KEY_QUESTION_OPTION_B = "option_b";
    private static final String KEY_QUESTION_OPTION_C = "option_c";
    private static final String KEY_QUESTION_OPTION_D = "option_d";
    private static final String KEY_QUESTION_CORRECT_ANSWER = "correct_answer";
    private static final String KEY_QUESTION_POINTS = "points";

    // QuizResults Table Columns
    private static final String KEY_RESULT_ID = "result_id";
    private static final String KEY_RESULT_USER_ID = "user_id";
    private static final String KEY_RESULT_LESSON_ID = "lesson_id";
    private static final String KEY_RESULT_SCORE = "score";
    private static final String KEY_RESULT_TOTAL_QUESTIONS = "total_questions";
    private static final String KEY_RESULT_TIME_TAKEN = "time_taken_seconds";
    private static final String KEY_RESULT_DATE_TAKEN = "date_taken";

    // Singleton instance
    private static DatabaseHelper sInstance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new DatabaseHelper(context.getApplicationContext());
        }
        return sInstance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USER_NAME + " TEXT NOT NULL UNIQUE,"
                + KEY_USER_PASSWORD + " TEXT NOT NULL,"
                + KEY_USER_TOTAL_SCORE + " INTEGER DEFAULT 0,"
                + KEY_USER_CREATED_AT + " TEXT NOT NULL,"
                + KEY_USER_IS_ADMIN + " INTEGER DEFAULT 0" + ")";

        String CREATE_LESSONS_TABLE = "CREATE TABLE " + TABLE_LESSONS + "("
                + KEY_LESSON_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_LESSON_TITLE + " TEXT NOT NULL,"
                + KEY_LESSON_CONTENT + " TEXT,"
                + KEY_LESSON_DIFFICULTY + " INTEGER DEFAULT 1" + ")";

        String CREATE_QUESTIONS_TABLE = "CREATE TABLE " + TABLE_QUESTIONS + "("
                + KEY_QUESTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_QUESTION_LESSON_ID + " INTEGER NOT NULL,"
                + KEY_QUESTION_TEXT + " TEXT NOT NULL,"
                + KEY_QUESTION_OPTION_A + " TEXT NOT NULL,"
                + KEY_QUESTION_OPTION_B + " TEXT NOT NULL,"
                + KEY_QUESTION_OPTION_C + " TEXT NOT NULL,"
                + KEY_QUESTION_OPTION_D + " TEXT NOT NULL,"
                + KEY_QUESTION_CORRECT_ANSWER + " TEXT NOT NULL,"
                + KEY_QUESTION_POINTS + " INTEGER DEFAULT 10,"
                + "FOREIGN KEY(" + KEY_QUESTION_LESSON_ID + ") REFERENCES " + TABLE_LESSONS + "(" + KEY_LESSON_ID + ")" + ")";

        String CREATE_QUIZ_RESULTS_TABLE = "CREATE TABLE " + TABLE_QUIZ_RESULTS + "("
                + KEY_RESULT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_RESULT_USER_ID + " INTEGER NOT NULL,"
                + KEY_RESULT_LESSON_ID + " INTEGER NOT NULL,"
                + KEY_RESULT_SCORE + " INTEGER NOT NULL,"
                + KEY_RESULT_TOTAL_QUESTIONS + " INTEGER NOT NULL,"
                + KEY_RESULT_TIME_TAKEN + " INTEGER NOT NULL,"
                + KEY_RESULT_DATE_TAKEN + " TEXT NOT NULL,"
                + "FOREIGN KEY(" + KEY_RESULT_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + KEY_USER_ID + "),"
                + "FOREIGN KEY(" + KEY_RESULT_LESSON_ID + ") REFERENCES " + TABLE_LESSONS + "(" + KEY_LESSON_ID + ")" + ")";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_LESSONS_TABLE);
        db.execSQL(CREATE_QUESTIONS_TABLE);
        db.execSQL(CREATE_QUIZ_RESULTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrade from version 2 to 3
        if (oldVersion < 3) {
            // Add is_admin column to existing Users table
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + KEY_USER_IS_ADMIN + " INTEGER DEFAULT 0");
        }
        // For simplicity in this project, we will drop and recreate if version is older than 3
        else {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUIZ_RESULTS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_LESSONS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
            onCreate(db);
        }
    }
}