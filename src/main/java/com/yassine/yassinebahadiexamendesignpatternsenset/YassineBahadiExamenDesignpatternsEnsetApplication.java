package com.yassine.yassinebahadiexamendesignpatternsenset;

import com.yassine.yassinebahadiexamendesignpatternsenset.javafx.MainApp;
import javafx.application.Application;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.yassine.yassinebahadiexamendesignpatternsenset.decorator.ManutentionSpeciale;
import com.yassine.yassinebahadiexamendesignpatternsenset.decorator.SuiviRenforce;
import com.yassine.yassinebahadiexamendesignpatternsenset.model.*;
import com.yassine.yassinebahadiexamendesignpatternsenset.observer.ServiceClient;
import com.yassine.yassinebahadiexamendesignpatternsenset.observer.TableauDeBord;
import com.yassine.yassinebahadiexamendesignpatternsenset.security.Role;
import com.yassine.yassinebahadiexamendesignpatternsenset.security.UtilisateurCourant;
import com.yassine.yassinebahadiexamendesignpatternsenset.strategy.TarifExpress;
import com.yassine.yassinebahadiexamendesignpatternsenset.strategy.TarifStandard;
@SpringBootApplication
public class YassineBahadiExamenDesignpatternsEnsetApplication
        implements CommandLineRunner {

    public static void main(String[] args) {

        // Démarrage de Spring Boot
        SpringApplication.run(
                YassineBahadiExamenDesignpatternsEnsetApplication.class,
                args
        );

        // Démarrage de JavaFX
        Application.launch(MainApp.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== TEST EXPEDITION =====");

        // Création des sites
        Site casa = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
        Site kenitra = new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS);

        // Création du colis
        Colis colis = new Colis("COL001", 2);

        // Création de l'expédition
        Expedition expedition = new Expedition(colis);

        // Création des tronçons
        Troncon t1 = new Troncon(
                casa, rabat, 90, new TarifStandard()
        );

        Troncon t2 = new Troncon(
                rabat, kenitra, 45, new TarifExpress()
        );

        // Décorateurs cumulables
        t1 = new SuiviRenforce(t1);
        t1 = new ManutentionSpeciale(t1);

        expedition.ajouterTroncon(t1);
        expedition.ajouterTroncon(t2);

        // Pattern Observer
        expedition.ajouterObservateur(new TableauDeBord());
        expedition.ajouterObservateur(new ServiceClient());

        System.out.println(
                "Coût total : " + expedition.estimerCout() + " DH"
        );

        // Test de sécurité avec CLIENT
        UtilisateurCourant.connecter(Role.CLIENT);

        try {
            expedition.expedier();
        } catch (SecurityException e) {
            System.out.println("Sécurité : " + e.getMessage());
        }

        System.out.println(
                "État après refus : " + expedition.getEtat()
        );

        // Test avec AGENT
        UtilisateurCourant.connecter(Role.AGENT);

        expedition.expedier();

        System.out.println("État : " + expedition.getEtat());

        expedition.confirmerLivraison();

        System.out.println(
                "État final : " + expedition.getEtat()
        );

        UtilisateurCourant.deconnecter();

        System.out.println("===== FIN TEST =====");
    }
}