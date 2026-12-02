package com.spamguard.data;

import com.spamguard.model.AnalysisRequest;
import com.spamguard.model.AnalysisResponse;
import com.spamguard.model.ModelInfo;
import com.spamguard.network.RetrofitClient;

import retrofit2.Callback;
import retrofit2.Response;

public class SpamRepository {
    public void analyze(String text, Callback<AnalysisResponse> callback) {
        RetrofitClient.getApi().analyze(new AnalysisRequest(text)).enqueue(callback);
    }

    public void getModelInfo(Callback<ModelInfo> callback) {
        RetrofitClient.getApi().getModelInfo().enqueue(callback);
    }

    public static <T> String errorMessage(Response<T> response) {
        return "Erreur du serveur (" + response.code() + ").";
    }
}
