package com.worldappli.reservation_billet.tdo;

/** Champs acceptés à l'inscription. Le rôle et le statut sont fixés par le serveur. */
public record InscriptionUtilisateurDTO(String nom, String prenom, String email, String motDePasse,
        String telephone, String adresse) {
}
