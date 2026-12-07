package com.yassine.yassinebahadiexamendesignpatternsenset.security;

/**
 * @author pc
 **/
public class UtilisateurCourant {

    private static Role role;

    public static void connecter(Role nouveauRole) {
        role = nouveauRole;
    }

    public static Role getRole() {
        return role;
    }

    public static void deconnecter() {
        role = null;
    }
}
