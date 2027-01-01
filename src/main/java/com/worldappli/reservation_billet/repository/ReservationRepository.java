package com.worldappli.reservation_billet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.worldappli.reservation_billet.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUtilisateurId(Long utilisateurId);

    List<Reservation> findByHoraireTrajetTransportCompagnieId(Long compagnieId);

    @Query("select count(r) from Reservation r where r.horaire.id = :horaireId and r.statut not in ('Annulée', 'Annulé')")
    long compterOccupees(Long horaireId);

    /** Lignes [id de l'horaire, nombre de places occupées]. */
    @Query("select r.horaire.id, count(r) from Reservation r where r.statut not in ('Annulée', 'Annulé') group by r.horaire.id")
    List<Object[]> compterOccupeesParHoraire();
}
