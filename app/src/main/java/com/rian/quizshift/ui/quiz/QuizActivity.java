package com.rian.quizshift.ui.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ActivityQuizBinding;
import com.rian.quizshift.domain.model.Level;
import com.rian.quizshift.domain.model.QuizResult;
import com.rian.quizshift.domain.model.QuizSession;
import com.rian.quizshift.domain.model.Soal;
import com.rian.quizshift.ui.result.ResultActivity;

public class QuizActivity extends AppCompatActivity {
    private ActivityQuizBinding binding;
    private QuizViewModel viewModel;
    private QuestionAdapter questionAdapter;
    private AlertDialog submitDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityQuizBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(QuizViewModel.class);
        setupUI();
        setupBackPressed();
        observeViewModel();

        viewModel.startQuiz();
    }

    private void setupUI() {
        binding.btnPrevious.setOnClickListener(v -> viewModel.goToPreviousQuestion());
        binding.btnNext.setOnClickListener(v -> viewModel.goToNextQuestion());
        binding.btnSubmit.setOnClickListener(v -> showSubmitDialog());

        questionAdapter = new QuestionAdapter(this::onAnswerSelected);
        binding.viewPagerQuestions.setAdapter(questionAdapter);
        binding.viewPagerQuestions.setUserInputEnabled(false); // Disable swipe gestures to ensure absolute click responsiveness and focus
        binding.viewPagerQuestions.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                viewModel.goToQuestion(position);
            }
        });
    }

    private void setupBackPressed() {
        // Disable back button to prevent accidental exit
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Do nothing - back button is disabled during quiz
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void onAnswerSelected(String answer) {
        viewModel.selectAnswer(answer);
        updateButtons();
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(this, state -> {
            if (state.isLoading()) {
                showLoading(true);
                return;
            }

            showLoading(false);

            if (state.getErrorMessage() != null) {
                showError(state.getErrorMessage());
            }

            if (state.getSession() != null) {
                updateUIForSession(state);
            }

            if (state.isFinished() && state.getResult() != null) {
                navigateToResult(state.getResult());
            }
        });
    }

    private void updateUIForSession(QuizViewModel.QuizViewState state) {
        QuizSession session = state.getSession();
        Soal question = state.getCurrentQuestion();

        if (session != null && question != null) {
            // Update progress
            binding.progressBar.setProgress(state.getProgress(), true);
            binding.tvProgress.setText(getString(R.string.question_progress,
                viewModel.getCurrentQuestionIndex() + 1, viewModel.getTotalQuestions()));

            // Update ViewPager
            if (questionAdapter.getQuestions() != session.getQuestions()) {
                questionAdapter.setQuestions(session.getQuestions());
            }

            // Sync ViewPager position
            int currentPosition = binding.viewPagerQuestions.getCurrentItem();
            if (currentPosition != viewModel.getCurrentQuestionIndex()) {
                binding.viewPagerQuestions.setCurrentItem(viewModel.getCurrentQuestionIndex(), false);
            }

            updateButtons();
        }
    }

    private void updateButtons() {
        binding.btnPrevious.setEnabled(viewModel.canGoPrevious());
        binding.btnNext.setEnabled(viewModel.canGoNext());

        // Show submit button on last question
        if (!viewModel.canGoNext()) {
            binding.btnNext.setVisibility(View.GONE);
            binding.btnSubmit.setVisibility(View.VISIBLE);
        } else {
            binding.btnNext.setVisibility(View.VISIBLE);
            binding.btnSubmit.setVisibility(View.GONE);
        }
    }

    private void showSubmitDialog() {
        if (submitDialog == null) {
            submitDialog = new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.submit_quiz)
                .setMessage(R.string.submit_quiz_message)
                .setIcon(R.drawable.ic_check_circle)
                .setPositiveButton(R.string.submit, (dialog, which) -> {
                    viewModel.finishQuiz(new QuizViewModel.FinishQuizCallback() {
                        @Override
                        public void onResult(QuizResult result) {
                            // Navigation handled in observer
                        }

                        @Override
                        public void onError(String message) {
                            Toast.makeText(QuizActivity.this, message, Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton(R.string.cancel, null)
                .create();
        }
        submitDialog.show();
    }

    private void showLoading(boolean show) {
        if (show) {
            binding.progressBar.setVisibility(View.VISIBLE);
            binding.layoutContent.setVisibility(View.GONE);
        } else {
            binding.progressBar.setVisibility(View.GONE);
            binding.layoutContent.setVisibility(View.VISIBLE);
        }
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void navigateToResult(QuizResult result) {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_RESULT, result);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
        if (submitDialog != null) {
            submitDialog.dismiss();
            submitDialog = null;
        }
    }
}
