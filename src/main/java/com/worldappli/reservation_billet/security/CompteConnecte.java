package com.worldappli.reservation_billet.security;

import java.security.Principal;

/** Compte qui fait la requête : un utilisateur (client ou admin) ou une compagnie. */
public record CompteConnecte(Type type, Long id, String email, boolean admin, boolean actif) implements Principal {

    public enum Type { UTILISATEUR, COMPAGNIE }

    @Override
    public String getName() {
        return email;
    }

    public boolean estCompagnie() {
        return type == Type.COMPAGNIE;
    }

    public boolean estClient() {
        return type == Type.UTILISATEUR && !admin;
    }

    /** Rôle Spring Security. Un compte non activé n'en a aucun. */
    public String autorite() {
        if (!actif) {
            return null;
        }
        if (estCompagnie()) {
            return "ROLE_COMPAGNIE";
        }
        return admin ? "ROLE_ADMIN" : "ROLE_CLIENT";
    }
}
