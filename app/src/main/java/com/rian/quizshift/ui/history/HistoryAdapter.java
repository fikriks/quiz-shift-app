package com.rian.quizshift.ui.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ItemQuizHistoryBinding;
import com.rian.quizshift.domain.model.Level;
import com.rian.quizshift.domain.model.QuizHistory;

import java.util.ArrayList;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {
    private List<QuizHistory> items = new ArrayList<>();
    private final OnHistoryClickListener listener;

    public interface OnHistoryClickListener {
        void onHistoryClick(QuizHistory history);
    }

    public HistoryAdapter(List<QuizHistory> items, OnHistoryClickListener listener) {
        this.items = items != null ? items : new ArrayList<>();
        this.listener = listener;
    }

    public void updateItems(List<QuizHistory> newItems) {
        this.items = newItems != null ? newItems : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemQuizHistoryBinding binding = ItemQuizHistoryBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false
        );
        return new HistoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        QuizHistory item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class HistoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemQuizHistoryBinding binding;

        HistoryViewHolder(ItemQuizHistoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(QuizHistory history) {
            binding.tvScore.setText(String.valueOf(history.getTotalNilai()));
            binding.tvPercentage.setText(itemView.getContext().getString(R.string.percentage, history.getPersentase()));
            binding.tvLevel.setText(history.getLevel().getName());
            binding.tvDate.setText(history.getWaktuSelesai());

            // Set level color
            int levelColor = getLevelColor(history.getLevel());
            binding.cardLevel.setCardBackgroundColor(levelColor);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onHistoryClick(history);
                }
            });
        }

        private int getLevelColor(Level level) {
            switch (level) {
                case BEGINNER:
                    return ContextCompat.getColor(itemView.getContext(), R.color.level_beginner);
                case INTERMEDIATE:
                    return ContextCompat.getColor(itemView.getContext(), R.color.level_intermediate);
                case ADVANCED:
                    return ContextCompat.getColor(itemView.getContext(), R.color.level_advanced);
                default:
                    return ContextCompat.getColor(itemView.getContext(), R.color.level_beginner);
            }
        }
    }
}
