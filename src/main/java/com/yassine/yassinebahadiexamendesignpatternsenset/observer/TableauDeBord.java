package com.yassine.yassinebahadiexamendesignpatternsenset.observer;

/**
 * @author pc
 **/
public class TableauDeBord implements Observateur {

    public void notifier(String etat) {
        System.out.println("[TABLEAU DE BORD] Nouvel état : " + etat);
    }
}