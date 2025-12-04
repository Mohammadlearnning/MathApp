package com.example.mathapp.viewmodel;

import android.content.Context;
import com.example.mathapp.auth.SessionManager;
import com.example.mathapp.database.dao.QuizResultDAO;
import com.example.mathapp.database.dao.UserDAO;
import com.example.mathapp.model.QuizResult;
import com.example.mathapp.model.User;
import java.util.List;

public class ProfileViewModel {
    private final UserDAO userDAO;
    private final QuizResultDAO quizResultDAO;
    private final SessionManager sessionManager; // <--- إضافة SessionManager
    private OnProfileDataReadyListener listener;

    public interface OnProfileDataReadyListener {
        void onProfileLoaded(User user, List<QuizResult> results);
        void onError(String message);
    }

    public ProfileViewModel(Context context) {
        this.userDAO = new UserDAO(context);
        this.quizResultDAO = new QuizResultDAO(context);
        this.sessionManager = new SessionManager(context); // <--- تهيئة SessionManager
    }

    public void setOnProfileDataReadyListener(OnProfileDataReadyListener listener) {
        this.listener = listener;
    }

    public void loadUserProfile() {
        try {
            // الحصول على معرف المستخدم الحالي من SessionManager
            int currentUserId = sessionManager.getUserId();

            // التحقق مما إذا كان المستخدم قد سجل دخوله
            if (currentUserId == -1) {
                if (listener != null) listener.onError("لم يتم تسجيل الدخول.");
                return;
            }

            // جلب بيانات المستخدم ونتائجه باستخدام معرفه
            User user = userDAO.getUserById(currentUserId);
            if (user == null) {
                if (listener != null) listener.onError("المستخدم غير موجود.");
                return;
            }
            List<QuizResult> results = quizResultDAO.getResultsByUserId(currentUserId);
            if (listener != null) {
                listener.onProfileLoaded(user, results);
            }
        } catch (Exception e) {
            if (listener != null) {
                listener.onError("فشل تحميل الملف الشخصي: " + e.getMessage());
            }
        }
    }
}