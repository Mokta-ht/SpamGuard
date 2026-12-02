package com.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.spamguard.data.SpamRepository;
import com.spamguard.model.ModelInfo;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ModelViewModel extends ViewModel {
    private final SpamRepository repository = new SpamRepository();
    private final MutableLiveData<State> state = new MutableLiveData<>(State.idle());

    public LiveData<State> getState() {
        return state;
    }

    public void load() {
        state.setValue(State.loading());
        repository.getModelInfo(new Callback<ModelInfo>() {
            @Override
            public void onResponse(Call<ModelInfo> call, Response<ModelInfo> response) {
                if (response.isSuccessful() && response.body() != null) {
                    state.postValue(State.success(response.body()));
                } else {
                    state.postValue(State.error(SpamRepository.errorMessage(response)));
                }
            }

            @Override
            public void onFailure(Call<ModelInfo> call, Throwable error) {
                state.postValue(State.error("Connexion impossible. Vérifiez que l’API est démarrée."));
            }
        });
    }

    public static class State {
        public final boolean loading;
        public final ModelInfo info;
        public final String error;

        private State(boolean loading, ModelInfo info, String error) {
            this.loading = loading;
            this.info = info;
            this.error = error;
        }

        public static State idle() {
            return new State(false, null, null);
        }

        public static State loading() {
            return new State(true, null, null);
        }

        public static State success(ModelInfo info) {
            return new State(false, info, null);
        }

        public static State error(String error) {
            return new State(false, null, error);
        }
    }
}
