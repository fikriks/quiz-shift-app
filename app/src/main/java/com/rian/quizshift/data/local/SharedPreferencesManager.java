package com.rian.quizshift.data.local;

import android.content.Context;
import android.content.SharedPreferences;

import com.rian.quizshift.data.remote.dto.PesertaDto;
import com.google.gson.Gson;

public class SharedPreferencesManager {
    private static final String PREFS_NAME = "QuizShiftPrefs";
    private static final String KEY_TOKEN = "auth_token";
    private static final String KEY_USER = "user_data";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    private final SharedPreferences prefs;
    private final Gson gson;

    public SharedPreferencesManager(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.gson = new Gson();
    }

    public void saveToken(String token) {
        prefs.edit().putString(KEY_TOKEN, token).apply();
    }

    public String getToken() {
        return prefs.getString(KEY_TOKEN, null);
    }

    public void clearToken() {
        prefs.edit().remove(KEY_TOKEN).apply();
    }

    public void saveUser(PesertaDto user) {
        String userJson = gson.toJson(user);
        prefs.edit().putString(KEY_USER, userJson).apply();
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, true).apply();
    }

    public PesertaDto getUser() {
        String userJson = prefs.getString(KEY_USER, null);
        if (userJson != null) {
            return gson.fromJson(userJson, PesertaDto.class);
        }
        return null;
    }

    public void clearUser() {
        prefs.edit().remove(KEY_USER).apply();
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, false).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void clearAll() {
        prefs.edit().clear().apply();
    }
}
