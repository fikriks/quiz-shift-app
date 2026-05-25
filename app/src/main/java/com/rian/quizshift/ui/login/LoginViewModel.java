package com.rian.quizshift.ui.login;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.rian.quizshift.data.remote.dto.LoginResponse;
import com.rian.quizshift.data.remote.dto.PesertaDto;
import com.rian.quizshift.domain.usecase.LoginUseCase;

public class LoginViewModel extends AndroidViewModel {
    private final LoginUseCase loginUseCase;
    private final MutableLiveData<LoginViewState> viewState = new MutableLiveData<>(new LoginViewState());

    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.loginUseCase = new LoginUseCase(application);
    }

    public MutableLiveData<LoginViewState> getViewState() {
        return viewState;
    }

    public void login(String username, String password) {
        viewState.setValue(new LoginViewState(true, null, null));

        loginUseCase.execute(username, password, new LoginUseCase.LoginCallback() {
            @Override
            public void onSuccess(LoginResponse loginResponse) {
                PesertaDto peserta = loginResponse.getPeserta();
                viewState.postValue(new LoginViewState(false, true, peserta));
            }

            @Override
            public void onError(String message) {
                viewState.postValue(new LoginViewState(false, false, null, message));
            }
        });
    }

    public static class LoginViewState {
        private final boolean isLoading;
        private final boolean isSuccess;
        private final PesertaDto user;
        private final String errorMessage;

        public LoginViewState() {
            this(false, false, null, null);
        }

        public LoginViewState(boolean isLoading, Boolean isSuccess, PesertaDto user) {
            this(isLoading, isSuccess, user, null);
        }

        public LoginViewState(boolean isLoading, Boolean isSuccess, PesertaDto user, String errorMessage) {
            this.isLoading = isLoading;
            this.isSuccess = isSuccess != null ? isSuccess : false;
            this.user = user;
            this.errorMessage = errorMessage;
        }

        public boolean isLoading() { return isLoading; }
        public boolean isSuccess() { return isSuccess; }
        public PesertaDto getUser() { return user; }
        public String getErrorMessage() { return errorMessage; }
    }
}
