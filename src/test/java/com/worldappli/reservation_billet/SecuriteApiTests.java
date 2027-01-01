package com.worldappli.reservation_billet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import com.worldappli.reservation_billet.model.*;
import com.worldappli.reservation_billet.repository.*;
import com.worldappli.reservation_billet.security.CompteConnecte.Type;
import com.worldappli.reservation_billet.security.JwtService;
import com.worldappli.reservation_billet.service.ExpirationReservations;

@SpringBootTest(properties = {
        "spring.config.import=",
        "spring.datasource.url=jdbc:h2:mem:test;MODE=PostgreSQL",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.show-sql=false",
        "ADMIN_USERNAME=inutilise", "ADMIN_PASSWORD=inutilise",
        "MAIL_USERNAME=test", "MAIL_PASSWORD=test",
        "FRONTEND_URL=https://billets.example,http://localhost:5173",
        "DELAI_PAIEMENT_MINUTES=30",
        "JWT_SECRET=une-cle-de-test-assez-longue-pour-hs256"
})
@AutoConfigureMockMvc
@Transactional
class SecuriteApiTests {

    @Autowired MockMvc mvc;
    @Autowired JwtService jwt;
    @Autowired PasswordEncoder encoder;
    @Autowired UtilisateurRepository utilisateurs;
    @Autowired CompagnieRepository compagnies;
    @Autowired TransportRepository transports;
    @Autowired TrajetRepository trajets;
    @Autowired HoraireRepository horaires;
    @Autowired ReservationRepository reservations;
    @Autowired BilletRepository billets;
    @Autowired ExpirationReservations expiration;
    @MockitoBean JavaMailSender mail;

    Utilisateur alice, bob, admin, inactif;
    Compagnie compA, compB;
    Transport busA;
    Trajet trajetA;
    Horaire horaireA;
    Reservation resaAlice;

    @BeforeEach
    void donnees() {
        alice = utilisateur("alice@test", "Client", "Actif");
        bob = utilisateur("bob@test", "Client", "Actif");
        admin = utilisateur("admin@test", "admin", "Actif");
        inactif = utilisateur("inactif@test", "Client", "desactivé");
        compA = compagnie("a@test");
        compB = compagnie("b@test");
        busA = new Transport();
        busA.setCompagnie(compA);
        transports.save(busA);
        trajetA = new Trajet();
        trajetA.setTransport(busA);
        trajetA.setPrix(BigDecimal.TEN);
        trajets.save(trajetA);
        horaireA = new Horaire();
        horaireA.setTrajet(trajetA);
        horaireA.setDateDepart(LocalDateTime.now());
        horaireA.setDateArrivee(LocalDateTime.now());
        horaireA.setNombre_place(10);
        horaires.save(horaireA);
        resaAlice = new Reservation();
        resaAlice.setUtilisateur(alice);
        resaAlice.setHoraire(horaireA);
        resaAlice.setStatut("En attente");
        resaAlice.setDateReservation(LocalDateTime.now());
        reservations.save(resaAlice);
    }

    Utilisateur utilisateur(String email, String role, String statut) {
        Utilisateur u = new Utilisateur();
        u.setEmail(email);
        u.setRole(role);
        u.setStatut(statut);
        u.setMotDePasse(encoder.encode("bon"));
        return utilisateurs.save(u);
    }

    Compagnie compagnie(String email) {
        Compagnie c = new Compagnie();
        c.setNom("Compagnie " + email);
        c.setEmail(email);
        c.setStatut("Actif");
        c.setMotDePasse(encoder.encode("bon"));
        return compagnies.save(c);
    }

    ResultActions appel(MockHttpServletRequestBuilder req, Object compte, String json) throws Exception {
        if (compte instanceof Utilisateur u) {
            req.header("Authorization", "Bearer " + jwt.generateToken(Type.UTILISATEUR, u.getEmail()));
        } else if (compte instanceof Compagnie c) {
            req.header("Authorization", "Bearer " + jwt.generateToken(Type.COMPAGNIE, c.getEmail()));
        }
        if (json != null) {
            req.contentType(MediaType.APPLICATION_JSON).content(json);
        }
        return mvc.perform(req);
    }

    String resa(Long utilisateurId, String statut) {
        return """
            {"utilisateurId":%d,"horaireId":%d,"dateReservation":"2027-01-01T10:00:00.000Z","statut":"%s","nom_passager":"N","prenom_passager":"P"}
            """.formatted(utilisateurId, horaireA.getId(), statut);
    }

