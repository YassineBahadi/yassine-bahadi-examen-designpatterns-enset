package com.yassine.yassinebahadiexamendesignpatternsenset.state;

/**
 * @author pc
 **/
public class EnTransit implements EtatExpedition {

    public EtatExpedition expedier() {
        throw new IllegalStateException(
                "Expédition déjà en transit");
    }

    public EtatExpedition confirmerLivraison() {
        return new Livree();
    }

    public String getNom() {
        return "En transit";
    }
}