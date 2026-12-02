package com.spamguard.model;

public class AnalysisRequest {
    private final String texte;

    public AnalysisRequest(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }
}
