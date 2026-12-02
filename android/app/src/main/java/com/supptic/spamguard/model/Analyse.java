package com.supptic.spamguard.model;

public class Analyse {
    private final String texte;
    private final boolean spam;
    private final String label;
    private final double probabiliteSpam;

    public Analyse(String texte, boolean spam, String label, double probabiliteSpam) {
        this.texte = texte;
        this.spam = spam;
        this.label = label;
        this.probabiliteSpam = probabiliteSpam;
    }

    public String getTexte() { return texte; }
    public boolean isSpam() { return spam; }
    public String getLabel() { return label; }
    public double getProbabiliteSpam() { return probabiliteSpam; }
}
