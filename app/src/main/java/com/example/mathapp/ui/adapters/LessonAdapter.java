package com.example.mathapp.ui.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mathapp.R;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.ui.LessonDetailActivity;
import java.util.List;

public class LessonAdapter extends RecyclerView.Adapter<LessonAdapter.LessonViewHolder> {

    private final List<Lesson> lessons;
    private final Context context;

    public LessonAdapter(Context context, List<Lesson> lessons) {
        this.context = context;
        this.lessons = lessons;
    }

    @NonNull
    @Override
    public LessonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lesson, parent, false);
        return new LessonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LessonViewHolder holder, int position) {
        Lesson lesson = lessons.get(position);
        holder.titleTextView.setText(lesson.getTitle());

        String difficultyText;
        switch (lesson.getDifficultyLevel()) {
            case 1:
                difficultyText = context.getString(R.string.difficulty_easy);
                break;
            case 2:
                difficultyText = context.getString(R.string.difficulty_medium);
                break;
            case 3:
                difficultyText = context.getString(R.string.difficulty_hard);
                break;
            default:
                difficultyText = context.getString(R.string.difficulty_easy);
                break;
        }
        holder.difficultyTextView.setText(context.getString(R.string.difficulty_label, difficultyText));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, LessonDetailActivity.class);
            intent.putExtra("lesson_id", lesson.getLessonId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return lessons.size();
    }

    public static class LessonViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        TextView difficultyTextView;

        public LessonViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.textViewLessonTitle);
            difficultyTextView = itemView.findViewById(R.id.textViewDifficulty);
        }
    }
}