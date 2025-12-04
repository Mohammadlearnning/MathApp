package com.example.mathapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import com.example.mathapp.R;
import com.example.mathapp.model.QuizResult;
import com.example.mathapp.model.User;
import com.example.mathapp.ui.adapters.ResultAdapter;
import com.example.mathapp.viewmodel.ProfileViewModel;
import java.util.List;

public class ProfileActivity extends AppCompatActivity implements ProfileViewModel.OnProfileDataReadyListener {

    private TextView usernameTextView, totalScoreTextView;
    private RecyclerView recyclerViewResults;
    private ProfileViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        usernameTextView = findViewById(R.id.textViewUsername);
        totalScoreTextView = findViewById(R.id.textViewTotalScore);
        recyclerViewResults = findViewById(R.id.recyclerViewResults);
        recyclerViewResults.setLayoutManager(new LinearLayoutManager(this));

        viewModel = new ProfileViewModel(this);
        viewModel.setOnProfileDataReadyListener(this);

        viewModel.loadUserProfile();
    }

    @Override
    public void onProfileLoaded(User user, List<QuizResult> results) {
        usernameTextView.setText("اسم المستخدم: " + user.getUsername());
        totalScoreTextView.setText("مجموع النقاط: " + user.getTotalScore());

        if (results.isEmpty()) {
            Toast.makeText(this, "لا توجد نتائج سابقة", Toast.LENGTH_SHORT).show();
        } else {
            ResultAdapter adapter = new ResultAdapter(results);
            recyclerViewResults.setAdapter(adapter);
        }
    }

    @Override
    public void onError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}