package com.rian.quizshift.ui.quiz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ItemQuestionBinding;
import com.rian.quizshift.domain.model.Soal;

import java.util.ArrayList;
import java.util.List;

public class QuestionAdapter extends RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder> {
    private List<Soal> questions = new ArrayList<>();
    private OnAnswerSelectedListener listener;

    public interface OnAnswerSelectedListener {
        void onAnswerSelected(String answer);
    }

    public QuestionAdapter(OnAnswerSelectedListener listener) {
        this.listener = listener;
    }

    public void setQuestions(List<Soal> questions) {
        this.questions = questions != null ? questions : new ArrayList<>();
        notifyDataSetChanged();
    }

    public List<Soal> getQuestions() {
        return questions;
    }

    @NonNull
    @Override
    public QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemQuestionBinding binding = ItemQuestionBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false
        );
        return new QuestionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionViewHolder holder, int position) {
        Soal question = questions.get(position);
        holder.bind(question);
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    class QuestionViewHolder extends RecyclerView.ViewHolder {
        private final ItemQuestionBinding binding;

        QuestionViewHolder(ItemQuestionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Soal question) {
            binding.tvQuestionNumber.setText(String.format("Soal %d", getAdapterPosition() + 1));
            binding.tvQuestion.setText(question.getPertanyaan());

            // Setup answer options
            binding.optionA.setOnClickListener(v -> selectOption(binding.optionA, "A", question));
            binding.optionB.setOnClickListener(v -> selectOption(binding.optionB, "B", question));
            binding.optionC.setOnClickListener(v -> selectOption(binding.optionC, "C", question));
            binding.optionD.setOnClickListener(v -> selectOption(binding.optionD, "D", question));

            binding.tvOptionA.setText("A. " + question.getOpsiA());
            binding.tvOptionB.setText("B. " + question.getOpsiB());
            binding.tvOptionC.setText("C. " + question.getOpsiC());
            binding.tvOptionD.setText("D. " + question.getOpsiD());

            // Restore selected answer
            updateSelection(question);
        }

        private void selectOption(MaterialCardView selectedOption, String answer, Soal question) {
            question.setSelectedAnswer(answer);

            // Update UI
            binding.optionA.setChecked(false);
            binding.optionB.setChecked(false);
            binding.optionC.setChecked(false);
            binding.optionD.setChecked(false);

            selectedOption.setChecked(true);

            if (listener != null) {
                listener.onAnswerSelected(answer);
            }
        }

        private void updateSelection(Soal question) {
            binding.optionA.setChecked(false);
            binding.optionB.setChecked(false);
            binding.optionC.setChecked(false);
            binding.optionD.setChecked(false);

            String selected = question.getSelectedAnswer();
            if (selected == null) return;

            switch (selected) {
                case "A":
                    binding.optionA.setChecked(true);
                    break;
                case "B":
                    binding.optionB.setChecked(true);
                    break;
                case "C":
                    binding.optionC.setChecked(true);
                    break;
                case "D":
                    binding.optionD.setChecked(true);
                    break;
            }
        }
    }
}
