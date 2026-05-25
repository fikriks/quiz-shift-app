package com.rian.quizshift.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.rian.quizshift.R;
import com.rian.quizshift.databinding.ActivityHomeBinding;
import com.rian.quizshift.ui.history.HistoryFragment;
import com.rian.quizshift.ui.profile.ProfileFragment;

public class HomeActivity extends AppCompatActivity implements NavigationBarView.OnItemSelectedListener {
    private ActivityHomeBinding binding;
    private HomeViewModel viewModel;
    private HomeFragment homeFragment;
    private HistoryFragment historyFragment;
    private ProfileFragment profileFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        setupBottomNavigation();
        observeViewModel();

        // Show home fragment by default
        if (savedInstanceState == null) {
            showHomeFragment();
        }
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(this);
        binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
    }

    private void observeViewModel() {
        viewModel.getViewState().observe(this, state -> {
            // Update UI if needed
        });
    }

    private void showHomeFragment() {
        if (homeFragment == null) {
            homeFragment = new HomeFragment();
        }
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, homeFragment)
                .commit();
    }

    private void showHistoryFragment() {
        if (historyFragment == null) {
            historyFragment = new HistoryFragment();
        }
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, historyFragment)
                .commit();
    }

    private void showProfileFragment() {
        if (profileFragment == null) {
            profileFragment = new ProfileFragment();
        }
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, profileFragment)
                .commit();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_home) {
            showHomeFragment();
            return true;
        } else if (itemId == R.id.nav_history) {
            showHistoryFragment();
            return true;
        } else if (itemId == R.id.nav_profile) {
            showProfileFragment();
            return true;
        }
        return false;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
