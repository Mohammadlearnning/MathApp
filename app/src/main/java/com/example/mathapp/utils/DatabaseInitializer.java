package com.example.mathapp.utils;

import android.content.Context;
import android.util.Log;
import com.example.mathapp.database.dao.LessonDAO;
import com.example.mathapp.database.dao.QuestionDAO;
import com.example.mathapp.database.dao.UserDAO;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.model.Question;
import com.example.mathapp.model.User;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DatabaseInitializer {

    public static void populateInitialData(Context context) {
        UserDAO userDAO = new UserDAO(context);
        LessonDAO lessonDAO = new LessonDAO(context);
        QuestionDAO questionDAO = new QuestionDAO(context);

        // --- بداية إنشاء حساب المشرف ---
        // تحقق مما إذا كان حساب المشرف "admin" موجوداً
        if (!userDAO.checkUsernameExists("admin")) {
            User adminUser = new User(
                    "admin",
                    "admin123", // كلمة مرور بسيطة للاختبار
                    0,
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()),
                    true // <--- هذا هو المستخدم المشرف
            );
            userDAO.createUser(adminUser);
            Log.d("DatabaseInitializer", "Default admin user created.");
        }
        // --- نهاية إنشاء حساب المشرف ---

        // Check if lessons exist, if not, create them.
        if (lessonDAO.getAllLessons().isEmpty()) {
            // ... (باقي كود إنشاء الدروس والأسئلة كما هو)
            // Lesson 1: Basics of Addition
            long lesson1Id = lessonDAO.createLesson(new Lesson("أساسيات الجمع", "الجمع هو عملية جمع رقمين أو أكثر للحصول على المجموع الكلي. مثال: 2 + 3 = 5", 1));
            questionDAO.createQuestion(new Question((int) lesson1Id, "ما هو ناتج 5 + 3؟", "6", "7", "8", "9", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson1Id, "ما هو ناتج 10 + 4؟", "12", "13", "14", "15", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson1Id, "ما هو ناتج 7 + 6؟", "11", "12", "13", "14", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson1Id, "ما هو ناتج 9 + 8؟", "15", "16", "17", "18", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson1Id, "ما هو ناتج 25 + 15؟", "40", "35", "45", "50", "A", 10));

            // Lesson 2: Basics of Subtraction
            long lesson2Id = lessonDAO.createLesson(new Lesson("أساسيات الطرح", "الطرح هو عملية إزالة قيمة من قيمة أخرى. مثال: 8 - 3 = 5", 1));
            questionDAO.createQuestion(new Question((int) lesson2Id, "ما هو ناتج 9 - 4؟", "3", "4", "5", "6", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson2Id, "ما هو ناتج 15 - 7؟", "6", "7", "8", "9", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson2Id, "ما هو ناتج 20 - 11؟", "7", "8", "9", "10", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson2Id, "ما هو ناتج 50 - 25؟", "20", "25", "30", "35", "B", 10));
            questionDAO.createQuestion(new Question((int) lesson2Id, "ما هو ناتج 100 - 1؟", "98", "99", "100", "101", "B", 10));

            // Lesson 3: Basics of Multiplication
            long lesson3Id = lessonDAO.createLesson(new Lesson("أساسيات الضرب", "الضرب هو عملية جمع عدد معين من المرات. مثال: 3 × 4 يعني 3 + 3 + 3 + 3", 2));
            questionDAO.createQuestion(new Question((int) lesson3Id, "ما هو ناتج 3 × 4؟", "9", "10", "11", "12", "D", 10));
            questionDAO.createQuestion(new Question((int) lesson3Id, "ما هو ناتج 5 × 6؟", "25", "30", "35", "40", "B", 10));
            questionDAO.createQuestion(new Question((int) lesson3Id, "ما هو ناتج 7 × 8؟", "54", "55", "56", "57", "C", 10));
            questionDAO.createQuestion(new Question((int) lesson3Id, "ما هو ناتج 9 × 9؟", "81", "82", "83", "84", "A", 10));
            questionDAO.createQuestion(new Question((int) lesson3Id, "ما هو ناتج 10 × 12؟", "110", "120", "130", "140", "B", 10));

            Log.d("DatabaseInitializer", "Sample lessons and questions created.");
        }
    }
}