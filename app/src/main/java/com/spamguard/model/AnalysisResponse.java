package com.spamguard.model;

public class AnalysisResponse {
    private boolean spam;
    private String label;
    private double probabilite_spam;

    public boolean isSpam() {
        return spam;
    }

    public String getLabel() {
        return label;
    }

    public double getProbabilite_spam() {
        return probabilite_spam;
    }
}