    String paiement() {
        return """
            {"reservationId":%d,"montant":10,"modePaiement":"Espèces","statut":"Validé"}""".formatted(resaAlice.getId());
    }

    String billet() {
        return "{\"reservationId\":%d,\"format\":\"PDF\"}".formatted(resaAlice.getId());
    }

    @Test
    void sansConnexion() throws Exception {
        for (String route : new String[] {"/api/utilisateur", "/api/compagnie", "/api/trajet", "/api/reservation",
                "/api/paiement", "/api/billet", "/api/auth/me", "/api/test-mail"}) {
            appel(get(route), null, null).andExpect(status().isUnauthorized());
        }
        mvc.perform(get("/api/trajet").header("Authorization", "Bearer faux")).andExpect(status().isUnauthorized());
    }

    @Test
    void inscriptionSansPrivilegeNiSecret() throws Exception {
        String json = """
            {"id":%d,"nom":"X","prenom":"Y","email":"x@test","motDePasse":"secret","role":"admin","statut":"Actif"}""".formatted(alice.getId());
        appel(post("/api/utilisateur"), null, json).andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("Client"))
                .andExpect(jsonPath("$.statut").value("desactivé"))
                .andExpect(jsonPath("$.motDePasse").doesNotExist())
                .andExpect(jsonPath("$.verificationToken").doesNotExist());
        assertThat(utilisateurs.findByEmail("x@test").orElseThrow().getId()).isNotEqualTo(alice.getId());
        assertThat(utilisateurs.findByEmail("alice@test")).isPresent();
        appel(post("/api/utilisateur"), null, json).andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").exists());
        appel(post("/api/compagnie"), null, "{\"nom\":\"C\",\"email\":\"c@test\",\"motDePasse\":\"secret\",\"statut\":\"Actif\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("desactivé"))
                .andExpect(jsonPath("$.motDePasse").doesNotExist())
                .andExpect(jsonPath("$.verificationToken").doesNotExist());
    }

    @Test
    void activationDuCompte() throws Exception {
        inactif.setVerificationToken("jeton");
        utilisateurs.save(inactif);
        appel(get("/api/verification?token=jeton"), null, null).andExpect(status().isOk());
        appel(get("/api/trajet"), inactif, null).andExpect(status().isOk());
    }

