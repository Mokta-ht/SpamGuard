package com.supptic.spamguard.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.supptic.spamguard.R;
import com.supptic.spamguard.data.HistoriqueRepository;
import com.supptic.spamguard.model.Analyse;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.network.ApiClient;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private EditText editSms;
    private TextView textResultat;
    private HistoriqueRepository historique;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editSms = findViewById(R.id.editSms);
        textResultat = findViewById(R.id.textResultat);
        Button buttonAnalyser = findViewById(R.id.buttonAnalyser);
        historique = new HistoriqueRepository(this);

        buttonAnalyser.setOnClickListener(v -> analyser());
    }

    private void analyser() {
        String texte = editSms.getText().toString().trim();
        if (texte.isEmpty()) {
            Toast.makeText(this, "Veuillez saisir un SMS", Toast.LENGTH_SHORT).show();
            return;
        }

        ApiClient.getApi().analyser(new RequeteAnalyse(texte)).enqueue(new Callback<ReponseAnalyse>() {
            @Override
            public void onResponse(@NonNull Call<ReponseAnalyse> call,
                                   @NonNull Response<ReponseAnalyse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(MainActivity.this, "Erreur API : " + response.code(),
                            Toast.LENGTH_LONG).show();
                    return;
                }

                ReponseAnalyse reponse = response.body();
                Analyse analyse = new Analyse(texte, reponse.isSpam(), reponse.getLabel(),
                        reponse.getProbabiliteSpam());
                historique.ajouter(analyse);

                textResultat.setText(String.format(Locale.FRANCE,
                        "Résultat : %s\nProbabilité spam : %.2f %%",
                        reponse.getLabel().toUpperCase(), reponse.getProbabiliteSpam() * 100));
            }

            @Override
            public void onFailure(@NonNull Call<ReponseAnalyse> call,
                                  @NonNull Throwable throwable) {
                Toast.makeText(MainActivity.this,
                        "API inaccessible : démarrez l'API sur le port 8000",
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_historique) {
            startActivity(new Intent(this, HistoriqueActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
