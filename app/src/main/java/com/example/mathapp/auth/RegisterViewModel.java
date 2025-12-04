package com.example.mathapp.auth;

import android.content.Context;
import com.example.mathapp.database.dao.UserDAO;
import com.example.mathapp.model.User;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RegisterViewModel {
    private final UserDAO userDAO;
    private OnRegisterResultListener listener;

    public interface OnRegisterResultListener {
        void onRegisterSuccess(long newUserId);
        void onRegisterError(String message);
    }

    public RegisterViewModel(Context context) {
        this.userDAO = new UserDAO(context);
    }

    public void setOnRegisterResultListener(OnRegisterResultListener listener) {
        this.listener = listener;
    }

    public void registerUser(String username, String password, String confirmPassword) {
        // Basic validation
        if (username == null || username.trim().isEmpty()) {
            if (listener != null) listener.onRegisterError("الرجاء إدخال اسم المستخدم");
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            if (listener != null) listener.onRegisterError("الرجاء إدخال كلمة المرور");
            return;
        }
        if (!password.equals(confirmPassword)) {
            if (listener != null) listener.onRegisterError("كلمتا المرور غير متطابقتين");
            return;
        }

        // Check if username already exists
        if (userDAO.checkUsernameExists(username)) {
            if (listener != null) listener.onRegisterError("اسم المستخدم هذا موجود بالفعل");
            return;
        }

        // Create new user
        User newUser = new User(
                username,
                password, // In a real app, you MUST hash this password!
                0,
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()),
                false // <--- إضافة هذا المتغير، المستخدم الجديد ليس مشرفاً
        );

        long newUserId = userDAO.createUser(newUser);
        if (newUserId != -1) {
            if (listener != null) listener.onRegisterSuccess(newUserId);
        } else {
            if (listener != null) listener.onRegisterError("فشل إنشاء الحساب، حاول مرة أخرى");
        }
    }
}