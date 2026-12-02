package com.supptic.spamguard.network;

import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface SpamApi {
    @POST("api/analyser")
    Call<ReponseAnalyse> analyser(@Body RequeteAnalyse requete);
}