    @Test
    void comptes() throws Exception {
        appel(get("/api/utilisateur"), alice, null).andExpect(status().isForbidden());
        appel(get("/api/utilisateur"), admin, null).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].motDePasse").doesNotExist());
        appel(get("/api/utilisateur/" + bob.getId()), alice, null).andExpect(status().isForbidden());
        appel(get("/api/utilisateur/" + alice.getId()), alice, null).andExpect(status().isOk());
        appel(delete("/api/utilisateur/" + bob.getId()), alice, null).andExpect(status().isForbidden());
        appel(delete("/api/utilisateur/" + bob.getId()), bob, null).andExpect(status().isOk());
        appel(delete("/api/compagnie/" + compA.getId()), compB, null).andExpect(status().isForbidden());
        appel(delete("/api/compagnie/" + compA.getId()), alice, null).andExpect(status().isForbidden());
        appel(get("/api/compagnie/" + compA.getId()), alice, null).andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").exists()).andExpect(jsonPath("$.email").doesNotExist());
        appel(get("/api/compagnie/" + compA.getId()), compA, null).andExpect(jsonPath("$.email").value("a@test"))
                .andExpect(jsonPath("$.motDePasse").doesNotExist());
    }

    @Test
    void compteInactifEtRoles() throws Exception {
        appel(get("/api/auth/me"), inactif, null).andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("desactivé"));
        appel(get("/api/trajet"), inactif, null).andExpect(status().isForbidden());
        // même email des deux côtés : un token d'utilisateur ne vaut pas pour la compagnie
        Utilisateur homonyme = utilisateur("a@test", "Client", "Actif");
        appel(get("/api/auth/c/me"), homonyme, null).andExpect(status().isForbidden());
        appel(delete("/api/transport/" + busA.getId()), homonyme, null).andExpect(status().isForbidden());
    }

    @Test
    void offreDeTransport() throws Exception {
        String transport = "{\"id\":%d,\"type\":\"Bus\",\"compagnie\":{\"id\":%d}}".formatted(busA.getId(), compA.getId());
        appel(post("/api/transport"), alice, transport).andExpect(status().isForbidden());
        appel(post("/api/transport"), compB, transport).andExpect(status().isCreated())
                .andExpect(jsonPath("$.compagnie.id").value(compB.getId()))
                .andExpect(jsonPath("$.compagnie.email").doesNotExist());
        assertThat(transports.findById(busA.getId()).orElseThrow().getCompagnie().getId()).isEqualTo(compA.getId());
        appel(post("/api/gare"), compA, "{\"nom\":\"G\",\"compagnie\":{\"id\":1}}").andExpect(status().isOk())
                .andExpect(jsonPath("$.compagnie.id").value(compA.getId()));

        String horaire = "{\"trajetId\":%d,\"dateDepart\":\"2027-01-01T10:00\",\"dateArrivee\":\"2027-01-01T12:00\",\"nombre_place\":5}"
                .formatted(trajetA.getId());
        appel(post("/api/horaire"), compB, horaire).andExpect(status().isForbidden());
        appel(post("/api/horaire"), compA, horaire).andExpect(status().isOk());
        appel(put("/api/horaire/" + horaireA.getId()), compB, horaire).andExpect(status().isForbidden());
        appel(put("/api/horaire/" + horaireA.getId()), compA, horaire).andExpect(status().isOk());
        appel(delete("/api/horaire/" + horaireA.getId()), compB, null).andExpect(status().isForbidden());
        appel(delete("/api/trajet/" + trajetA.getId()), compB, null).andExpect(status().isForbidden());
        appel(get("/api/trajet"), alice, null).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].transport.compagnie.nom").exists())
                .andExpect(jsonPath("$[0].transport.compagnie.email").doesNotExist());
    }

    @Test
    void reservations() throws Exception {
        appel(get("/api/reservation"), bob, null).andExpect(jsonPath("$.length()").value(0));
        appel(get("/api/reservation"), alice, null).andExpect(jsonPath("$.length()").value(1));
        appel(get("/api/reservation"), compA, null).andExpect(jsonPath("$.length()").value(1));
        appel(get("/api/reservation"), compB, null).andExpect(jsonPath("$.length()").value(0));
        appel(get("/api/reservation"), admin, null).andExpect(jsonPath("$.length()").value(1));
        String une = "/api/reservation/" + resaAlice.getId();
        appel(get(une), bob, null).andExpect(status().isForbidden());
        appel(put(une), bob, resa(bob.getId(), "Annulée")).andExpect(status().isForbidden());
        appel(delete(une), bob, null).andExpect(status().isForbidden());
        appel(post("/api/reservation"), bob, resa(alice.getId(), "Confirmé")).andExpect(status().isOk())
                .andExpect(jsonPath("$.utilisateurId").value(bob.getId()))
                .andExpect(jsonPath("$.statut").value("En attente"));
        appel(put(une), alice, resa(alice.getId(), "Confirmé")).andExpect(status().isForbidden());
        appel(put(une), compB, resa(alice.getId(), "Confirmé")).andExpect(status().isForbidden());
        appel(put(une), alice, resa(alice.getId(), "Annulée")).andExpect(status().isOk());
    }

    @Test
    void placesRestantes() throws Exception {
        horaireA.setNombre_place(2); // Alice en occupe déjà une
        horaires.save(horaireA);
        String horaire = "/api/horaire/" + horaireA.getId();
        appel(get(horaire), bob, null).andExpect(jsonPath("$.places_restantes").value(1))
                .andExpect(jsonPath("$.nombre_place").value(2));
        appel(post("/api/reservation"), bob, resa(bob.getId(), "En attente")).andExpect(status().isOk());
        appel(get("/api/horaire"), bob, null).andExpect(jsonPath("$[0].places_restantes").value(0));
        appel(post("/api/reservation"), bob, resa(bob.getId(), "En attente")).andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Plus de place disponible pour cet horaire"));

        // bus plein : confirmer une réservation existante reste possible
        String deAlice = "/api/reservation/" + resaAlice.getId();
        appel(put(deAlice), compA, resa(alice.getId(), "Confirmé")).andExpect(status().isOk());

        // annuler libère la place, réactiver la reprend seulement s'il en reste
        appel(put(deAlice), compA, resa(alice.getId(), "Annulée")).andExpect(status().isOk());
        appel(post("/api/reservation"), bob, resa(bob.getId(), "En attente")).andExpect(status().isOk());
        appel(put(deAlice), compA, resa(alice.getId(), "Confirmé")).andExpect(status().isConflict());

        String capacite = "{\"trajetId\":%d,\"dateDepart\":\"2027-01-01T10:00\",\"dateArrivee\":\"2027-01-01T12:00\",\"nombre_place\":%d}";
        appel(put(horaire), compA, capacite.formatted(trajetA.getId(), 1)).andExpect(status().isConflict());
        appel(put(horaire), compA, capacite.formatted(trajetA.getId(), 3)).andExpect(status().isOk())
                .andExpect(jsonPath("$.places_restantes").value(1));
    }

    Reservation reservationAgee(int minutes, String statut) {
        Reservation r = new Reservation();
        r.setUtilisateur(bob);
        r.setHoraire(horaireA);
        r.setStatut(statut);
        r.setDateReservation(LocalDateTime.now(ZoneOffset.UTC).minusMinutes(minutes));
        return reservations.save(r);
    }

    @Test
    void annulationDesNonPayees() throws Exception {
        Reservation recente = reservationAgee(25, "En attente");
        Reservation ancienne = reservationAgee(35, "En attente");
        Reservation confirmee = reservationAgee(35, "Confirmé");
        Reservation payee = reservationAgee(35, "En attente");
        String paiement = "{\"reservationId\":%d,\"montant\":10,\"modePaiement\":\"Espèces\",\"statut\":\"Validé\"}";
        appel(post("/api/paiement"), compA, paiement.formatted(payee.getId())).andExpect(status().isOk());

        expiration.annulerNonPayees();

        assertThat(ancienne.getStatut()).isEqualTo("Annulée");
        assertThat(recente.getStatut()).isEqualTo("En attente");
        assertThat(confirmee.getStatut()).isEqualTo("Confirmé");
        assertThat(payee.getStatut()).isEqualTo("En attente");
        // pas d'encaissement sur une réservation annulée
        appel(post("/api/paiement"), compA, paiement.formatted(ancienne.getId())).andExpect(status().isConflict());
    }

    @Test
    void paiementPuisBillet() throws Exception {
        appel(post("/api/paiement"), alice, paiement()).andExpect(status().isForbidden());
        appel(post("/api/paiement"), compB, paiement()).andExpect(status().isForbidden());
        appel(post("/api/billet"), alice, billet()).andExpect(status().isConflict());
        appel(post("/api/billet"), bob, billet()).andExpect(status().isForbidden());

        // parcours de l'interface : encaissement, confirmation, billet
        appel(post("/api/paiement"), admin, paiement()).andExpect(status().isOk());
        appel(put("/api/reservation/" + resaAlice.getId()), admin, resa(alice.getId(), "Confirmé")).andExpect(status().isOk());
        appel(post("/api/billet"), admin, billet()).andExpect(status().isOk()).andExpect(jsonPath("$.codeBillet").exists());
        appel(post("/api/billet"), alice, billet()).andExpect(status().isOk());
        assertThat(billets.count()).isEqualTo(1);

        for (String route : new String[] {"/api/paiement", "/api/billet"}) {
            appel(get(route), alice, null).andExpect(jsonPath("$.length()").value(1));
            appel(get(route), bob, null).andExpect(jsonPath("$.length()").value(0));
            appel(get(route), compB, null).andExpect(jsonPath("$.length()").value(0));
        }
        Long id = billets.findAll().get(0).getId();
        appel(get("/api/billet/" + id), bob, null).andExpect(status().isForbidden());
        appel(put("/api/billet/" + id), alice, billet()).andExpect(status().isForbidden());
        appel(delete("/api/billet/" + id), alice, null).andExpect(status().isForbidden());
    }

    @Test
    void connexionEtLimite() throws Exception {
        String bon = "{\"email\":\"alice@test\",\"password\":\"bon\"}";
        String faux = "{\"email\":\"alice@test\",\"password\":\"faux\"}";
        appel(post("/api/auth/login"), null, bon).andExpect(status().isOk()).andExpect(jsonPath("$.token").exists());
        appel(post("/api/auth/login"), null, "{}").andExpect(status().isUnauthorized());
        for (int i = 0; i < 10; i++) {
            appel(post("/api/auth/login"), null, faux).andExpect(status().isUnauthorized());
        }
        appel(post("/api/auth/login"), null, bon).andExpect(status().isTooManyRequests());
        appel(post("/api/auth/c/login"), null, "{\"email\":\"a@test\",\"password\":\"bon\"}").andExpect(status().isOk());
    }

    @Test
    void originesAutorisees() throws Exception {
        for (String route : new String[] {"/api/auth/login", "/api/trajet"}) {
            mvc.perform(options(route).header("Origin", "https://billets.example").header("Access-Control-Request-Method", "POST"))
                    .andExpect(header().string("Access-Control-Allow-Origin", "https://billets.example"));
            mvc.perform(options(route).header("Origin", "https://autre.example").header("Access-Control-Request-Method", "POST"))
                    .andExpect(status().isForbidden());
        }
    }
}
