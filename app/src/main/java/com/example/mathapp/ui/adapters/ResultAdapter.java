package com.example.mathapp.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mathapp.R;
import com.example.mathapp.model.QuizResult;
import java.util.List;

public class ResultAdapter extends RecyclerView.Adapter<ResultAdapter.ResultViewHolder> {

    private final List<QuizResult> results;

    public ResultAdapter(List<QuizResult> results) {
        this.results = results;
    }

    @NonNull
    @Override
    public ResultViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz_result, parent, false);
        return new ResultViewHolder(view);
    }

    // ... (باقي الملف كما هو)

    @Override
    public void onBindViewHolder(@NonNull ResultViewHolder holder, int position) {
        QuizResult result = results.get(position);

        // الآن يحتوي حقل التاريخ على العنوان والتاريخ معاً
        String[] parts = result.getDateTaken().split("\n", 2);
        holder.lessonTextView.setText("الدرس: " + parts[0]); // عرض العنوان
        holder.scoreTextView.setText(String.format("النتيجة: %d/%d", result.getScore(), result.getTotalQuestions()));
        holder.dateTextView.setText("التاريخ: " + parts[1]); // عرض التاريخ
    }

// ... (باقي الملف كما هو)

    @Override
    public int getItemCount() {
        return results.size();
    }

    public static class ResultViewHolder extends RecyclerView.ViewHolder {
        TextView lessonTextView;
        TextView scoreTextView;
        TextView dateTextView;

        public ResultViewHolder(@NonNull View itemView) {
            super(itemView);
            lessonTextView = itemView.findViewById(R.id.textViewResultLesson);
            scoreTextView = itemView.findViewById(R.id.textViewResultScore);
            dateTextView = itemView.findViewById(R.id.textViewResultDate);
        }
    }
}