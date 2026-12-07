package com.yassine.yassinebahadiexamendesignpatternsenset.state;

/**
 * @author pc
 **/
public class Preparation implements EtatExpedition {

    public EtatExpedition expedier() {
        return new EnTransit();
    }

    public EtatExpedition confirmerLivraison() {
        throw new IllegalStateException(
                "Impossible : expédition en préparation");
    }

    public String getNom() {
        return "Préparation";
    }
}