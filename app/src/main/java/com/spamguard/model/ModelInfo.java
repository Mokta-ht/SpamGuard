package com.spamguard.model;

public class ModelInfo {
    private String algorithme;
    private double exactitude;
    private double precision_spam;
    private double rappel_spam;
    private double f1_spam;
    private int nb_entrainement;
    private int nb_test;
    private String date_entrainement;

    public String getAlgorithme() {
        return algorithme;
    }

    public double getExactitude() {
        return exactitude;
    }

    public double getPrecision_spam() {
        return precision_spam;
    }

    public double getRappel_spam() {
        return rappel_spam;
    }

    public double getF1_spam() {
        return f1_spam;
    }

    public int getNb_entrainement() {
        return nb_entrainement;
    }

    public int getNb_test() {
        return nb_test;
    }

    public String getDate_entrainement() {
        return date_entrainement;
    }
}
