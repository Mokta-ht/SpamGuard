package com.spamguard;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.spamguard.model.AnalysisResponse;
import com.spamguard.model.ModelInfo;
import com.spamguard.viewmodel.AnalysisViewModel;
import com.spamguard.viewmodel.ModelViewModel;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private LinearLayout analysisPage;
    private LinearLayout modelPage;
    private EditText messageInput;
    private ProgressBar analysisProgress;
    private ProgressBar modelProgress;
    private TextView analysisResult;
    private TextView modelResult;
    private AnalysisViewModel analysisViewModel;
    private ModelViewModel modelViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        analysisViewModel = new ViewModelProvider(this).get(AnalysisViewModel.class);
        modelViewModel = new ViewModelProvider(this).get(ModelViewModel.class);
        setContentView(createContent());
        observeViewModels();
        modelViewModel.load();
    }

    private View createContent() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(16), dp(20), dp(16));

        TextView title = new TextView(this);
        title.setText("SpamGuard");
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        root.addView(title, params(-1, -2));

        LinearLayout navigation = new LinearLayout(this);
        Button analysisTab = new Button(this);
        analysisTab.setText("Analyser");
        Button modelTab = new Button(this);
        modelTab.setText("À propos du modèle");
        navigation.addView(analysisTab, new LinearLayout.LayoutParams(0, dp(52), 1));
        navigation.addView(modelTab, new LinearLayout.LayoutParams(0, dp(52), 1));
        root.addView(navigation, params(-1, -2));

        ScrollView scroll = new ScrollView(this);
        LinearLayout pages = new LinearLayout(this);
        pages.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(pages);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        analysisPage = new LinearLayout(this);
        analysisPage.setOrientation(LinearLayout.VERTICAL);
        addText(analysisPage, "Collez le SMS à vérifier (1 à 1 000 caractères).", 16);
        messageInput = new EditText(this);
        messageInput.setHint("Texte du SMS");
        messageInput.setGravity(Gravity.TOP | Gravity.START);
        messageInput.setMinLines(5);
        messageInput.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1000)});
        analysisPage.addView(messageInput, params(-1, dp(140)));
        Button analyzeButton = new Button(this);
        analyzeButton.setText("Analyser le message");
        analysisPage.addView(analyzeButton, params(-1, -2));
        analysisProgress = new ProgressBar(this);
        analysisProgress.setVisibility(View.GONE);
        analysisPage.addView(analysisProgress, centered());
        analysisResult = addText(analysisPage, "", 18);
        analyzeButton.setOnClickListener(v ->
                analysisViewModel.analyze(messageInput.getText().toString()));

        modelPage = new LinearLayout(this);
        modelPage.setOrientation(LinearLayout.VERTICAL);
        addText(modelPage,
                "Performances du modèle entraîné sur SMS Spam Collection (messages en anglais).", 16);
        Button refresh = new Button(this);
        refresh.setText("Actualiser les informations");
        modelPage.addView(refresh, params(-1, -2));
        refresh.setOnClickListener(v -> modelViewModel.load());
        modelProgress = new ProgressBar(this);
        modelProgress.setVisibility(View.GONE);
        modelPage.addView(modelProgress, centered());
        modelResult = addText(modelPage, "", 16);
        addText(modelPage,
                "Limite : les résultats sur des arnaques en français peuvent être moins fiables.",
                14);

        pages.addView(analysisPage, params(-1, -2));
        pages.addView(modelPage, params(-1, -2));
        analysisTab.setOnClickListener(v -> showPage(true));
        modelTab.setOnClickListener(v -> showPage(false));
        showPage(true);
        return root;
    }

    private void observeViewModels() {
        analysisViewModel.getState().observe(this, state -> {
            analysisProgress.setVisibility(state.loading ? View.VISIBLE : View.GONE);
            if (state.error != null) {
                analysisResult.setText(state.error);
            } else if (state.result != null) {
                analysisResult.setText(formatAnalysis(state.result));
            } else if (!state.loading) {
                analysisResult.setText("");
            }
        });
        modelViewModel.getState().observe(this, state -> {
            modelProgress.setVisibility(state.loading ? View.VISIBLE : View.GONE);
            if (state.error != null) {
                modelResult.setText(state.error);
            } else if (state.info != null) {
                modelResult.setText(formatModelInfo(state.info));
            } else if (!state.loading) {
                modelResult.setText("");
            }
        });
    }

    private String formatAnalysis(AnalysisResponse result) {
        return (result.isSpam() ? "SPAM" : "MESSAGE LÉGITIME")
                + "\nClasse : " + result.getLabel()
                + "\nProbabilité de spam : "
                + String.format(Locale.getDefault(), "%.1f%%",
                result.getProbabilite_spam() * 100);
    }

    private String formatModelInfo(ModelInfo info) {
        return "Algorithme : " + info.getAlgorithme()
                + "\nExactitude : " + percent(info.getExactitude())
                + "\nPrécision spam : " + percent(info.getPrecision_spam())
                + "\nRappel spam : " + percent(info.getRappel_spam())
                + "\nF1 spam : " + percent(info.getF1_spam())
                + "\nMessages d’entraînement : " + info.getNb_entrainement()
                + "\nMessages de test : " + info.getNb_test()
                + "\nEntraîné le : " + info.getDate_entrainement();
    }

    private String percent(double value) {
        return String.format(Locale.getDefault(), "%.1f%%", value * 100);
    }

    private void showPage(boolean analysis) {
        analysisPage.setVisibility(analysis ? View.VISIBLE : View.GONE);
        modelPage.setVisibility(analysis ? View.GONE : View.VISIBLE);
    }

    private TextView addText(LinearLayout parent, String value, float size) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        parent.addView(text, params(-1, -2));
        return text;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width, height);
    }

    private LinearLayout.LayoutParams centered() {
        LinearLayout.LayoutParams result = params(-2, -2);
        result.gravity = Gravity.CENTER_HORIZONTAL;
        return result;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
