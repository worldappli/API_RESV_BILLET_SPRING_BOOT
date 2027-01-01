package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.mapper.PaiementMapper;
import com.worldappli.reservation_billet.model.Paiement;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.repository.PaiementRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.security.CompteConnecte;
import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.PaiementDTO;

@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final ReservationRepository reservationRepository;
    private final ControleAcces acces;

    public PaiementService(PaiementRepository paiementRepository, ReservationRepository reservationRepository, ControleAcces acces) {
        this.paiementRepository = paiementRepository;
        this.reservationRepository = reservationRepository;
        this.acces = acces;
    }

    /** L'admin voit tout, la compagnie ses trajets, le client ses réservations. */
    public List<PaiementDTO> getAll() {
        CompteConnecte compte = acces.compte();
        List<Paiement> liste = compte.admin() ? paiementRepository.findAll()
                : compte.estCompagnie() ? paiementRepository.findByReservationHoraireTrajetTransportCompagnieId(compte.id())
                : paiementRepository.findByReservationUtilisateurId(compte.id());
        return liste.stream()
                .map(PaiementMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PaiementDTO getById(Long id) {
        return paiementRepository.findById(id)
                .map(paiement -> {
                    acces.exigerLecture(paiement.getReservation());
                    return PaiementMapper.toDTO(paiement);
                })
                .orElse(null);
    }

    @Transactional
    public PaiementDTO create(PaiementDTO dto) {
        Reservation reservation = reservationRepository.verrouiller(dto.getReservationId())
                .orElseThrow(() -> ControleAcces.introuvable("Réservation non trouvée"));
        acces.exigerGestion(reservation);
        if (!PlacesService.occupeUnePlace(reservation.getStatut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette réservation est annulée");
        }
        dto.setId(null);
        return enregistrer(dto, reservation);
    }

    public PaiementDTO update(Long id, PaiementDTO dto) {
        acces.exigerGestion(charger(id).getReservation());
        Reservation reservation = reservation(dto.getReservationId());
        acces.exigerGestion(reservation);
        dto.setId(id);
        return enregistrer(dto, reservation);
    }

    public void delete(Long id) {
        Paiement paiement = charger(id);
        acces.exigerGestion(paiement.getReservation());
        paiementRepository.delete(paiement);
    }

    private PaiementDTO enregistrer(PaiementDTO dto, Reservation reservation) {
        dto.setDatePaiement(Timestamp.from(Instant.now()));
        return PaiementMapper.toDTO(paiementRepository.save(PaiementMapper.toEntity(dto, reservation)));
    }

    private Paiement charger(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Paiement non trouvé"));
    }

    private Reservation reservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Réservation non trouvée"));
    }
}
