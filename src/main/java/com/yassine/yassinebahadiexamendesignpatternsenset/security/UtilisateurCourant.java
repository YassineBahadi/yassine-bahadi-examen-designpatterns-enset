package com.yassine.yassinebahadiexamendesignpatternsenset.security;

/**
 * @author pc
 **/
public class UtilisateurCourant {

    private static final ThreadLocal<Role> role =
            new ThreadLocal<>();

    public static void connecter(Role nouveauRole) {
        role.set(nouveauRole);
    }

    public static Role getRole() {
        return role.get();
    }

    public static void deconnecter() {
        role.remove();
    }
}
