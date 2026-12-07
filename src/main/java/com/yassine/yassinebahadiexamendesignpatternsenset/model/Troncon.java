package com.yassine.yassinebahadiexamendesignpatternsenset.model;

import com.yassine.yassinebahadiexamendesignpatternsenset.strategy.Tarification;

/**
 * @author pc
 **/
public class Troncon {

    private Site depart;
    private Site arrivee;
    private double distance;
    private Tarification tarification;

    public Troncon(Site depart, Site arrivee,
                   double distance, Tarification tarification) {

        if (distance <= 0) {
            throw new IllegalArgumentException("La distance doit être positive");
        }

        this.depart = depart;
        this.arrivee = arrivee;
        this.distance = distance;
        this.tarification = tarification;
    }

    public Site getDepart() {
        return depart;
    }

    public Site getArrivee() {
        return arrivee;
    }

    public double getDistance() {
        return distance;
    }

    public Tarification getTarification() {
        return tarification;
    }

    public void setTarification(Tarification tarification) {
        this.tarification = tarification;
    }

    public double calculerCout(double poids) {
        return tarification.calculer(poids, distance);
    }
}