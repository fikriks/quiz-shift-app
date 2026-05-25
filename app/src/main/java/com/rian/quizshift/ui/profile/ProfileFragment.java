package com.rian.quizshift.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.rian.quizshift.R;
import com.rian.quizshift.databinding.FragmentProfileBinding;
import com.rian.quizshift.domain.model.User;
import com.rian.quizshift.ui.login.LoginActivity;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding binding;
    private ProfileViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ProfileViewModel.class);
        setupClickListeners();
        observeViewModel();
    }

    private void setupClickListeners() {
        binding.btnLogout.setOnClickListener(v -> {
            viewModel.logout();
            navigateToLogin();
        });
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(getViewLifecycleOwner(), state -> {
            User user = state.getUser();
            if (user != null) {
                binding.tvName.setText(user.getFullName());
                binding.tvUsername.setText(getString(R.string.username_display, user.getUsername()));
                binding.tvEmail.setText(user.getEmail());
                binding.tvInitials.setText(user.getInitials());
            }
        });
    }

    private void navigateToLogin() {
        Intent intent = new Intent(requireActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
