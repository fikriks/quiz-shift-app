package com.rian.quizshift.ui.history;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rian.quizshift.databinding.ActivityHistoryBinding;
import com.rian.quizshift.domain.model.QuizHistory;
import com.rian.quizshift.ui.result.ResultActivity;

import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    private ActivityHistoryBinding binding;
    private HistoryViewModel viewModel;
    private HistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHistoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(HistoryViewModel.class);
        setupRecyclerView();
        setupToolbar();
        observeViewModel();
    }

    private void setupToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        adapter = new HistoryAdapter(new ArrayList<>(), history -> {
            // Navigate to result detail
            // Could implement detailed view
        });

        binding.recyclerViewHistory.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewHistory.setAdapter(adapter);
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(this, state -> {
            if (state.isLoading()) {
                showLoading(true);
            } else {
                showLoading(false);

                if (state.getHistory() != null) {
                    adapter.updateItems(state.getHistory());
                    updateEmptyState(state.getHistory().isEmpty());
                }
            }
        });

        viewModel.loadHistory();
    }

    private void showLoading(boolean show) {
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.recyclerViewHistory.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    private void updateEmptyState(boolean isEmpty) {
        binding.layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.recyclerViewHistory.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
