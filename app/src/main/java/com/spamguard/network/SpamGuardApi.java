package com.spamguard.network;

import com.spamguard.model.AnalysisRequest;
import com.spamguard.model.AnalysisResponse;
import com.spamguard.model.ModelInfo;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface SpamGuardApi {
    @GET("api/sante")
    Call<Void> health();

    @GET("api/modele")
    Call<ModelInfo> getModelInfo();

    @POST("api/analyser")
    Call<AnalysisResponse> analyze(@Body AnalysisRequest request);
}
