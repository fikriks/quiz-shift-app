package com.rian.quizshift;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;

public class QuizShiftApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Disable dark mode globally throughout the application to force light mode
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }
}
