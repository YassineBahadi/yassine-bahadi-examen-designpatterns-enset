package com.yassine.yassinebahadiexamendesignpatternsenset.decorator;

import com.yassine.yassinebahadiexamendesignpatternsenset.model.Troncon;

/**
 * @author pc
 **/
public class ManutentionSpeciale extends TronconDecorator {

    public ManutentionSpeciale(Troncon troncon) {
        super(troncon);
    }

    @Override
    public double calculerCout(double poids) {
        return super.calculerCout(poids) + 7;
    }
}