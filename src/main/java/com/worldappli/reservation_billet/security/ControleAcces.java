package com.worldappli.reservation_billet.security;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.model.Compagnie;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.model.Trajet;
import com.worldappli.reservation_billet.model.Transport;

/** Règles d'accès communes : chacun ne touche qu'à ses propres données, l'admin à tout. */
@Component
public class ControleAcces {

    public CompteConnecte compte() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof CompteConnecte compte) {
            return compte;
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Connexion requise");
    }

    public static ResponseStatusException refus() {
        return new ResponseStatusException(HttpStatus.FORBIDDEN, "Accès refusé");
    }

    public static ResponseStatusException introuvable(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }

    public boolean estUtilisateurOuAdmin(Long utilisateurId) {
        CompteConnecte c = compte();
        return c.admin() || (!c.estCompagnie() && Objects.equals(c.id(), utilisateurId));
    }

    public boolean estCompagnieOuAdmin(Long compagnieId) {
        CompteConnecte c = compte();
        return c.admin() || (c.estCompagnie() && Objects.equals(c.id(), compagnieId));
    }

    public void exigerUtilisateurOuAdmin(Long utilisateurId) {
        if (!estUtilisateurOuAdmin(utilisateurId)) {
            throw refus();
        }
    }

    public void exigerCompagnieOuAdmin(Long compagnieId) {
        if (!estCompagnieOuAdmin(compagnieId)) {
            throw refus();
        }
    }

    public void exigerGestion(Compagnie compagnie) {
        exigerCompagnieOuAdmin(compagnie == null ? null : compagnie.getId());
    }

    public void exigerGestion(Transport transport) {
        exigerGestion(transport == null ? null : transport.getCompagnie());
    }

    public void exigerGestion(Trajet trajet) {
        exigerGestion(trajet == null ? null : trajet.getTransport());
    }

    /** La compagnie qui assure le trajet, ou l'admin. */
    public void exigerGestion(Reservation reservation) {
        exigerGestion(reservation.getHoraire().getTrajet());
    }

    /** Le client qui a réservé, la compagnie qui assure le trajet, ou l'admin. */
    public void exigerLecture(Reservation reservation) {
        if (!estUtilisateurOuAdmin(reservation.getUtilisateur().getId())) {
            exigerGestion(reservation);
        }
    }
}
