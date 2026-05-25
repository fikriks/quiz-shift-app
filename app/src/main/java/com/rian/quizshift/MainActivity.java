package com.rian.quizshift;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.rian.quizshift.data.local.SharedPreferencesManager;
import com.rian.quizshift.ui.home.HomeActivity;
import com.rian.quizshift.ui.login.LoginActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferencesManager prefsManager = new SharedPreferencesManager(this);
        Class<?> destination;

        if (prefsManager.isLoggedIn()) {
            destination = HomeActivity.class;
        } else {
            destination = LoginActivity.class;
        }

        Intent intent = new Intent(this, destination);
        startActivity(intent);
        finish();
    }
}
