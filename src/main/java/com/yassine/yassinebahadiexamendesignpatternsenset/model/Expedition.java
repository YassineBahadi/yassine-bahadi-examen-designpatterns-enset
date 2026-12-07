package com.yassine.yassinebahadiexamendesignpatternsenset.model;

import com.yassine.yassinebahadiexamendesignpatternsenset.observer.Observateur;
import com.yassine.yassinebahadiexamendesignpatternsenset.security.Role;
import com.yassine.yassinebahadiexamendesignpatternsenset.security.UtilisateurCourant;
import com.yassine.yassinebahadiexamendesignpatternsenset.state.EtatExpedition;
import com.yassine.yassinebahadiexamendesignpatternsenset.state.Preparation;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.List;


/**
 * @author pc
 **/
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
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
            throw new IllegalStateException(
                    "Impossible : itinéraire invalide");
        }

        // Vérification des droits
        if (UtilisateurCourant.getRole() != Role.AGENT) {
            throw new SecurityException(
                    "Seul un AGENT peut expédier un colis");
        }

        // Changement d'état uniquement si autorisé
        etat = etat.expedier();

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