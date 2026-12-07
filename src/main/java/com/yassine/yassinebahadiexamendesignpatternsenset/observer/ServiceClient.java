package com.yassine.yassinebahadiexamendesignpatternsenset.observer;

/**
 * @author pc
 **/
public class ServiceClient implements Observateur {

    public void notifier(String etat) {
        System.out.println("[SERVICE CLIENT] Expédition : " + etat);
    }
}