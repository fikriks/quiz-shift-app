package com.rian.quizshift.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ActivityLoginBinding;
import com.rian.quizshift.ui.home.HomeActivity;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;
    private LoginViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        setupUI();
        observeViewModel();
    }

    private void setupUI() {
        binding.btnLogin.setOnClickListener(v -> attemptLogin());

        // Enable login button when fields are filled
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateLoginButtonState();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        binding.etUsername.addTextChangedListener(textWatcher);
        binding.etPassword.addTextChangedListener(textWatcher);

        updateLoginButtonState();
    }

    private void updateLoginButtonState() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        binding.btnLogin.setEnabled(!TextUtils.isEmpty(username) && !TextUtils.isEmpty(password));
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(this, state -> {
            if (state.isLoading()) {
                showLoading(true);
            } else {
                showLoading(false);

                if (state.isSuccess()) {
                    navigateToHome();
                } else if (state.getErrorMessage() != null) {
                    showError(state.getErrorMessage());
                }
            }
        });
    }

    private void attemptLogin() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        binding.tilUsername.setError(null);
        binding.tilPassword.setError(null);

        if (TextUtils.isEmpty(username)) {
            binding.tilUsername.setError("Username wajib diisi");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            binding.tilPassword.setError("Password wajib diisi");
            return;
        }

        viewModel.login(username, password);
    }

    private void showLoading(boolean show) {
        if (show) {
            binding.btnLogin.setEnabled(false);
            binding.progressBar.setVisibility(View.VISIBLE);
            binding.btnLogin.setText(R.string.loading);
        } else {
            binding.btnLogin.setEnabled(true);
            binding.progressBar.setVisibility(View.GONE);
            binding.btnLogin.setText(R.string.login);
        }
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void navigateToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
