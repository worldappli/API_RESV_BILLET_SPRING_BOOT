package com.worldappli.reservation_billet.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.worldappli.reservation_billet.repository.PaiementRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;

/** Annule les réservations restées sans paiement, pour libérer leur place. */
@Service
public class ExpirationReservations {

    private static final Logger log = LoggerFactory.getLogger(ExpirationReservations.class);

    private final ReservationRepository reservationRepository;
    private final PaiementRepository paiementRepository;
    private final Duration delai;

    public ExpirationReservations(ReservationRepository reservationRepository, PaiementRepository paiementRepository,
            @Value("${app.reservation.delai-paiement-minutes}") long delaiMinutes) {
        if (delaiMinutes < 1) {
            throw new IllegalStateException("DELAI_PAIEMENT_MINUTES doit être au moins 1");
        }
        this.reservationRepository = reservationRepository;
        this.paiementRepository = paiementRepository;
        this.delai = Duration.ofMinutes(delaiMinutes);
    }

    @Scheduled(initialDelay = 60_000, fixedDelay = 60_000)
    @Transactional
    public void annulerNonPayees() {
        LocalDateTime limite = LocalDateTime.now(ZoneOffset.UTC).minus(delai);
        // Le paiement est revérifié une fois la ligne verrouillée : il a pu arriver entre-temps.
        long annulees = reservationRepository.verrouillerNonPayeesAvant(limite).stream()
                .filter(reservation -> !paiementRepository.existsByReservationId(reservation.getId()))
                .peek(reservation -> reservation.setStatut("Annulée"))
                .count();
        if (annulees > 0) {
            log.info("{} réservation(s) non payée(s) annulée(s)", annulees);
        }
    }
}
