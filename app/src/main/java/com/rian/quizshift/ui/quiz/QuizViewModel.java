package com.rian.quizshift.ui.quiz;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.rian.quizshift.domain.model.QuizSession;
import com.rian.quizshift.domain.model.QuizResult;
import com.rian.quizshift.domain.usecase.FinishQuizUseCase;
import com.rian.quizshift.domain.usecase.StartQuizUseCase;
import com.rian.quizshift.domain.usecase.SubmitAnswerUseCase;

public class QuizViewModel extends AndroidViewModel {
    private final StartQuizUseCase startQuizUseCase;
    private final SubmitAnswerUseCase submitAnswerUseCase;
    private final FinishQuizUseCase finishQuizUseCase;

    private final MutableLiveData<QuizViewState> viewState = new MutableLiveData<>(new QuizViewState());

    private QuizSession quizSession;
    private int currentQuestionIndex = 0;

    public QuizViewModel(@NonNull Application application) {
        super(application);
        this.startQuizUseCase = new StartQuizUseCase(application);
        this.submitAnswerUseCase = new SubmitAnswerUseCase(application);
        this.finishQuizUseCase = new FinishQuizUseCase(application);
    }

    public MutableLiveData<QuizViewState> getViewState() {
        return viewState;
    }

    public void startQuiz() {
        viewState.setValue(new QuizViewState(true, false, null, null, null));

        startQuizUseCase.execute(new StartQuizUseCase.StartQuizCallback() {
            @Override
            public void onSuccess(QuizSession session) {
                quizSession = session;
                currentQuestionIndex = 0;
                viewState.postValue(new QuizViewState(false, false, session, session.getCurrentQuestion(), null));
            }

            @Override
            public void onError(String message) {
                viewState.postValue(new QuizViewState(false, false, null, null, message));
            }
        });
    }

    public void selectAnswer(String answer) {
        if (quizSession != null && quizSession.getCurrentQuestion() != null) {
            quizSession.getCurrentQuestion().setSelectedAnswer(answer);

            // Submit answer to server
            submitAnswerUseCase.execute(
                quizSession.getIdKuis(),
                quizSession.getCurrentQuestion().getIdSoal(),
                answer,
                quizSession.getCurrentQuestion().getUrutanSoal(),
                new SubmitAnswerUseCase.SubmitAnswerCallback() {
                    @Override
                    public void onSuccess(boolean isCorrect) {
                        // Answer saved, could show feedback if needed
                    }

                    @Override
                    public void onError(String message) {
                        // Continue even if submission fails
                    }
                }
            );

            QuizViewState current = viewState.getValue();
            if (current != null) {
                viewState.setValue(current.withQuestion(quizSession.getCurrentQuestion()));
            }
        }
    }

    public void goToNextQuestion() {
        if (quizSession != null && quizSession.canGoNext()) {
            quizSession.goNext();
            currentQuestionIndex++;
            QuizViewState current = viewState.getValue();
            if (current != null) {
                viewState.setValue(current.withQuestion(quizSession.getCurrentQuestion())
                        .withProgress(getProgressPercent()));
            }
        }
    }

    public void goToPreviousQuestion() {
        if (quizSession != null && quizSession.canGoPrevious()) {
            quizSession.goPrevious();
            currentQuestionIndex--;
            QuizViewState current = viewState.getValue();
            if (current != null) {
                viewState.setValue(current.withQuestion(quizSession.getCurrentQuestion())
                        .withProgress(getProgressPercent()));
            }
        }
    }

    public void goToQuestion(int index) {
        if (quizSession != null && index >= 0 && index < quizSession.getTotalQuestions()) {
            quizSession.setCurrentPosition(index);
            currentQuestionIndex = index;
            QuizViewState current = viewState.getValue();
            if (current != null) {
                viewState.setValue(current.withQuestion(quizSession.getCurrentQuestion())
                        .withProgress(getProgressPercent()));
            }
        }
    }

    public void finishQuiz(final FinishQuizCallback callback) {
        if (quizSession != null) {
            viewState.setValue(new QuizViewState(true, false, quizSession, quizSession.getCurrentQuestion(), null));

            finishQuizUseCase.execute(quizSession.getIdKuis(), new FinishQuizUseCase.FinishQuizCallback() {
                @Override
                public void onSuccess(QuizResult result) {
                    viewState.postValue(new QuizViewState(false, true, null, null, null, result));
                    callback.onResult(result);
                }

                @Override
                public void onError(String message) {
                    viewState.postValue(new QuizViewState(false, false, quizSession, quizSession.getCurrentQuestion(), message));
                    callback.onError(message);
                }
            });
        }
    }

    public boolean canGoNext() {
        return quizSession != null && quizSession.canGoNext();
    }

    public boolean canGoPrevious() {
        return quizSession != null && quizSession.canGoPrevious();
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public int getTotalQuestions() {
        return quizSession != null ? quizSession.getTotalQuestions() : 0;
    }

    private int getProgressPercent() {
        if (quizSession == null) return 0;
        return (int) ((currentQuestionIndex + 1) * 100.0 / quizSession.getTotalQuestions());
    }

    public interface FinishQuizCallback {
        void onResult(QuizResult result);
        void onError(String message);
    }

    public static class QuizViewState {
        private final boolean isLoading;
        private final boolean isFinished;
        private final QuizSession session;
        private final com.rian.quizshift.domain.model.Soal currentQuestion;
        private final String errorMessage;
        private final QuizResult result;
        private final int progress;

        public QuizViewState() {
            this(false, false, null, null, null, null, 0);
        }

        public QuizViewState(boolean isLoading, boolean isFinished, QuizSession session,
                             com.rian.quizshift.domain.model.Soal currentQuestion, String errorMessage) {
            this(isLoading, isFinished, session, currentQuestion, errorMessage, null, 0);
        }

        public QuizViewState(boolean isLoading, boolean isFinished, QuizSession session,
                             com.rian.quizshift.domain.model.Soal currentQuestion, String errorMessage,
                             QuizResult result) {
            this(isLoading, isFinished, session, currentQuestion, errorMessage, result, 0);
        }

        public QuizViewState(boolean isLoading, boolean isFinished, QuizSession session,
                             com.rian.quizshift.domain.model.Soal currentQuestion, String errorMessage,
                             QuizResult result, int progress) {
            this.isLoading = isLoading;
            this.isFinished = isFinished;
            this.session = session;
            this.currentQuestion = currentQuestion;
            this.errorMessage = errorMessage;
            this.result = result;
            this.progress = progress;
        }

        public QuizViewState withQuestion(com.rian.quizshift.domain.model.Soal question) {
            return new QuizViewState(isLoading, isFinished, session, question, errorMessage, result, progress);
        }

        public QuizViewState withProgress(int progress) {
            return new QuizViewState(isLoading, isFinished, session, currentQuestion, errorMessage, result, progress);
        }

        public boolean isLoading() { return isLoading; }
        public boolean isFinished() { return isFinished; }
        public QuizSession getSession() { return session; }
        public com.rian.quizshift.domain.model.Soal getCurrentQuestion() { return currentQuestion; }
        public String getErrorMessage() { return errorMessage; }
        public QuizResult getResult() { return result; }
        public int getProgress() { return progress; }
    }
}
