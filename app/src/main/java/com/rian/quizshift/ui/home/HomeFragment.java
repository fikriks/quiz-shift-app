package com.rian.quizshift.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.card.MaterialCardView;
import com.rian.quizshift.R;
import com.rian.quizshift.databinding.FragmentHomeBinding;
import com.rian.quizshift.domain.model.Level;
import com.rian.quizshift.domain.model.Statistics;
import com.rian.quizshift.domain.model.User;
import com.rian.quizshift.ui.quiz.QuizActivity;
import com.rian.quizshift.ui.history.HistoryActivity;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private HomeViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(HomeViewModel.class);
        setupClickListeners();
        observeViewModel();
    }

    private void setupClickListeners() {
        binding.cardStartQuiz.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), QuizActivity.class));
        });

        binding.cardHistory.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), HistoryActivity.class));
        });
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(getViewLifecycleOwner(), state -> {
            User user = state.getUser();
            if (user != null) {
                binding.tvGreeting.setText(getString(R.string.greeting, user.getFullName()));
                binding.tvUserInitials.setText(user.getInitials());

                String jenjang = user.getJenjang();
                if (jenjang != null && !jenjang.isEmpty()) {
                    if ("ELEMENTARY".equalsIgnoreCase(jenjang)) {
                        binding.tvUserJenjang.setText(getString(R.string.school_level_elementary));
                        binding.tvUserJenjang.setVisibility(View.VISIBLE);
                    } else if ("HIGH_SCHOOL".equalsIgnoreCase(jenjang)) {
                        binding.tvUserJenjang.setText(getString(R.string.school_level_high_school));
                        binding.tvUserJenjang.setVisibility(View.VISIBLE);
                    } else {
                        binding.tvUserJenjang.setVisibility(View.GONE);
                    }
                } else {
                    binding.tvUserJenjang.setVisibility(View.GONE);
                }
            }

            Statistics stats = state.getStatistics();
            if (stats != null) {
                updateStatisticsUI(stats);
            }
        });
    }

    private void updateStatisticsUI(Statistics stats) {
        binding.tvTotalQuizzes.setText(String.valueOf(stats.getTotalKuis()));
        binding.tvAverageScore.setText(getString(R.string.score_format, stats.getRataRata()));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
