package com.yassine.yassinebahadiexamendesignpatternsenset.strategy;

/**
 * @author pc
 **/
public class TarifStandard implements Tarification {

    public double calculer(double poids, double distance) {
        return 5 + 0.08 * distance + 1.50 * poids;
    }
}