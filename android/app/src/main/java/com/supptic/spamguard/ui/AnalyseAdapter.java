package com.supptic.spamguard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.model.Analyse;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AnalyseAdapter extends RecyclerView.Adapter<AnalyseAdapter.ViewHolder> {
    private final List<Analyse> analyses = new ArrayList<>();

    public void setAnalyses(List<Analyse> nouvellesAnalyses) {
        analyses.clear();
        analyses.addAll(nouvellesAnalyses);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_analyse, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Analyse analyse = analyses.get(position);
        holder.label.setText(analyse.getLabel().toUpperCase());
        holder.texte.setText(analyse.getTexte());
        holder.probabilite.setText(String.format(Locale.FRANCE, "Probabilité spam : %.2f %%",
                analyse.getProbabiliteSpam() * 100));
    }

    @Override
    public int getItemCount() {
        return analyses.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView label;
        final TextView texte;
        final TextView probabilite;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            label = itemView.findViewById(R.id.textLabel);
            texte = itemView.findViewById(R.id.textTexte);
            probabilite = itemView.findViewById(R.id.textProbabilite);
        }
    }
}
