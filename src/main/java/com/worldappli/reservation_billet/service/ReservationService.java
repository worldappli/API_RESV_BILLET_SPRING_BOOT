package com.worldappli.reservation_billet.service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.worldappli.reservation_billet.mapper.ReservationMapper;
import com.worldappli.reservation_billet.model.Horaire;
import com.worldappli.reservation_billet.model.Reservation;
import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.HoraireRepository;
import com.worldappli.reservation_billet.repository.ReservationRepository;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;
import com.worldappli.reservation_billet.security.CompteConnecte;
import com.worldappli.reservation_billet.security.ControleAcces;
import com.worldappli.reservation_billet.tdo.ReservationDTO;

@Service
public class ReservationService {

    private static final String EN_ATTENTE = "En attente";
    private static final String ANNULEE = "Annulée";

    private final ReservationRepository reservationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final HoraireRepository horaireRepository;
    private final ControleAcces acces;

    public ReservationService(ReservationRepository reservationRepository, UtilisateurRepository utilisateurRepository,
            HoraireRepository horaireRepository, ControleAcces acces) {
        this.reservationRepository = reservationRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.horaireRepository = horaireRepository;
        this.acces = acces;
    }

    /** L'admin voit tout, la compagnie ses trajets, le client ses réservations. */
    public List<ReservationDTO> getAll() {
        CompteConnecte compte = acces.compte();
        List<Reservation> reservations = compte.admin() ? reservationRepository.findAll()
                : compte.estCompagnie() ? reservationRepository.findByHoraireTrajetTransportCompagnieId(compte.id())
                : reservationRepository.findByUtilisateurId(compte.id());
        return reservations.stream()
                .map(ReservationMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO getById(Long id) {
        return reservationRepository.findById(id)
                .map(reservation -> {
                    acces.exigerLecture(reservation);
                    return ReservationMapper.toDTO(reservation);
                })
                .orElse(null);
    }

    /** Un client réserve pour son propre compte ; la réservation attend toujours un paiement. */
    public ReservationDTO create(ReservationDTO dto) {
        CompteConnecte compte = acces.compte();
        if (compte.estCompagnie()) {
            throw ControleAcces.refus();
        }
        dto.setId(null);
        if (compte.estClient()) {
            dto.setUtilisateurId(compte.id());
            dto.setStatut(EN_ATTENTE);
            dto.setDateReservation(LocalDateTime.now(ZoneOffset.UTC));
        }
        Utilisateur utilisateur = utilisateurRepository.findById(dto.getUtilisateurId())
                .orElseThrow(() -> ControleAcces.introuvable("Utilisateur non trouvé"));
        return ReservationMapper.toDTO(
                reservationRepository.save(ReservationMapper.toEntity(dto, utilisateur, horaire(dto.getHoraireId()))));
    }

    /** Le client peut corriger le passager ou annuler tant que rien n'est payé. Confirmer revient à la compagnie ou à l'admin. */
    public ReservationDTO update(Long id, ReservationDTO dto) {
        Reservation reservation = charger(id);
        acces.exigerLecture(reservation);
        CompteConnecte compte = acces.compte();

        if (compte.estClient()) {
            exigerEnAttente(reservation);
            if (!EN_ATTENTE.equals(dto.getStatut()) && !ANNULEE.equals(dto.getStatut())) {
                throw ControleAcces.refus();
            }
        } else {
            Horaire horaire = horaire(dto.getHoraireId());
            acces.exigerGestion(horaire.getTrajet());
            reservation.setHoraire(horaire);
            reservation.setDateReservation(dto.getDateReservation());
            if (compte.admin()) {
                reservation.setUtilisateur(utilisateurRepository.findById(dto.getUtilisateurId())
                        .orElseThrow(() -> ControleAcces.introuvable("Utilisateur non trouvé")));
            }
        }
        reservation.setStatut(dto.getStatut());
        reservation.setNom_passager(dto.getNom_passager());
        reservation.setPrenom_passager(dto.getPrenom_passager());
        return ReservationMapper.toDTO(reservationRepository.save(reservation));
    }

    public void delete(Long id) {
        Reservation reservation = charger(id);
        acces.exigerLecture(reservation);
        if (acces.compte().estClient()) {
            exigerEnAttente(reservation);
        }
        reservationRepository.delete(reservation);
    }

    private static void exigerEnAttente(Reservation reservation) {
        if (!EN_ATTENTE.equals(reservation.getStatut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette réservation ne peut plus être modifiée");
        }
    }

    private Reservation charger(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Réservation non trouvée"));
    }

    private Horaire horaire(Long id) {
        return horaireRepository.findById(id)
                .orElseThrow(() -> ControleAcces.introuvable("Horaire non trouvé"));
    }
}
