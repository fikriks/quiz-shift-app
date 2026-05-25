package com.rian.quizshift.ui.profile;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.rian.quizshift.data.local.SharedPreferencesManager;
import com.rian.quizshift.data.remote.dto.PesertaDto;
import com.rian.quizshift.domain.model.User;
import com.rian.quizshift.domain.usecase.LogoutUseCase;

public class ProfileViewModel extends AndroidViewModel {
    private final SharedPreferencesManager prefsManager;
    private final LogoutUseCase logoutUseCase;
    private final MutableLiveData<ProfileViewState> viewState = new MutableLiveData<>(new ProfileViewState(null, false));

    public ProfileViewModel(@NonNull Application application) {
        super(application);
        this.prefsManager = new SharedPreferencesManager(application);
        this.logoutUseCase = new LogoutUseCase(application);
        loadUserData();
    }

    public MutableLiveData<ProfileViewState> getViewState() {
        return viewState;
    }

    public void logout() {
        logoutUseCase.execute();
        viewState.setValue(new ProfileViewState(null, true));
    }

    private void loadUserData() {
        PesertaDto peserta = prefsManager.getUser();
        if (peserta != null) {
            User user = new User(
                peserta.getIdPeserta(),
                peserta.getUsername(),
                peserta.getNamaLengkap(),
                peserta.getEmail(),
                peserta.getNoHp(),
                peserta.getStatus(),
                peserta.getJenjang()
            );
            viewState.setValue(new ProfileViewState(user, false));
        }
    }

    public static class ProfileViewState {
        private final User user;
        private final boolean shouldNavigateToLogin;

        public ProfileViewState(User user, boolean shouldNavigateToLogin) {
            this.user = user;
            this.shouldNavigateToLogin = shouldNavigateToLogin;
        }

        public User getUser() { return user; }
        public boolean shouldNavigateToLogin() { return shouldNavigateToLogin; }
    }
}
