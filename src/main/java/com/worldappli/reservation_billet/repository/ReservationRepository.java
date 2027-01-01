package com.worldappli.reservation_billet.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.worldappli.reservation_billet.model.Reservation;

import jakarta.persistence.LockModeType;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUtilisateurId(Long utilisateurId);

    List<Reservation> findByHoraireTrajetTransportCompagnieId(Long compagnieId);

    /** Bloque la réservation jusqu'à la fin de la transaction. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from Reservation r where r.id = :id")
    Optional<Reservation> verrouiller(Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select r from Reservation r
            where r.statut = 'En attente' and r.dateReservation < :limite
            and not exists (select p.id from Paiement p where p.reservation = r)
            order by r.id""")
    List<Reservation> verrouillerNonPayeesAvant(LocalDateTime limite);

    @Query("select count(r) from Reservation r where r.horaire.id = :horaireId and r.statut not in ('Annulée', 'Annulé')")
    long compterOccupees(Long horaireId);

    /** Lignes [id de l'horaire, nombre de places occupées]. */
    @Query("select r.horaire.id, count(r) from Reservation r where r.statut not in ('Annulée', 'Annulé') group by r.horaire.id")
    List<Object[]> compterOccupeesParHoraire();
}
