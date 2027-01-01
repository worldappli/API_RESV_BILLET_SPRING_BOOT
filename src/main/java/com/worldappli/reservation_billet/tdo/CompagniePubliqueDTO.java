package com.worldappli.reservation_billet.tdo;

import com.worldappli.reservation_billet.model.Compagnie;

/** Ce que tout compte connecté peut voir d'une compagnie. */
public record CompagniePubliqueDTO(Long id, String nom) {

    public static CompagniePubliqueDTO de(Compagnie compagnie) {
        return new CompagniePubliqueDTO(compagnie.getId(), compagnie.getNom());
    }
}
