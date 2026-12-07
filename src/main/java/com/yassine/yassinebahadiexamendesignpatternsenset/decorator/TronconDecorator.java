package com.yassine.yassinebahadiexamendesignpatternsenset.decorator;

import com.yassine.yassinebahadiexamendesignpatternsenset.model.Troncon;

/**
 * @author pc
 **/
public abstract class TronconDecorator extends Troncon {

    protected Troncon troncon;

    public TronconDecorator(Troncon troncon) {
        super(
                troncon.getDepart(),
                troncon.getArrivee(),
                troncon.getDistance(),
                troncon.getTarification()
        );

        this.troncon = troncon;
    }

    @Override
    public double calculerCout(double poids) {
        return troncon.calculerCout(poids);
    }
}
