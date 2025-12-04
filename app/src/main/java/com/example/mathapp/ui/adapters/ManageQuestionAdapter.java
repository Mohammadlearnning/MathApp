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
import com.example.mathapp.model.Question;
import com.example.mathapp.ui.AddEditQuestionActivity;
import com.example.mathapp.ui.ManageQuestionsActivity;

import java.util.List;

public class ManageQuestionAdapter extends RecyclerView.Adapter<ManageQuestionAdapter.ManageQuestionViewHolder> {

    private final List<Question> questions;
    private final Context context;

    public ManageQuestionAdapter(Context context, List<Question> questions) {
        this.context = context;
        this.questions = questions;
    }

    @NonNull
    @Override
    public ManageQuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manage_question, parent, false);
        return new ManageQuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ManageQuestionViewHolder holder, int position) {
        Question question = questions.get(position);
        holder.questionTextView.setText(question.getQuestionText());
        holder.correctAnswerTextView.setText("الإجابة الصحيحة: " + question.getCorrectAnswer());

        holder.editButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditQuestionActivity.class);
            intent.putExtra("question_id", question.getQuestionId());
            context.startActivity(intent);
        });

        holder.deleteButton.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("تأكيد الحذف")
                    .setMessage("هل أنت متأكد من حذف هذا السؤال؟")
                    .setPositiveButton("حذف", (dialog, which) -> {
                        if (context instanceof ManageQuestionsActivity) {
                            ((ManageQuestionsActivity) context).deleteQuestion(question.getQuestionId());
                        }
                    })
                    .setNegativeButton("إلغاء", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    public static class ManageQuestionViewHolder extends RecyclerView.ViewHolder {
        TextView questionTextView, correctAnswerTextView;
        ImageButton editButton, deleteButton;

        public ManageQuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            questionTextView = itemView.findViewById(R.id.textViewQuestionText);
            correctAnswerTextView = itemView.findViewById(R.id.textViewCorrectAnswer);
            editButton = itemView.findViewById(R.id.btn_edit);
            deleteButton = itemView.findViewById(R.id.btn_delete);
        }
    }
}