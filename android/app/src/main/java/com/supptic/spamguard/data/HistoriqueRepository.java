package com.supptic.spamguard.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.supptic.spamguard.model.Analyse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HistoriqueRepository {
    private static final String PREFS = "spamguard_prefs";
    private static final String KEY = "historique";
    private final SharedPreferences preferences;
    private final Gson gson = new Gson();

    public HistoriqueRepository(Context context) {
        preferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public List<Analyse> getHistorique() {
        String json = preferences.getString(KEY, "[]");
        Type type = new TypeToken<List<Analyse>>() {}.getType();
        List<Analyse> items = gson.fromJson(json, type);
        return items != null ? items : new ArrayList<>();
    }

    public void ajouter(Analyse analyse) {
        List<Analyse> items = getHistorique();
        items.add(0, analyse);
        preferences.edit().putString(KEY, gson.toJson(items)).apply();
    }
}
