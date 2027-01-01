package com.worldappli.reservation_billet.security;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

/** Bloque un compte pendant 15 minutes après 10 mots de passe faux depuis la même adresse. */
@Component
public class LimiteConnexions {

    private static final int MAX_ECHECS = 10;
    private static final Duration FENETRE = Duration.ofMinutes(15);
    private static final int MAX_ENTREES = 10_000;

    private record Echecs(int nombre, Instant debut) {
        boolean expire() {
            return debut.plus(FENETRE).isBefore(Instant.now());
        }
    }

    private final Map<String, Echecs> echecs = new ConcurrentHashMap<>();

    public boolean estBloque(String cle) {
        Echecs e = echecs.get(cle);
        return e != null && !e.expire() && e.nombre() >= MAX_ECHECS;
    }

    public void echec(String cle) {
        if (echecs.size() >= MAX_ENTREES) {
            echecs.values().removeIf(Echecs::expire);
        }
        echecs.compute(cle, (k, e) -> e == null || e.expire()
                ? new Echecs(1, Instant.now())
                : new Echecs(e.nombre() + 1, e.debut()));
    }

    public void succes(String cle) {
        echecs.remove(cle);
    }
}
