package com.supptic.spamguard.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.data.HistoriqueRepository;

public class HistoriqueActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        RecyclerView recyclerView = findViewById(R.id.recyclerHistorique);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        AnalyseAdapter adapter = new AnalyseAdapter();
        recyclerView.setAdapter(adapter);
        adapter.setAnalyses(new HistoriqueRepository(this).getHistorique());

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Historique");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
