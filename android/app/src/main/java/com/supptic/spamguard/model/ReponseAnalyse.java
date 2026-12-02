package com.supptic.spamguard.model;

public class ReponseAnalyse {
    private boolean spam;
    private String label;
    private double probabilite_spam;

    public boolean isSpam() { return spam; }
    public String getLabel() { return label; }
    public double getProbabiliteSpam() { return probabilite_spam; }
}
