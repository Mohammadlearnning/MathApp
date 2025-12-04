package com.example.mathapp.ui.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mathapp.R;
import com.example.mathapp.model.Lesson;
import com.example.mathapp.ui.AddEditLessonActivity;
import com.example.mathapp.ui.ManageLessonsActivity;

import java.util.List;

public class ManageLessonAdapter extends RecyclerView.Adapter<ManageLessonAdapter.ManageLessonViewHolder> {

    private final List<Lesson> lessons;
    private final Context context;

    public ManageLessonAdapter(Context context, List<Lesson> lessons) {
        this.context = context;
        this.lessons = lessons;
    }

    @NonNull
    @Override
    public ManageLessonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manage_lesson, parent, false);
        return new ManageLessonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ManageLessonViewHolder holder, int position) {
        Lesson lesson = lessons.get(position);
        holder.titleTextView.setText(lesson.getTitle());

        String difficultyText;
        switch (lesson.getDifficultyLevel()) {
            case 1: difficultyText = context.getString(R.string.difficulty_easy); break;
            case 2: difficultyText = context.getString(R.string.difficulty_medium); break;
            case 3: difficultyText = context.getString(R.string.difficulty_hard); break;
            default: difficultyText = context.getString(R.string.difficulty_easy); break;
        }
        holder.difficultyTextView.setText(context.getString(R.string.difficulty_label, difficultyText));

        holder.editButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditLessonActivity.class);
            intent.putExtra("lesson_id", lesson.getLessonId());
            context.startActivity(intent);
        });

        holder.deleteButton.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("تأكيد الحذف")
                    .setMessage("هل أنت متأكد من حذف هذا الدرس؟")
                    .setPositiveButton("حذف", (dialog, which) -> {
                        // We will handle the delete logic in the Activity/ViewModel
                        if (context instanceof ManageLessonsActivity) {
                            ((ManageLessonsActivity) context).deleteLesson(lesson.getLessonId());
                        }
                    })
                    .setNegativeButton("إلغاء", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return lessons.size();
    }

    public static class ManageLessonViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView, difficultyTextView;
        ImageButton editButton, deleteButton;

        public ManageLessonViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.textViewLessonTitle);
            difficultyTextView = itemView.findViewById(R.id.textViewDifficulty);
            editButton = itemView.findViewById(R.id.btn_edit);
            deleteButton = itemView.findViewById(R.id.btn_delete);
        }
    }
}