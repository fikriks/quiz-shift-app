package com.rian.quizshift.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.rian.quizshift.data.local.SharedPreferencesManager;
import com.rian.quizshift.data.remote.dto.PesertaDto;
import com.rian.quizshift.domain.model.Statistics;
import com.rian.quizshift.domain.model.User;
import com.rian.quizshift.domain.usecase.GetStatisticsUseCase;

public class HomeViewModel extends AndroidViewModel {
    private final SharedPreferencesManager prefsManager;
    private final GetStatisticsUseCase getStatisticsUseCase;
    private final MutableLiveData<HomeViewState> viewState = new MutableLiveData<>(new HomeViewState());

    public HomeViewModel(@NonNull Application application) {
        super(application);
        this.prefsManager = new SharedPreferencesManager(application);
        this.getStatisticsUseCase = new GetStatisticsUseCase(application);
        loadUserData();
        loadStatistics();
    }

    public MutableLiveData<HomeViewState> getViewState() {
        return viewState;
    }

    public void refreshStatistics() {
        loadStatistics();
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
            HomeViewState current = viewState.getValue();
            if (current != null) {
                viewState.setValue(current.withUser(user));
            }
        }
    }

    private void loadStatistics() {
        getStatisticsUseCase.execute(new GetStatisticsUseCase.GetStatisticsCallback() {
            @Override
            public void onSuccess(Statistics statistics) {
                HomeViewState current = viewState.getValue();
                if (current != null) {
                    viewState.postValue(current.withStatistics(statistics));
                }
            }

            @Override
            public void onError(String message) {
                // Silently fail - statistics is optional
            }
        });
    }

    public static class HomeViewState {
        private final User user;
        private final Statistics statistics;
        private final boolean isLoading;

        public HomeViewState() {
            this(null, null, false);
        }

        public HomeViewState(User user, Statistics statistics, boolean isLoading) {
            this.user = user;
            this.statistics = statistics;
            this.isLoading = isLoading;
        }

        public HomeViewState withUser(User user) {
            return new HomeViewState(user, this.statistics, this.isLoading);
        }

        public HomeViewState withStatistics(Statistics statistics) {
            return new HomeViewState(this.user, statistics, false);
        }

        public User getUser() { return user; }
        public Statistics getStatistics() { return statistics; }
        public boolean isLoading() { return isLoading; }
    }
}
