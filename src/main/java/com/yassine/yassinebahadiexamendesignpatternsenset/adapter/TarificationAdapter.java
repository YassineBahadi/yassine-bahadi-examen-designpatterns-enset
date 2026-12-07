package com.yassine.yassinebahadiexamendesignpatternsenset.adapter;

import com.yassine.yassinebahadiexamendesignpatternsenset.strategy.Tarification;

/**
 * @author pc
 **/
public class TarificationAdapter implements Tarification {

    private AncienCalculateur ancienCalculateur;

    public TarificationAdapter(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    public double calculer(double poids, double distance) {

        int poidsGrammes = (int) Math.round(poids * 1000);

        int prixCentimes =
                ancienCalculateur.prixCentimes(poidsGrammes, distance);

        return prixCentimes / 100.0;
    }
}