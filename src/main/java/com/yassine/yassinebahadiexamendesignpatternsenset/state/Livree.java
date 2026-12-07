package com.yassine.yassinebahadiexamendesignpatternsenset.state;

/**
 * @author pc
 **/
public class Livree implements EtatExpedition {

    public EtatExpedition expedier() {
        throw new IllegalStateException(
                "Expédition déjà livrée");
    }

    public EtatExpedition confirmerLivraison() {
        throw new IllegalStateException(
                "Expédition déjà livrée");
    }

    public String getNom() {
        return "Livrée";
    }
}