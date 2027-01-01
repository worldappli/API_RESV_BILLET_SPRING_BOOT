package com.worldappli.reservation_billet.service;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.repository.HoraireRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.security.ControleAcces;

/** Places d'un horaire. Toute réservation non annulée occupe un siège, payée ou non. */
@Service
public class PlacesService {

    private final HoraireRepository horaireRepository;
    private final ReservationRepository reservationRepository;

    public PlacesService(HoraireRepository horaireRepository, ReservationRepository reservationRepository) {
        this.horaireRepository = horaireRepository;
        this.reservationRepository = reservationRepository;
    }

    public static boolean occupeUnePlace(String statut) {
        return !"Annulée".equals(statut) && !"Annulé".equals(statut);
    }

    /** À appeler dans la transaction qui enregistre la réservation. */
    @Transactional(propagation = Propagation.MANDATORY)
    public void exigerPlaceLibre(Long horaireId) {
        int places = horaireRepository.verrouillerPlaces(horaireId)
                .orElseThrow(() -> ControleAcces.introuvable("Horaire non trouvé"));
        if (reservationRepository.compterOccupees(horaireId) >= places) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Plus de place disponible pour cet horaire");
        }
    }

    /** La capacité ne peut pas descendre sous le nombre de places déjà réservées. */
    @Transactional(propagation = Propagation.MANDATORY)
    public void exigerCapacite(Long horaireId, Integer nouvelleCapacite) {
        horaireRepository.verrouillerPlaces(horaireId);
        long occupees = reservationRepository.compterOccupees(horaireId);
        if (nouvelleCapacite != null && nouvelleCapacite < occupees) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Impossible : " + occupees + " places sont déjà réservées");
        }
    }

    public long occupees(Long horaireId) {
        return reservationRepository.compterOccupees(horaireId);
    }

    /** Places occupées par horaire ; un horaire sans réservation est absent. */
    public Map<Long, Long> occupeesParHoraire() {
        return reservationRepository.compterOccupeesParHoraire().stream()
                .collect(Collectors.toMap(ligne -> (Long) ligne[0], ligne -> (Long) ligne[1]));
    }
}
