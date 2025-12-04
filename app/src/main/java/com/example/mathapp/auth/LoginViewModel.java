package com.example.mathapp.auth;

import android.content.Context;
import com.example.mathapp.database.dao.UserDAO;
import com.example.mathapp.model.User;

public class LoginViewModel {
    private final UserDAO userDAO;
    private OnLoginResultListener listener;

    public interface OnLoginResultListener {
        void onLoginSuccess(User user);
        void onLoginError(String message);
    }

    public LoginViewModel(Context context) {
        this.userDAO = new UserDAO(context);
    }

    public void setOnLoginResultListener(OnLoginResultListener listener) {
        this.listener = listener;
    }

    public void loginUser(String username, String password) {
        // Basic validation
        if (username == null || username.trim().isEmpty()) {
            if (listener != null) listener.onLoginError("الرجاء إدخال اسم المستخدم");
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            if (listener != null) listener.onLoginError("الرجاء إدخال كلمة المرور");
            return;
        }

        // Check credentials in database
        User user = userDAO.checkLogin(username, password);
        if (user != null) {
            if (listener != null) listener.onLoginSuccess(user); // تمرير كائن المستخدم كاملاً
        } else {
            if (listener != null) listener.onLoginError("اسم المستخدم أو كلمة المرور غير صحيحة");
        }
    }
}