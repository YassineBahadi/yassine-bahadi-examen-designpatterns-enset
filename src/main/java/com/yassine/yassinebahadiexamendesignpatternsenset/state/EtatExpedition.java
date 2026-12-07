package com.yassine.yassinebahadiexamendesignpatternsenset.state;

/**
 * @author pc
 **/
public interface EtatExpedition {

    EtatExpedition expedier();

    EtatExpedition confirmerLivraison();

    String getNom();
}