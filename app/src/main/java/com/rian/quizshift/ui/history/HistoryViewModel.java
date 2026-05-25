package com.rian.quizshift.ui.history;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.rian.quizshift.domain.model.QuizHistory;
import com.rian.quizshift.domain.usecase.GetQuizHistoryUseCase;

import java.util.ArrayList;
import java.util.List;

public class HistoryViewModel extends AndroidViewModel {
    private final GetQuizHistoryUseCase getHistoryUseCase;
    private final MutableLiveData<HistoryViewState> viewState = new MutableLiveData<>(new HistoryViewState(false, new ArrayList<>()));

    public HistoryViewModel(@NonNull Application application) {
        super(application);
        this.getHistoryUseCase = new GetQuizHistoryUseCase(application);
    }

    public MutableLiveData<HistoryViewState> getViewState() {
        return viewState;
    }

    public void loadHistory() {
        viewState.setValue(new HistoryViewState(true, null));

        getHistoryUseCase.execute(new GetQuizHistoryUseCase.GetHistoryCallback() {
            @Override
            public void onSuccess(List<QuizHistory> history) {
                viewState.postValue(new HistoryViewState(false, history));
            }

            @Override
            public void onError(String message) {
                viewState.postValue(new HistoryViewState(false, new ArrayList<>()));
            }
        });
    }

    public static class HistoryViewState {
        private final boolean isLoading;
        private final List<QuizHistory> history;

        public HistoryViewState(boolean isLoading, List<QuizHistory> history) {
            this.isLoading = isLoading;
            this.history = history != null ? history : new ArrayList<>();
        }

        public boolean isLoading() { return isLoading; }
        public List<QuizHistory> getHistory() { return history; }
    }
}
