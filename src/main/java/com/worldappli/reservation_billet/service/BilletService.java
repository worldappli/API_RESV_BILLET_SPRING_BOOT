package com.worldappli.reservation_billet.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.mapper.BilletMapper;
import com.worldappli.reservation_billet.model.Billet;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.repository.BilletRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.security.CompteConnecte;
import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.BilletDTO;

@Service
public class BilletService {

    private final BilletRepository billetRepository;
    private final ReservationRepository reservationRepository;
    private final ControleAcces acces;

    public BilletService(BilletRepository billetRepository, ReservationRepository reservationRepository, ControleAcces acces) {
        this.billetRepository = billetRepository;
        this.reservationRepository = reservationRepository;
        this.acces = acces;
    }

    /** L'admin voit tout, la compagnie ses trajets, le client ses réservations. */
    public List<BilletDTO> getAll() {
        CompteConnecte compte = acces.compte();
        List<Billet> liste = compte.admin() ? billetRepository.findAll()
                : compte.estCompagnie() ? billetRepository.findByReservationHoraireTrajetTransportCompagnieId(compte.id())
                : billetRepository.findByReservationUtilisateurId(compte.id());
        return liste.stream()
                .map(BilletMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BilletDTO getById(Long id) {
        return billetRepository.findById(id)
                .map(billet -> {
                    acces.exigerLecture(billet.getReservation());
                    return BilletMapper.toDTO(billet);
                })
                .orElse(null);
    }

    /** Un seul billet par réservation : s'il existe déjà, il est renvoyé. Un client ne l'obtient qu'une fois la réservation confirmée. */
    public BilletDTO create(BilletDTO dto) {
        Reservation reservation = reservation(dto.getReservationId());
        acces.exigerLecture(reservation);
        if (acces.compte().estClient() && !estConfirmee(reservation)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La réservation n'est pas encore confirmée");
        }
        return billetRepository.findFirstByReservationIdOrderById(reservation.getId())
                .map(BilletMapper::toDTO)
                .orElseGet(() -> {
                    dto.setId(null);
                    return enregistrer(dto, reservation);
                });
    }

    /** L'interface écrit « Confirmé » ou « Confirmée ». */
    private static boolean estConfirmee(Reservation reservation) {
        String statut = reservation.getStatut();
        return "Confirmé".equals(statut) || "Confirmée".equals(statut);
    }

    public BilletDTO update(Long id, BilletDTO dto) {
        acces.exigerGestion(charger(id).getReservation());
        Reservation reservation = reservation(dto.getReservationId());
        acces.exigerGestion(reservation);
        dto.setId(id);
        return enregistrer(dto, reservation);
    }

    public void delete(Long id) {
        Billet billet = charger(id);
        acces.exigerGestion(billet.getReservation());
        billetRepository.delete(billet);
    }

    private BilletDTO enregistrer(BilletDTO dto, Reservation reservation) {
        dto.setDateEmission(Timestamp.from(Instant.now()));
        dto.setCodeBillet(UUID.randomUUID().toString().replace("-", "").substring(0, 10));
        return BilletMapper.toDTO(billetRepository.save(BilletMapper.toEntity(dto, reservation)));
    }

    private Billet charger(Long id) {
        return billetRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Billet non trouvé"));
    }

    private Reservation reservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Réservation non trouvée"));
    }
}
