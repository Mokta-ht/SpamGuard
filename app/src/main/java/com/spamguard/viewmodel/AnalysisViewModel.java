package com.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.spamguard.data.SpamRepository;
import com.spamguard.model.AnalysisResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnalysisViewModel extends ViewModel {
    private final SpamRepository repository = new SpamRepository();
    private final MutableLiveData<State> state = new MutableLiveData<>(State.idle());

    public LiveData<State> getState() {
        return state;
    }

    public void analyze(String text) {
        String normalized = text == null ? "" : text.trim();
        if (normalized.isEmpty() || normalized.length() > 1000) {
            state.setValue(State.error("Saisissez un message de 1 à 1 000 caractères."));
            return;
        }

        state.setValue(State.loading());
        repository.analyze(normalized, new Callback<AnalysisResponse>() {
            @Override
            public void onResponse(Call<AnalysisResponse> call, Response<AnalysisResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    state.postValue(State.success(response.body()));
                } else {
                    state.postValue(State.error(SpamRepository.errorMessage(response)));
                }
            }

            @Override
            public void onFailure(Call<AnalysisResponse> call, Throwable error) {
                state.postValue(State.error("Connexion impossible. Vérifiez que l’API est démarrée."));
            }
        });
    }

    public static class State {
        public final boolean loading;
        public final AnalysisResponse result;
        public final String error;

        private State(boolean loading, AnalysisResponse result, String error) {
            this.loading = loading;
            this.result = result;
            this.error = error;
        }

        public static State idle() {
            return new State(false, null, null);
        }

        public static State loading() {
            return new State(true, null, null);
        }

        public static State success(AnalysisResponse result) {
            return new State(false, result, null);
        }

        public static State error(String error) {
            return new State(false, null, error);
        }
    }
}
