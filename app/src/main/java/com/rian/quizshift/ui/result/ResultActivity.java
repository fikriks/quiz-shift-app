package com.rian.quizshift.ui.result;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ActivityResultBinding;
import com.rian.quizshift.domain.model.Level;
import com.rian.quizshift.domain.model.QuizResult;
import com.rian.quizshift.ui.home.HomeActivity;

public class ResultActivity extends AppCompatActivity {
    public static final String EXTRA_RESULT = "extra_result";

    private ActivityResultBinding binding;
    private QuizResult result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        result = (QuizResult) getIntent().getSerializableExtra(EXTRA_RESULT);
        if (result == null) {
            finish();
            return;
        }

        setupUI();
        displayResult();
    }

    private void setupUI() {
        binding.btnBackToHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void displayResult() {
        // Score and percentage
        binding.tvScore.setText(String.valueOf(result.getTotalNilai()));
        binding.tvPercentage.setText(getString(R.string.percentage, result.getPersentase()));

        // Level
        binding.tvLevel.setText(result.getLevel().getName());
        binding.tvLevelDescription.setText(result.getLevel().getCode());

        // Set level color
        int levelColor = getLevelColor(result.getLevel());
        binding.cardLevel.setCardBackgroundColor(levelColor);
        binding.tvLevel.setTextColor(ContextCompat.getColor(this, android.R.color.white));
        binding.tvLevelDescription.setTextColor(ContextCompat.getColor(this, android.R.color.white));

        // Statistics
        binding.tvTotalQuestions.setText(String.valueOf(result.getTotalSoal()));
        binding.tvCorrect.setText(String.valueOf(result.getTotalBenar()));
        binding.tvIncorrect.setText(String.valueOf(result.getTotalSalah()));

        // Grade
        binding.tvGrade.setText(result.getGradeLetter());
    }

    private int getLevelColor(Level level) {
        switch (level) {
            case BEGINNER:
                return ContextCompat.getColor(this, R.color.level_beginner);
            case INTERMEDIATE:
                return ContextCompat.getColor(this, R.color.level_intermediate);
            case ADVANCED:
                return ContextCompat.getColor(this, R.color.level_advanced);
            default:
                return ContextCompat.getColor(this, R.color.level_beginner);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
