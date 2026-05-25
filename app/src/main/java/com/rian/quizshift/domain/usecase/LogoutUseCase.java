package com.rian.quizshift.domain.usecase;

import android.content.Context;

import com.rian.quizshift.data.repository.AuthRepository;

public class LogoutUseCase {
    private final AuthRepository authRepository;

    public LogoutUseCase(Context context) {
        this.authRepository = new AuthRepository(context);
    }

    public void execute() {
        authRepository.clearSession();
    }
}
