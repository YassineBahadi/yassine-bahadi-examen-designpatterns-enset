package com.yassine.yassinebahadiexamendesignpatternsenset.strategy;

/**
 * @author pc
 **/
public class TarifExpress implements Tarification {

    public double calculer(double poids, double distance) {
        return 10 + 0.12 * distance + 2 * poids;
    }
}