package com.yassine.yassinebahadiexamendesignpatternsenset.model;

import com.yassine.yassinebahadiexamendesignpatternsenset.observer.Observateur;
import com.yassine.yassinebahadiexamendesignpatternsenset.state.EtatExpedition;
import com.yassine.yassinebahadiexamendesignpatternsenset.state.Preparation;

import java.util.ArrayList;
import java.util.List;


/**
 * @author pc
 **/
public class Expedition {

    private Colis colis;
    private List<Troncon> itineraire = new ArrayList<Troncon>();
    private EtatExpedition etat = new Preparation();

    private List<Observateur> observateurs = new ArrayList<Observateur>();

    public Expedition(Colis colis) {
        this.colis = colis;
    }

    public void ajouterTroncon(Troncon troncon) {
        if (!(etat instanceof Preparation)) {
            throw new IllegalStateException(
                    "Modification interdite hors préparation");
        }

        if (!itineraire.isEmpty()) {
            Site dernier = itineraire.get(itineraire.size() - 1)
                    .getArrivee();

            if (!dernier.getCode().equals(
                    troncon.getDepart().getCode())) {
                throw new IllegalArgumentException(
                        "Itinéraire discontinu");
            }
        }

        itineraire.add(troncon);
    }

    public boolean itineraireValide() {
        return !itineraire.isEmpty();
    }

    public double estimerCout() {
        if (!itineraireValide()) {
            throw new IllegalStateException(
                    "Itinéraire invalide");
        }

        double total = 0;

        for (int i = 0; i < itineraire.size(); i++) {
            Troncon troncon = itineraire.get(i);
            total += troncon.calculerCout(colis.getPoids());
        }

        return total;
    }

    public void expedier() {
        if (!itineraireValide()) {
            throw new IllegalStateException("Itinéraire invalide");
        }

        etat = etat.expedier();
        notifierObservateurs();
    }

    public void confirmerLivraison() {
        etat = etat.confirmerLivraison();
        notifierObservateurs();
    }

    public String getEtat() {
        return etat.getNom();
    }

    public Colis getColis() {
        return colis;
    }

    public List<Troncon> getItineraire() {
        return itineraire;
    }

    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);
    }

    public void supprimerObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    private void notifierObservateurs() {
        for (Observateur observateur : observateurs) {
            observateur.notifier(etat.getNom());
        }
    }

}